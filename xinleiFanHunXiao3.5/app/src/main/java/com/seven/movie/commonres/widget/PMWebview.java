package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.eclipsesource.p029v8.Platform;
import com.seven.movie.commonres.widget.webview.GameJavascript;
import com.seven.movie.commonres.widget.webview.LFJavascript;
import com.slzhibo.library.http.utils.EncryptUtil;

/* loaded from: classes10.dex */
public class PMWebview extends WebView {
    public static final int GAME_TYPE = 1;
    public static final int LF_TYPE = 2;
    private GameJavascript mGameJavascript;
    private LFJavascript mLFJavascript;

    public PMWebview(Context context) {
        this(getFixedContext(context), null);
    }

    public PMWebview(Context context, AttributeSet attributeSet) {
        this(getFixedContext(context), attributeSet, Resources.getSystem().getIdentifier("webViewStyle", "attr", Platform.ANDROID));
    }

    public PMWebview(Context context, AttributeSet attributeSet, int i) {
        super(getFixedContext(context), attributeSet, i);
        initView();
    }

    private static Context getFixedContext(Context context) {
        return Build.VERSION.SDK_INT >= 17 ? context.createConfigurationContext(new Configuration()) : context;
    }

    private void initView() {
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setAppCacheEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setDefaultTextEncodingName(EncryptUtil.CHARSET);
        settings.setLoadsImagesAutomatically(true);
        settings.setTextZoom(100);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        if (Build.VERSION.SDK_INT > 21) {
            settings.setMixedContentMode(2);
        }
        settings.setBlockNetworkImage(false);
        setWebChromeClient(new WebChromeClient());
        setWebViewClient(new WebViewClient());
        if (Build.VERSION.SDK_INT >= 19) {
            WebView.setWebContentsDebuggingEnabled(false);
        }
        initTouchListener();
    }

    public void initTouchListener() {
        setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.commonres.widget.PMWebview.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if ((action != 0 && action != 1) || view.hasFocus()) {
                    return false;
                }
                view.requestFocus();
                return false;
            }
        });
    }

    public void initJavaScript(int i) {
        if (i == 2) {
            this.mLFJavascript = new LFJavascript();
            addJavascriptInterface(this.mLFJavascript, "jsBridge");
            getSettings().setCacheMode(2);
            getSettings().setUserAgentString("User-Agent:Android");
            return;
        }
        this.mGameJavascript = new GameJavascript();
        addJavascriptInterface(this.mGameJavascript, "messageHandlers");
    }

    public void setWideViewPort(boolean z) {
        getSettings().setUseWideViewPort(z);
    }

    public void setGameName(int i) {
        GameJavascript gameJavascript = this.mGameJavascript;
        if (gameJavascript != null) {
            gameJavascript.setPlatformId(i);
        }
    }

    public void lfRefreshData() {
        LFJavascript lFJavascript = this.mLFJavascript;
        if (lFJavascript != null) {
            lFJavascript.refreshWebview(this);
        }
    }
}
