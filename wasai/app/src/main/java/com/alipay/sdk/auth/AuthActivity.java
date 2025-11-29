package com.alipay.sdk.auth;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import cn.jpush.android.local.JPushConstants;
import com.alipay.sdk.p199a.C1860a;
import com.alipay.sdk.p199a.C1863c;
import com.alipay.sdk.p210j.C1930k;
import com.alipay.sdk.p211k.C1934a;
import com.tencent.imsdk.BaseConstants;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"SetJavaScriptEnabled", "DefaultLocale"})
/* loaded from: classes.dex */
public class AuthActivity extends Activity {

    /* renamed from: a */
    private WebView f8230a;

    /* renamed from: b */
    private String f8231b;

    /* renamed from: c */
    private C1934a f8232c;

    /* renamed from: d */
    private Handler f8233d;

    /* renamed from: e */
    private boolean f8234e;

    /* renamed from: f */
    private boolean f8235f;

    /* renamed from: g */
    private Runnable f8236g = new RunnableC1887d(this);

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                finish();
                return;
            }
            try {
                this.f8231b = extras.getString("redirectUri");
                String string = extras.getString("params");
                if (!C1930k.m16353b(string)) {
                    finish();
                    return;
                }
                super.requestWindowFeature(1);
                this.f8233d = new Handler(getMainLooper());
                LinearLayout linearLayout = new LinearLayout(this);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                linearLayout.setOrientation(1);
                setContentView(linearLayout, layoutParams);
                this.f8230a = new WebView(this);
                layoutParams.weight = 1.0f;
                this.f8230a.setVisibility(0);
                linearLayout.addView(this.f8230a, layoutParams);
                WebSettings settings = this.f8230a.getSettings();
                settings.setUserAgentString(settings.getUserAgentString() + C1930k.m16344f(getApplicationContext()));
                settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
                settings.setSupportMultipleWindows(true);
                settings.setJavaScriptEnabled(true);
                settings.setSavePassword(false);
                settings.setJavaScriptCanOpenWindowsAutomatically(true);
                settings.setMinimumFontSize(settings.getMinimumFontSize() + 8);
                settings.setAllowFileAccess(false);
                settings.setTextSize(WebSettings.TextSize.NORMAL);
                this.f8230a.setVerticalScrollbarOverlay(true);
                this.f8230a.setWebViewClient(new C1883b(this, (byte) 0));
                this.f8230a.setWebChromeClient(new C1882a(this, (byte) 0));
                this.f8230a.setDownloadListener(new C1884a(this));
                this.f8230a.loadUrl(string);
                if (Build.VERSION.SDK_INT >= 7) {
                    try {
                        Method method = this.f8230a.getSettings().getClass().getMethod("setDomStorageEnabled", Boolean.TYPE);
                        if (method != null) {
                            method.invoke(this.f8230a.getSettings(), true);
                        }
                    } catch (Exception unused) {
                    }
                }
                try {
                    try {
                        this.f8230a.removeJavascriptInterface("searchBoxJavaBridge_");
                        this.f8230a.removeJavascriptInterface("accessibility");
                        this.f8230a.removeJavascriptInterface("accessibilityTraversal");
                    } catch (Throwable unused2) {
                        Method method2 = this.f8230a.getClass().getMethod("removeJavascriptInterface", new Class[0]);
                        if (method2 != null) {
                            method2.invoke(this.f8230a, "searchBoxJavaBridge_");
                            method2.invoke(this.f8230a, "accessibility");
                            method2.invoke(this.f8230a, "accessibilityTraversal");
                        }
                    }
                } catch (Throwable unused3) {
                }
                if (Build.VERSION.SDK_INT >= 19) {
                    this.f8230a.getSettings().setCacheMode(1);
                }
            } catch (Exception unused4) {
                finish();
            }
        } catch (Exception unused5) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (!this.f8230a.canGoBack()) {
            C1891h.m16458a(this, this.f8231b + "?resultCode=150");
            finish();
        } else if (this.f8235f) {
            C1891h.m16458a(this, this.f8231b + "?resultCode=150");
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.auth.AuthActivity$b */
    /* loaded from: classes.dex */
    public class C1883b extends WebViewClient {
        private C1883b() {
        }

        /* synthetic */ C1883b(AuthActivity authActivity, byte b) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            AuthActivity.this.f8235f = true;
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (AuthActivity.this.f8234e) {
                sslErrorHandler.proceed();
                AuthActivity.this.f8234e = false;
                return;
            }
            AuthActivity.this.runOnUiThread(new RunnableC1888e(this, sslErrorHandler));
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            C1930k.C1931a a;
            if (str.toLowerCase().startsWith("alipays://platformapi/startApp?".toLowerCase()) || str.toLowerCase().startsWith("intent://platformapi/startapp?".toLowerCase())) {
                try {
                    a = C1930k.m16363a(AuthActivity.this);
                } catch (Throwable unused) {
                }
                if (a != null && !a.m16338a()) {
                    if (str.startsWith("intent://platformapi/startapp")) {
                        str = str.replaceFirst("intent://platformapi/startapp?", "alipays://platformapi/startApp?");
                    }
                    AuthActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    return true;
                }
                return true;
            } else if (!AuthActivity.m16469a(AuthActivity.this, str)) {
                return super.shouldOverrideUrlLoading(webView, str);
            } else {
                webView.stopLoading();
                return true;
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            AuthActivity.m16464d(AuthActivity.this);
            AuthActivity.this.f8233d.postDelayed(AuthActivity.this.f8236g, BaseConstants.DEFAULT_MSG_TIMEOUT);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            AuthActivity.m16461g(AuthActivity.this);
            AuthActivity.this.f8233d.removeCallbacks(AuthActivity.this.f8236g);
        }
    }

    /* renamed from: com.alipay.sdk.auth.AuthActivity$a */
    /* loaded from: classes.dex */
    private class C1882a extends WebChromeClient {
        private C1882a() {
        }

        /* synthetic */ C1882a(AuthActivity authActivity, byte b) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String message = consoleMessage.message();
            if (TextUtils.isEmpty(message)) {
                return super.onConsoleMessage(consoleMessage);
            }
            String str = null;
            if (message.startsWith("h5container.message: ")) {
                str = message.replaceFirst("h5container.message: ", "");
            }
            if (TextUtils.isEmpty(str)) {
                return super.onConsoleMessage(consoleMessage);
            }
            AuthActivity.m16466b(AuthActivity.this, str);
            return super.onConsoleMessage(consoleMessage);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        WebView webView = this.f8230a;
        if (webView != null) {
            webView.removeAllViews();
            try {
                this.f8230a.destroy();
            } catch (Throwable unused) {
            }
            this.f8230a = null;
        }
    }

    /* renamed from: a */
    static /* synthetic */ boolean m16469a(AuthActivity authActivity, String str) {
        if (TextUtils.isEmpty(str) || str.startsWith(JPushConstants.HTTP_PRE) || str.startsWith(JPushConstants.HTTPS_PRE)) {
            return false;
        }
        if (!"SDKLite://h5quit".equalsIgnoreCase(str)) {
            if (TextUtils.equals(str, authActivity.f8231b)) {
                str = str + "?resultCode=150";
            }
            C1891h.m16458a(authActivity, str);
        }
        authActivity.finish();
        return true;
    }

    /* renamed from: d */
    static /* synthetic */ void m16464d(AuthActivity authActivity) {
        try {
            if (authActivity.f8232c == null) {
                authActivity.f8232c = new C1934a(authActivity, "正在加载");
            }
            authActivity.f8232c.m16337a();
        } catch (Exception unused) {
            authActivity.f8232c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static /* synthetic */ void m16461g(AuthActivity authActivity) {
        C1934a aVar = authActivity.f8232c;
        if (aVar != null) {
            aVar.m16334b();
        }
        authActivity.f8232c = null;
    }

    /* renamed from: b */
    static /* synthetic */ void m16466b(AuthActivity authActivity, String str) {
        JSONObject jSONObject;
        String string;
        C1863c cVar = new C1863c(authActivity.getApplicationContext(), new C1885b(authActivity));
        String str2 = null;
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject(str);
            string = jSONObject.getString("clientId");
        } catch (Exception unused) {
        }
        try {
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("param");
                if (jSONObject3 instanceof JSONObject) {
                    jSONObject2 = jSONObject3;
                }
                String string2 = jSONObject.getString("func");
                String string3 = jSONObject.getString("bundleName");
                C1860a aVar = new C1860a("call");
                aVar.f8152b = string3;
                aVar.f8153c = string2;
                aVar.f8155e = jSONObject2;
                aVar.f8151a = string;
                cVar.m16505a(aVar);
            }
        } catch (Exception unused2) {
            str2 = string;
            if (!TextUtils.isEmpty(str2)) {
                try {
                    cVar.m16504a(str2, C1860a.EnumC1861a.f8160d);
                } catch (JSONException unused3) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ void m16470a(AuthActivity authActivity, C1860a aVar) {
        if (authActivity.f8230a != null && aVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("clientId", aVar.f8151a);
                jSONObject.put("func", aVar.f8153c);
                jSONObject.put("param", aVar.f8155e);
                jSONObject.put("msgType", aVar.f8154d);
                authActivity.runOnUiThread(new RunnableC1886c(authActivity, String.format("AlipayJSBridge._invokeJS(%s)", jSONObject.toString())));
            } catch (JSONException unused) {
            }
        }
    }
}
