package dev.timdev.galacticcasino;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * Galactic Casino pour Android.
 * Ouvre la version en ligne (toujours à jour, compte Tim-dev compris).
 * Sans internet, bascule sur la copie du jeu intégrée à l'appli.
 */
public class MainActivity extends Activity {
    private static final String SITE = "https://timothee911.github.io/galactic-casino/";
    private static final String HOST = "timothee911.github.io";
    private static final String LOCAL = "file:///android_asset/index.html";

    private WebView web;
    private boolean offline = false;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        web.setBackgroundColor(0xFF0C1127);
        setContentView(web);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setAllowFileAccess(true);
        s.setCacheMode(WebSettings.LOAD_DEFAULT);

        web.setWebChromeClient(new WebChromeClient());
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest req) {
                Uri u = req.getUrl();
                String scheme = u.getScheme();
                if ("file".equals(scheme)) return false;
                if (("https".equals(scheme) || "http".equals(scheme)) && HOST.equals(u.getHost())) return false;
                try { startActivity(new Intent(Intent.ACTION_VIEW, u)); } catch (Exception ignored) { }
                return true;
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest req, WebResourceError err) {
                if (req.isForMainFrame() && !offline) {
                    offline = true;
                    view.loadUrl(LOCAL);
                }
            }
        });

        if (state != null) web.restoreState(state);
        else web.loadUrl(SITE);
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        web.saveState(out);
    }

    // Bouton retour : revient au lobby du casino, puis quitte l'appli.
    @Override
    public void onBackPressed() {
        String js = "(function(){var p=document.querySelector('.page.active-page');"
                + "var busy=(typeof current!=='undefined')&&current;"
                + "if(p&&p.id!=='lobby'&&typeof navigateTo==='function'&&!busy){navigateTo('lobby');return 1}"
                + "return busy?2:0})()";
        web.evaluateJavascript(js, v -> {
            if ("1".equals(v) || "2".equals(v)) return;
            if (web.canGoBack()) web.goBack();
            else finish();
        });
    }

    @Override
    protected void onPause() { super.onPause(); web.onPause(); }

    @Override
    protected void onResume() { super.onResume(); web.onResume(); }
}
