// SPDX-License-Identifier: MIT
// Copyright (c) 2026 Rafael Martin Paz Villalobos
package org.rafaelpaz.acortalink;

import android.app.Activity;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.*;
import org.json.JSONObject;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.Scanner;

public final class MainActivity extends Activity {
    private EditText address, alias;
    private TextView status, result;
    private LinearLayout panel, actions;
    private Button create;
    private String link;
    private static final int INK = 0xff183132;
    private static final int GREEN = 0xff00645c;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(INK);
        getWindow().setNavigationBarColor(INK);
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(0xfff0f6f4);
        panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(24), dp(28), dp(24), dp(28));
        panel.setFocusableInTouchMode(true);
        scroll.addView(panel);
        setContentView(scroll);

        TextView title = label(panel, "AcortaLink", 36);
        title.setTypeface(null, Typeface.BOLD);
        label(panel, "Crea un enlace corto con el nombre que elijas.", 16);
        space(24);
        address = field("Dirección web", "https://ejemplo.com/pagina", InputType.TYPE_TEXT_VARIATION_URI);
        address.setId(R.id.destination);
        space(14);
        alias = field("Nombre del enlace", "mi_enlace", InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        alias.setId(R.id.alias);
        label(panel, "is.gd/tu-nombre · de 5 a 30 letras, números o guiones bajos", 14);
        space(18);
        create = button(panel, "Crear enlace", true);
        create.setOnClickListener(v -> shorten());
        status = label(panel, "", 15);
        status.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        result = label(panel, "", 21);
        result.setTextIsSelectable(true);
        actions = new LinearLayout(this);
        panel.addView(actions);
        button(actions, "Copiar", false).setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            clipboard.setPrimaryClip(ClipData.newPlainText("Enlace corto", link));
            status.setText("Enlace copiado.");
        });
        button(actions, "Compartir", false).setOnClickListener(v ->
            startActivity(Intent.createChooser(new Intent(Intent.ACTION_SEND)
                .setType("text/plain").putExtra(Intent.EXTRA_TEXT, link), "Compartir enlace")));
        showLink(state == null ? null : state.getString("link"));
        space(22);
        label(panel, "La dirección y el nombre se envían a is.gd para crear un enlace público.", 13);
    }

    @Override protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putString("link", link);
    }

    private void shorten() {
        String destination = address.getText().toString().trim();
        String name = alias.getText().toString().trim();
        if (!destination.matches("(?s)^[a-zA-Z][a-zA-Z0-9+.-]*:.*")) {
            destination = "https://" + destination;
        }
        try {
            URI parsed = new URI(destination);
            if (!("https".equalsIgnoreCase(parsed.getScheme()) || "http".equalsIgnoreCase(parsed.getScheme()))
                    || parsed.getHost() == null || parsed.getRawUserInfo() != null) {
                throw new IllegalArgumentException();
            }
            destination = parsed.toASCIIString();
        } catch (Exception invalid) {
            address.setError("Escribe una dirección web válida.");
            address.requestFocus();
            return;
        }
        if (!name.matches("[A-Za-z0-9_]{5,30}")) {
            alias.setError("Usa entre 5 y 30 letras sin tildes, números o guiones bajos.");
            alias.requestFocus();
            return;
        }
        showLink(null);
        create.setEnabled(false);
        status.setText("Creando enlace…");
        String url = Uri.parse("https://is.gd/create.php").buildUpon()
            .appendQueryParameter("format", "json")
            .appendQueryParameter("url", destination)
            .appendQueryParameter("shorturl", name).build().toString();
        new Thread(() -> request(url)).start();
    }

    private void request(String url) {
        HttpURLConnection connection = null;
        String shortened = null;
        String message;
        try {
            connection = (HttpURLConnection) new URL(url).openConnection();
            connection.setConnectTimeout(12000);
            connection.setReadTimeout(12000);
            connection.setInstanceFollowRedirects(false);
            int code = connection.getResponseCode();
            InputStream stream = code < 400 ? connection.getInputStream() : connection.getErrorStream();
            if (stream == null) throw new java.io.IOException();
            try (Scanner scanner = new Scanner(stream, "UTF-8").useDelimiter("\\A")) {
                JSONObject response = new JSONObject(scanner.hasNext() ? scanner.next() : "");
                String candidate = response.optString("shorturl");
                if (candidate.matches("https://is\\.gd/[A-Za-z0-9_]+")) {
                    shortened = candidate;
                    message = "Enlace creado.";
                } else {
                    switch (response.optInt("errorcode")) {
                        case 1: message = "El servicio rechazó la dirección web."; break;
                        case 2: message = "Ese nombre no está disponible. Prueba con otro."; break;
                        case 3: message = "Se alcanzó el límite temporal. Intenta más tarde."; break;
                        default: message = "El servicio no pudo crear el enlace. Intenta más tarde.";
                    }
                }
            }
        } catch (Exception failure) {
            message = "No se pudo completar la solicitud. Revisa tu conexión e intenta de nuevo.";
        } finally {
            if (connection != null) connection.disconnect();
        }
        final String output = shortened;
        final String feedback = message;
        runOnUiThread(() -> {
            if (isDestroyed()) return;
            showLink(output);
            status.setText(feedback);
            create.setEnabled(true);
        });
    }

    private void showLink(String value) {
        link = value;
        result.setText(value);
        result.setVisibility(value == null ? View.GONE : View.VISIBLE);
        actions.setVisibility(value == null ? View.GONE : View.VISIBLE);
    }

    private EditText field(String caption, String hint, int variation) {
        TextView title = label(panel, caption, 16);
        title.setTypeface(null, Typeface.BOLD);
        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT | variation);
        input.setHint(hint);
        input.setMinHeight(dp(52));
        panel.addView(input, -1, -2);
        return input;
    }

    private TextView label(LinearLayout parent, String value, int size) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(INK);
        view.setPadding(0, dp(4), 0, dp(4));
        parent.addView(view, -1, -2);
        return view;
    }

    private Button button(LinearLayout parent, String caption, boolean primary) {
        Button button = new Button(this);
        button.setText(caption);
        button.setAllCaps(false);
        button.setMinHeight(dp(52));
        if (primary) {
            button.setBackgroundTintList(android.content.res.ColorStateList.valueOf(GREEN));
            button.setTextColor(Color.WHITE);
        }
        parent.addView(button, primary ? -1 : -2, -2);
        return button;
    }

    private void space(int height) {
        panel.addView(new View(this), 1, dp(height));
    }

    private int dp(int amount) {
        return Math.round(amount * getResources().getDisplayMetrics().density);
    }
}
