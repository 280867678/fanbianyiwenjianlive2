package com.tencent.open;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.Constants;
import com.tencent.open.C4183a;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.p414b.C4207g;
import com.tencent.open.p415c.C4220a;
import com.tencent.open.p415c.C4222b;
import com.tencent.open.utils.C4237g;
import com.tencent.open.utils.C4244k;
import com.tencent.tauth.AuthActivity;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.c */
/* loaded from: classes.dex */
public class DialogC4214c extends AbstractDialogC4199b implements C4220a.AbstractC4221a {

    /* renamed from: c */
    static Toast f18947c;

    /* renamed from: d */
    private String f18948d;

    /* renamed from: e */
    private IUiListener f18949e;

    /* renamed from: f */
    private C4218c f18950f;

    /* renamed from: g */
    private Handler f18951g;

    /* renamed from: h */
    private C4220a f18952h;

    /* renamed from: i */
    private C4222b f18953i;

    /* renamed from: j */
    private WeakReference<Context> f18954j;

    /* renamed from: k */
    private int f18955k;

    public DialogC4214c(Context context, String str, String str2, IUiListener iUiListener, QQToken qQToken) {
        super(context, 16973840);
        this.f18954j = new WeakReference<>(context);
        this.f18948d = str2;
        this.f18950f = new C4218c(context, str, str2, qQToken.getAppId(), iUiListener);
        this.f18951g = new HandlerC4219d(this.f18950f, context.getMainLooper());
        this.f18949e = iUiListener;
        this.f18955k = Math.round(context.getResources().getDisplayMetrics().density * 185.0f);
        C4195f.m5588e("openSDK_LOG.PKDialog", "density=" + context.getResources().getDisplayMetrics().density + "; webviewHeight=" + this.f18955k);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.open.AbstractDialogC4199b, android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        getWindow().setSoftInputMode(16);
        getWindow().setSoftInputMode(1);
        m5536b();
        m5533c();
    }

    /* renamed from: b */
    private void m5536b() {
        this.f18952h = new C4220a(this.f18954j.get());
        this.f18952h.setBackgroundColor(1711276032);
        this.f18952h.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f18953i = new C4222b(this.f18954j.get());
        this.f18953i.setBackgroundColor(0);
        this.f18953i.setBackgroundDrawable(null);
        if (Build.VERSION.SDK_INT >= 11) {
            try {
                View.class.getMethod("setLayerType", Integer.TYPE, Paint.class).invoke(this.f18953i, 1, new Paint());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f18955k);
        layoutParams.addRule(13, -1);
        this.f18953i.setLayoutParams(layoutParams);
        this.f18952h.addView(this.f18953i);
        this.f18952h.m5529a(this);
        setContentView(this.f18952h);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: c */
    private void m5533c() {
        this.f18953i.setVerticalScrollBarEnabled(false);
        this.f18953i.setHorizontalScrollBarEnabled(false);
        this.f18953i.setWebViewClient(new C4216a());
        this.f18953i.setWebChromeClient(this.f18908b);
        this.f18953i.clearFormData();
        WebSettings settings = this.f18953i.getSettings();
        if (settings != null) {
            settings.setSavePassword(false);
            settings.setSaveFormData(false);
            settings.setCacheMode(-1);
            settings.setNeedInitialFocus(false);
            settings.setBuiltInZoomControls(true);
            settings.setSupportZoom(true);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            settings.setJavaScriptEnabled(true);
            WeakReference<Context> weakReference = this.f18954j;
            if (!(weakReference == null || weakReference.get() == null)) {
                settings.setDatabaseEnabled(true);
                settings.setDatabasePath(this.f18954j.get().getApplicationContext().getDir("databases", 0).getPath());
            }
            settings.setDomStorageEnabled(true);
            this.f18907a.m5636a(new C4217b(), "sdk_js_if");
            this.f18953i.clearView();
            this.f18953i.loadUrl(this.f18948d);
            this.f18953i.getSettings().setSavePassword(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.c$b */
    /* loaded from: classes.dex */
    public class C4217b extends C4183a.C4185b {
        private C4217b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.c$a */
    /* loaded from: classes.dex */
    public class C4216a extends WebViewClient {
        private C4216a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            C4195f.m5597a("openSDK_LOG.PKDialog", "Redirect URL: " + str);
            if (str.startsWith(C4237g.m5486a().m5485a((Context) DialogC4214c.this.f18954j.get(), "auth://tauth.qq.com/"))) {
                DialogC4214c.this.f18950f.onComplete(C4244k.m5448c(str));
                DialogC4214c.this.dismiss();
                return true;
            } else if (str.startsWith(Constants.CANCEL_URI)) {
                DialogC4214c.this.f18950f.onCancel();
                DialogC4214c.this.dismiss();
                return true;
            } else if (!str.startsWith(Constants.CLOSE_URI)) {
                return false;
            } else {
                DialogC4214c.this.dismiss();
                return true;
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            DialogC4214c.this.f18950f.onError(new UiError(i, str, str2));
            if (!(DialogC4214c.this.f18954j == null || DialogC4214c.this.f18954j.get() == null)) {
                Toast.makeText((Context) DialogC4214c.this.f18954j.get(), "网络连接异常或系统错误", 0).show();
            }
            DialogC4214c.this.dismiss();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C4195f.m5597a("openSDK_LOG.PKDialog", "Webview loading URL: " + str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            DialogC4214c.this.f18953i.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m5532c(Context context, String str) {
        try {
            JSONObject d = C4244k.m5445d(str);
            int i = d.getInt("type");
            String string = d.getString("msg");
            if (i == 0) {
                if (f18947c == null) {
                    f18947c = Toast.makeText(context, string, 0);
                } else {
                    f18947c.setView(f18947c.getView());
                    f18947c.setText(string);
                    f18947c.setDuration(0);
                }
                f18947c.show();
            } else if (i == 1) {
                if (f18947c == null) {
                    f18947c = Toast.makeText(context, string, 1);
                } else {
                    f18947c.setView(f18947c.getView());
                    f18947c.setText(string);
                    f18947c.setDuration(1);
                }
                f18947c.show();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m5530d(Context context, String str) {
        if (context != null && str != null) {
            try {
                JSONObject d = C4244k.m5445d(str);
                d.getInt(AuthActivity.ACTION_KEY);
                d.getString("msg");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.c$d */
    /* loaded from: classes.dex */
    private class HandlerC4219d extends Handler {

        /* renamed from: b */
        private C4218c f18964b;

        public HandlerC4219d(C4218c cVar, Looper looper) {
            super(looper);
            this.f18964b = cVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C4195f.m5594b("openSDK_LOG.PKDialog", "msg = " + message.what);
            switch (message.what) {
                case 1:
                    this.f18964b.m5525a((String) message.obj);
                    return;
                case 2:
                    this.f18964b.onCancel();
                    return;
                case 3:
                    if (DialogC4214c.this.f18954j != null && DialogC4214c.this.f18954j.get() != null) {
                        DialogC4214c.m5532c((Context) DialogC4214c.this.f18954j.get(), (String) message.obj);
                        return;
                    }
                    return;
                case 4:
                default:
                    return;
                case 5:
                    if (DialogC4214c.this.f18954j != null && DialogC4214c.this.f18954j.get() != null) {
                        DialogC4214c.m5530d((Context) DialogC4214c.this.f18954j.get(), (String) message.obj);
                        return;
                    }
                    return;
            }
        }
    }

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.c$c */
    /* loaded from: classes.dex */
    private static class C4218c implements IUiListener {

        /* renamed from: a */
        String f18958a;

        /* renamed from: b */
        String f18959b;

        /* renamed from: c */
        private WeakReference<Context> f18960c;

        /* renamed from: d */
        private String f18961d;

        /* renamed from: e */
        private IUiListener f18962e;

        public C4218c(Context context, String str, String str2, String str3, IUiListener iUiListener) {
            this.f18960c = new WeakReference<>(context);
            this.f18961d = str;
            this.f18958a = str2;
            this.f18959b = str3;
            this.f18962e = iUiListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m5525a(String str) {
            try {
                onComplete(C4244k.m5445d(str));
            } catch (JSONException e) {
                e.printStackTrace();
                onError(new UiError(-4, Constants.MSG_JSON_ERROR, str));
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            C4207g a = C4207g.m5551a();
            a.m5546a(this.f18961d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, jSONObject.optInt("ret", -6), this.f18958a, false);
            IUiListener iUiListener = this.f18962e;
            if (iUiListener != null) {
                iUiListener.onComplete(jSONObject);
                this.f18962e = null;
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            String str;
            if (uiError.errorMessage != null) {
                str = uiError.errorMessage + this.f18958a;
            } else {
                str = this.f18958a;
            }
            C4207g.m5551a().m5546a(this.f18961d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, uiError.errorCode, str, false);
            IUiListener iUiListener = this.f18962e;
            if (iUiListener != null) {
                iUiListener.onError(uiError);
                this.f18962e = null;
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            IUiListener iUiListener = this.f18962e;
            if (iUiListener != null) {
                iUiListener.onCancel();
                this.f18962e = null;
            }
        }
    }

    @Override // com.tencent.open.p415c.C4220a.AbstractC4221a
    /* renamed from: a */
    public void mo5527a(int i) {
        WeakReference<Context> weakReference = this.f18954j;
        if (!(weakReference == null || weakReference.get() == null)) {
            if (i >= this.f18955k || 2 != this.f18954j.get().getResources().getConfiguration().orientation) {
                this.f18953i.getLayoutParams().height = this.f18955k;
            } else {
                this.f18953i.getLayoutParams().height = i;
            }
        }
        C4195f.m5588e("openSDK_LOG.PKDialog", "onKeyboardShown keyboard show");
    }

    @Override // com.tencent.open.p415c.C4220a.AbstractC4221a
    /* renamed from: a */
    public void mo5528a() {
        this.f18953i.getLayoutParams().height = this.f18955k;
        C4195f.m5588e("openSDK_LOG.PKDialog", "onKeyboardHidden keyboard hide");
    }

    @Override // com.tencent.open.AbstractDialogC4199b
    /* renamed from: a */
    protected void mo5537a(String str) {
        C4195f.m5594b("openSDK_LOG.PKDialog", "--onConsoleMessage--");
        try {
            this.f18907a.mo5430a(this.f18953i, str);
        } catch (Exception unused) {
        }
    }
}
