package com.tencent.open;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.Constants;
import com.tencent.open.C4183a;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.p414b.C4207g;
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
/* loaded from: classes.dex */
public class TDialog extends AbstractDialogC4199b {

    /* renamed from: c */
    static final FrameLayout.LayoutParams f18833c = new FrameLayout.LayoutParams(-1, -1);

    /* renamed from: d */
    static Toast f18834d = null;

    /* renamed from: f */
    private static WeakReference<ProgressDialog> f18835f;

    /* renamed from: e */
    private WeakReference<Context> f18836e;

    /* renamed from: g */
    private String f18837g;

    /* renamed from: h */
    private OnTimeListener f18838h;

    /* renamed from: i */
    private IUiListener f18839i;

    /* renamed from: j */
    private FrameLayout f18840j;

    /* renamed from: k */
    private C4222b f18841k;

    /* renamed from: l */
    private Handler f18842l;

    /* renamed from: m */
    private boolean f18843m = false;

    /* renamed from: n */
    private QQToken f18844n;

    /* compiled from: ProGuard */
    /* loaded from: classes.dex */
    private class THandler extends Handler {

        /* renamed from: b */
        private OnTimeListener f18853b;

        public THandler(OnTimeListener onTimeListener, Looper looper) {
            super(looper);
            this.f18853b = onTimeListener;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C4195f.m5594b("openSDK_LOG.TDialog", "--handleMessage--msg.WHAT = " + message.what);
            switch (message.what) {
                case 1:
                    this.f18853b.m5637a((String) message.obj);
                    return;
                case 2:
                    this.f18853b.onCancel();
                    return;
                case 3:
                    if (TDialog.this.f18836e != null && TDialog.this.f18836e.get() != null) {
                        TDialog.m5642c((Context) TDialog.this.f18836e.get(), (String) message.obj);
                        return;
                    }
                    return;
                case 4:
                default:
                    return;
                case 5:
                    if (TDialog.this.f18836e != null && TDialog.this.f18836e.get() != null) {
                        TDialog.m5640d((Context) TDialog.this.f18836e.get(), (String) message.obj);
                        return;
                    }
                    return;
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: classes.dex */
    private static class OnTimeListener implements IUiListener {

        /* renamed from: a */
        String f18847a;

        /* renamed from: b */
        String f18848b;

        /* renamed from: c */
        private WeakReference<Context> f18849c;

        /* renamed from: d */
        private String f18850d;

        /* renamed from: e */
        private IUiListener f18851e;

        public OnTimeListener(Context context, String str, String str2, String str3, IUiListener iUiListener) {
            this.f18849c = new WeakReference<>(context);
            this.f18850d = str;
            this.f18847a = str2;
            this.f18848b = str3;
            this.f18851e = iUiListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m5637a(String str) {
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
            a.m5546a(this.f18850d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, jSONObject.optInt("ret", -6), this.f18847a, false);
            IUiListener iUiListener = this.f18851e;
            if (iUiListener != null) {
                iUiListener.onComplete(jSONObject);
                this.f18851e = null;
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            String str;
            if (uiError.errorMessage != null) {
                str = uiError.errorMessage + this.f18847a;
            } else {
                str = this.f18847a;
            }
            C4207g.m5551a().m5546a(this.f18850d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, uiError.errorCode, str, false);
            IUiListener iUiListener = this.f18851e;
            if (iUiListener != null) {
                iUiListener.onError(uiError);
                this.f18851e = null;
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            IUiListener iUiListener = this.f18851e;
            if (iUiListener != null) {
                iUiListener.onCancel();
                this.f18851e = null;
            }
        }
    }

    public TDialog(Context context, String str, String str2, IUiListener iUiListener, QQToken qQToken) {
        super(context, 16973840);
        this.f18844n = null;
        this.f18836e = new WeakReference<>(context);
        this.f18837g = str2;
        this.f18838h = new OnTimeListener(context, str, str2, qQToken.getAppId(), iUiListener);
        this.f18842l = new THandler(this.f18838h, context.getMainLooper());
        this.f18839i = iUiListener;
        this.f18844n = qQToken;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.open.AbstractDialogC4199b, android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        m5648a();
        m5645b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        OnTimeListener onTimeListener = this.f18838h;
        if (onTimeListener != null) {
            onTimeListener.onCancel();
        }
        super.onBackPressed();
    }

    /* renamed from: a */
    private void m5648a() {
        new TextView(this.f18836e.get()).setText("test");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f18841k = new C4222b(this.f18836e.get());
        this.f18841k.setLayoutParams(layoutParams);
        this.f18840j = new FrameLayout(this.f18836e.get());
        layoutParams.gravity = 17;
        this.f18840j.setLayoutParams(layoutParams);
        this.f18840j.addView(this.f18841k);
        setContentView(this.f18840j);
    }

    @Override // com.tencent.open.AbstractDialogC4199b
    /* renamed from: a */
    protected void mo5537a(String str) {
        C4195f.m5594b("openSDK_LOG.TDialog", "--onConsoleMessage--");
        try {
            this.f18907a.mo5430a(this.f18841k, str);
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: b */
    private void m5645b() {
        this.f18841k.setVerticalScrollBarEnabled(false);
        this.f18841k.setHorizontalScrollBarEnabled(false);
        this.f18841k.setWebViewClient(new FbWebViewClient());
        this.f18841k.setWebChromeClient(this.f18908b);
        this.f18841k.clearFormData();
        WebSettings settings = this.f18841k.getSettings();
        if (settings != null) {
            settings.setSavePassword(false);
            settings.setSaveFormData(false);
            settings.setCacheMode(-1);
            settings.setNeedInitialFocus(false);
            settings.setBuiltInZoomControls(true);
            settings.setSupportZoom(true);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            settings.setJavaScriptEnabled(true);
            WeakReference<Context> weakReference = this.f18836e;
            if (!(weakReference == null || weakReference.get() == null)) {
                settings.setDatabaseEnabled(true);
                settings.setDatabasePath(this.f18836e.get().getApplicationContext().getDir("databases", 0).getPath());
            }
            settings.setDomStorageEnabled(true);
            this.f18907a.m5636a(new JsListener(), "sdk_js_if");
            this.f18841k.loadUrl(this.f18837g);
            this.f18841k.setLayoutParams(f18833c);
            this.f18841k.setVisibility(4);
            this.f18841k.getSettings().setSavePassword(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProGuard */
    /* loaded from: classes.dex */
    public class JsListener extends C4183a.C4185b {
        private JsListener() {
        }

        public void onAddShare(String str) {
            C4195f.m5594b("openSDK_LOG.TDialog", "JsListener onAddShare");
            onComplete(str);
        }

        public void onInvite(String str) {
            onComplete(str);
        }

        public void onCancelAddShare(String str) {
            C4195f.m5588e("openSDK_LOG.TDialog", "JsListener onCancelAddShare" + str);
            onCancel("cancel");
        }

        public void onCancelLogin() {
            onCancel("");
        }

        public void onCancelInvite() {
            C4195f.m5588e("openSDK_LOG.TDialog", "JsListener onCancelInvite");
            onCancel("");
        }

        public void onComplete(String str) {
            TDialog.this.f18842l.obtainMessage(1, str).sendToTarget();
            C4195f.m5588e("openSDK_LOG.TDialog", "JsListener onComplete" + str);
            TDialog.this.dismiss();
        }

        public void onCancel(String str) {
            C4195f.m5588e("openSDK_LOG.TDialog", "JsListener onCancel --msg = " + str);
            TDialog.this.f18842l.obtainMessage(2, str).sendToTarget();
            TDialog.this.dismiss();
        }

        public void showMsg(String str) {
            TDialog.this.f18842l.obtainMessage(3, str).sendToTarget();
        }

        public void onLoad(String str) {
            TDialog.this.f18842l.obtainMessage(4, str).sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProGuard */
    /* loaded from: classes.dex */
    public class FbWebViewClient extends WebViewClient {
        private FbWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Uri uri;
            C4195f.m5597a("openSDK_LOG.TDialog", "Redirect URL: " + str);
            if (str.startsWith(C4237g.m5486a().m5485a((Context) TDialog.this.f18836e.get(), "auth://tauth.qq.com/"))) {
                TDialog.this.f18838h.onComplete(C4244k.m5448c(str));
                if (TDialog.this.isShowing()) {
                    TDialog.this.dismiss();
                }
                return true;
            } else if (str.startsWith(Constants.CANCEL_URI)) {
                TDialog.this.f18838h.onCancel();
                if (TDialog.this.isShowing()) {
                    TDialog.this.dismiss();
                }
                return true;
            } else if (str.startsWith(Constants.CLOSE_URI)) {
                if (TDialog.this.isShowing()) {
                    TDialog.this.dismiss();
                }
                return true;
            } else if (!str.startsWith(Constants.DOWNLOAD_URI) && !str.endsWith(".apk")) {
                return str.startsWith("auth://progress");
            } else {
                try {
                    if (str.startsWith(Constants.DOWNLOAD_URI)) {
                        uri = Uri.parse(Uri.decode(str.substring(11)));
                    } else {
                        uri = Uri.parse(Uri.decode(str));
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", uri);
                    intent.addFlags(268435456);
                    if (!(TDialog.this.f18836e == null || TDialog.this.f18836e.get() == null)) {
                        ((Context) TDialog.this.f18836e.get()).startActivity(intent);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return true;
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            TDialog.this.f18838h.onError(new UiError(i, str, str2));
            if (!(TDialog.this.f18836e == null || TDialog.this.f18836e.get() == null)) {
                Toast.makeText((Context) TDialog.this.f18836e.get(), "网络连接异常或系统错误", 0).show();
            }
            TDialog.this.dismiss();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C4195f.m5597a("openSDK_LOG.TDialog", "Webview loading URL: " + str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            TDialog.this.f18841k.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m5642c(Context context, String str) {
        try {
            JSONObject d = C4244k.m5445d(str);
            int i = d.getInt("type");
            String string = d.getString("msg");
            if (i == 0) {
                if (f18834d == null) {
                    f18834d = Toast.makeText(context, string, 0);
                } else {
                    f18834d.setView(f18834d.getView());
                    f18834d.setText(string);
                    f18834d.setDuration(0);
                }
                f18834d.show();
            } else if (i == 1) {
                if (f18834d == null) {
                    f18834d = Toast.makeText(context, string, 1);
                } else {
                    f18834d.setView(f18834d.getView());
                    f18834d.setText(string);
                    f18834d.setDuration(1);
                }
                f18834d.show();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m5640d(Context context, String str) {
        if (context != null && str != null) {
            try {
                JSONObject d = C4244k.m5445d(str);
                int i = d.getInt(AuthActivity.ACTION_KEY);
                String string = d.getString("msg");
                if (i == 1) {
                    if (!(f18835f == null || f18835f.get() == null)) {
                        f18835f.get().setMessage(string);
                        if (!f18835f.get().isShowing()) {
                            f18835f.get().show();
                        }
                    }
                    ProgressDialog progressDialog = new ProgressDialog(context);
                    progressDialog.setMessage(string);
                    f18835f = new WeakReference<>(progressDialog);
                    progressDialog.show();
                } else if (i == 0) {
                    if (f18835f != null) {
                        if (f18835f.get() != null && f18835f.get().isShowing()) {
                            f18835f.get().dismiss();
                            f18835f = null;
                        }
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
