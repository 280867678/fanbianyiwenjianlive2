package com.tencent.connect.auth;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.connect.auth.C3997b;
import com.tencent.connect.common.Constants;
import com.tencent.imsdk.BaseConstants;
import com.tencent.imsdk.TIMImageElem;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.p414b.C4207g;
import com.tencent.open.p415c.C4223c;
import com.tencent.open.utils.C4244k;
import com.tencent.open.utils.HttpUtils;
import com.tencent.open.web.security.C4249b;
import com.tencent.open.web.security.JniInterface;
import com.tencent.open.web.security.SecureJsInterface;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* renamed from: com.tencent.connect.auth.a */
/* loaded from: classes.dex */
public class DialogC3986a extends Dialog {

    /* renamed from: a */
    private String f18680a;

    /* renamed from: b */
    private C3994b f18681b;

    /* renamed from: c */
    private IUiListener f18682c;

    /* renamed from: d */
    private Handler f18683d;

    /* renamed from: e */
    private FrameLayout f18684e;

    /* renamed from: f */
    private LinearLayout f18685f;

    /* renamed from: g */
    private FrameLayout f18686g;

    /* renamed from: h */
    private ProgressBar f18687h;

    /* renamed from: i */
    private String f18688i;

    /* renamed from: j */
    private C4223c f18689j;

    /* renamed from: k */
    private Context f18690k;

    /* renamed from: n */
    private int f18693n;

    /* renamed from: o */
    private String f18694o;

    /* renamed from: p */
    private String f18695p;

    /* renamed from: s */
    private HashMap<String, Runnable> f18698s;

    /* renamed from: m */
    private boolean f18692m = false;

    /* renamed from: q */
    private long f18696q = 0;

    /* renamed from: r */
    private long f18697r = BaseConstants.DEFAULT_MSG_TIMEOUT;

    /* renamed from: l */
    private C4249b f18691l = new C4249b();

    /* renamed from: a */
    static /* synthetic */ String m5774a(DialogC3986a aVar, Object obj) {
        String str = aVar.f18680a + obj;
        aVar.f18680a = str;
        return str;
    }

    /* renamed from: m */
    static /* synthetic */ int m5751m(DialogC3986a aVar) {
        int i = aVar.f18693n;
        aVar.f18693n = i + 1;
        return i;
    }

    public DialogC3986a(Context context, String str, String str2, IUiListener iUiListener, QQToken qQToken) {
        super(context, 16973840);
        this.f18690k = context;
        this.f18680a = str2;
        this.f18681b = new C3994b(str, str2, qQToken.getAppId(), iUiListener);
        this.f18683d = new HandlerC3995c(this.f18681b, context.getMainLooper());
        this.f18682c = iUiListener;
        this.f18688i = str;
        getWindow().setSoftInputMode(32);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        m5769b();
        m5762d();
        this.f18698s = new HashMap<>();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (!this.f18692m) {
            this.f18681b.onCancel();
        }
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
    }

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.connect.auth.a$c */
    /* loaded from: classes.dex */
    private class HandlerC3995c extends Handler {

        /* renamed from: b */
        private C3994b f18714b;

        public HandlerC3995c(C3994b bVar, Looper looper) {
            super(looper);
            this.f18714b = bVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    this.f18714b.m5746a((String) message.obj);
                    return;
                case 2:
                    this.f18714b.onCancel();
                    return;
                case 3:
                    DialogC3986a.m5768b(DialogC3986a.this.f18690k, (String) message.obj);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.connect.auth.a$b */
    /* loaded from: classes.dex */
    private class C3994b implements IUiListener {

        /* renamed from: a */
        String f18708a;

        /* renamed from: b */
        String f18709b;

        /* renamed from: d */
        private String f18711d;

        /* renamed from: e */
        private IUiListener f18712e;

        public C3994b(String str, String str2, String str3, IUiListener iUiListener) {
            this.f18711d = str;
            this.f18708a = str2;
            this.f18709b = str3;
            this.f18712e = iUiListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m5746a(String str) {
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
            a.m5546a(this.f18711d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, jSONObject.optInt("ret", -6), this.f18708a, false);
            IUiListener iUiListener = this.f18712e;
            if (iUiListener != null) {
                iUiListener.onComplete(jSONObject);
                this.f18712e = null;
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            String str;
            if (uiError.errorMessage != null) {
                str = uiError.errorMessage + this.f18708a;
            } else {
                str = this.f18708a;
            }
            C4207g.m5551a().m5546a(this.f18711d + "_H5", SystemClock.elapsedRealtime(), 0L, 0L, uiError.errorCode, str, false);
            DialogC3986a.this.m5771a(str);
            IUiListener iUiListener = this.f18712e;
            if (iUiListener != null) {
                iUiListener.onError(uiError);
                this.f18712e = null;
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            IUiListener iUiListener = this.f18712e;
            if (iUiListener != null) {
                iUiListener.onCancel();
                this.f18712e = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m5771a(String str) {
        StringBuilder sb = new StringBuilder(str);
        if (!TextUtils.isEmpty(this.f18695p) && this.f18695p.length() >= 4) {
            String str2 = this.f18695p;
            String substring = str2.substring(str2.length() - 4);
            sb.append("_u_");
            sb.append(substring);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProGuard */
    /* renamed from: com.tencent.connect.auth.a$a */
    /* loaded from: classes.dex */
    public class C3990a extends WebViewClient {
        private C3990a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Uri uri;
            C4195f.m5597a("openSDK_LOG.AuthDialog", "-->Redirect URL: " + str);
            if (str.startsWith("auth://browser")) {
                JSONObject c = C4244k.m5448c(str);
                DialogC3986a aVar = DialogC3986a.this;
                aVar.f18692m = aVar.m5760e();
                if (!DialogC3986a.this.f18692m) {
                    if (c.optString("fail_cb", null) != null) {
                        DialogC3986a.this.m5770a(c.optString("fail_cb"), "");
                    } else if (c.optInt("fall_to_wv") == 1) {
                        DialogC3986a aVar2 = DialogC3986a.this;
                        DialogC3986a.m5774a(aVar2, (Object) (aVar2.f18680a.indexOf("?") > -1 ? ContainerUtils.FIELD_DELIMITER : "?"));
                        DialogC3986a.m5774a(DialogC3986a.this, (Object) "browser_error=1");
                        DialogC3986a.this.f18689j.loadUrl(DialogC3986a.this.f18680a);
                    } else {
                        String optString = c.optString("redir", null);
                        if (optString != null) {
                            DialogC3986a.this.f18689j.loadUrl(optString);
                        }
                    }
                }
                return true;
            } else if (str.startsWith("auth://tauth.qq.com/")) {
                DialogC3986a.this.f18681b.onComplete(C4244k.m5448c(str));
                DialogC3986a.this.dismiss();
                return true;
            } else if (str.startsWith(Constants.CANCEL_URI)) {
                DialogC3986a.this.f18681b.onCancel();
                DialogC3986a.this.dismiss();
                return true;
            } else if (str.startsWith(Constants.CLOSE_URI)) {
                DialogC3986a.this.dismiss();
                return true;
            } else if (str.startsWith(Constants.DOWNLOAD_URI) || str.endsWith(".apk")) {
                try {
                    if (str.startsWith(Constants.DOWNLOAD_URI)) {
                        uri = Uri.parse(Uri.decode(str.substring(11)));
                    } else {
                        uri = Uri.parse(Uri.decode(str));
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", uri);
                    intent.addFlags(268435456);
                    DialogC3986a.this.f18690k.startActivity(intent);
                } catch (Exception e) {
                    C4195f.m5593b("openSDK_LOG.AuthDialog", "-->start download activity exception, e: ", e);
                }
                return true;
            } else if (str.startsWith("auth://progress")) {
                try {
                    List<String> pathSegments = Uri.parse(str).getPathSegments();
                    if (pathSegments.isEmpty()) {
                        return true;
                    }
                    int intValue = Integer.valueOf(pathSegments.get(0)).intValue();
                    if (intValue == 0) {
                        DialogC3986a.this.f18686g.setVisibility(8);
                        DialogC3986a.this.f18689j.setVisibility(0);
                    } else if (intValue == 1) {
                        DialogC3986a.this.f18686g.setVisibility(0);
                    }
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            } else if (str.startsWith("auth://onLoginSubmit")) {
                try {
                    List<String> pathSegments2 = Uri.parse(str).getPathSegments();
                    if (!pathSegments2.isEmpty()) {
                        DialogC3986a.this.f18695p = pathSegments2.get(0);
                    }
                } catch (Exception unused2) {
                }
                return true;
            } else if (DialogC3986a.this.f18691l.mo5430a(DialogC3986a.this.f18689j, str)) {
                return true;
            } else {
                C4195f.m5591c("openSDK_LOG.AuthDialog", "-->Redirect URL: return false");
                return false;
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            C4195f.m5591c("openSDK_LOG.AuthDialog", "-->onReceivedError, errorCode: " + i + " | description: " + str);
            if (!C4244k.m5453b(DialogC3986a.this.f18690k)) {
                DialogC3986a.this.f18681b.onError(new UiError(BaseConstants.ERR_SDK_FRIENDSHIP_INVALID_PROFILE_KEY, "当前网络不可用，请稍后重试！", str2));
                DialogC3986a.this.dismiss();
            } else if (!DialogC3986a.this.f18694o.startsWith("http://qzs.qq.com/open/mobile/login/qzsjump.html?")) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - DialogC3986a.this.f18696q;
                if (DialogC3986a.this.f18693n >= 1 || elapsedRealtime >= DialogC3986a.this.f18697r) {
                    DialogC3986a.this.f18689j.loadUrl(DialogC3986a.this.m5778a());
                    return;
                }
                DialogC3986a.m5751m(DialogC3986a.this);
                DialogC3986a.this.f18683d.postDelayed(new Runnable() { // from class: com.tencent.connect.auth.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DialogC3986a.this.f18689j.loadUrl(DialogC3986a.this.f18694o);
                    }
                }, 500L);
            } else {
                DialogC3986a.this.f18681b.onError(new UiError(i, str, str2));
                DialogC3986a.this.dismiss();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C4195f.m5597a("openSDK_LOG.AuthDialog", "-->onPageStarted, url: " + str);
            super.onPageStarted(webView, str, bitmap);
            DialogC3986a.this.f18686g.setVisibility(0);
            DialogC3986a.this.f18696q = SystemClock.elapsedRealtime();
            if (!TextUtils.isEmpty(DialogC3986a.this.f18694o)) {
                DialogC3986a.this.f18683d.removeCallbacks((Runnable) DialogC3986a.this.f18698s.remove(DialogC3986a.this.f18694o));
            }
            DialogC3986a.this.f18694o = str;
            DialogC3986a aVar = DialogC3986a.this;
            RunnableC3996d dVar = new RunnableC3996d(aVar.f18694o);
            DialogC3986a.this.f18698s.put(str, dVar);
            DialogC3986a.this.f18683d.postDelayed(dVar, 120000L);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C4195f.m5597a("openSDK_LOG.AuthDialog", "-->onPageFinished, url: " + str);
            DialogC3986a.this.f18686g.setVisibility(8);
            if (DialogC3986a.this.f18689j != null) {
                DialogC3986a.this.f18689j.setVisibility(0);
            }
            if (!TextUtils.isEmpty(str)) {
                DialogC3986a.this.f18683d.removeCallbacks((Runnable) DialogC3986a.this.f18698s.remove(str));
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(8)
        public void onReceivedSslError(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
            C4195f.m5588e("openSDK_LOG.AuthDialog", "-->onReceivedSslError " + sslError.getPrimaryError() + "请求不合法，请检查手机安全设置，如系统时间、代理等");
            String str = "The SSL certificate is invalid,do you countinue?";
            String str2 = "yes";
            String str3 = "no";
            if (Locale.getDefault().getLanguage().equals("zh")) {
                str = "ssl证书无效，是否继续访问？";
                str2 = "是";
                str3 = "否";
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(DialogC3986a.this.f18690k);
            builder.setMessage(str);
            builder.setPositiveButton(str2, new DialogInterface.OnClickListener() { // from class: com.tencent.connect.auth.a.a.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    sslErrorHandler.proceed();
                }
            });
            builder.setNegativeButton(str3, new DialogInterface.OnClickListener() { // from class: com.tencent.connect.auth.a.a.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    sslErrorHandler.cancel();
                    DialogC3986a.this.dismiss();
                }
            });
            builder.create().show();
        }
    }

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.connect.auth.a$d */
    /* loaded from: classes.dex */
    class RunnableC3996d implements Runnable {

        /* renamed from: a */
        String f18715a;

        public RunnableC3996d(String str) {
            this.f18715a = "";
            this.f18715a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4195f.m5597a("openSDK_LOG.AuthDialog", "-->timeoutUrl: " + this.f18715a + " | mRetryUrl: " + DialogC3986a.this.f18694o);
            if (this.f18715a.equals(DialogC3986a.this.f18694o)) {
                DialogC3986a.this.f18681b.onError(new UiError(BaseConstants.ERR_SDK_FRIENDSHIP_INVALID_ADD_REMARK, "请求页面超时，请稍后重试！", DialogC3986a.this.f18694o));
                DialogC3986a.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m5778a() {
        String str = this.f18680a;
        String str2 = "http://qzs.qq.com/open/mobile/login/qzsjump.html?" + str.substring(str.indexOf("?") + 1);
        C4195f.m5591c("openSDK_LOG.AuthDialog", "-->generateDownloadUrl, url: http://qzs.qq.com/open/mobile/login/qzsjump.html?");
        return str2;
    }

    /* renamed from: b */
    private void m5769b() {
        m5765c();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f18689j = new C4223c(this.f18690k);
        if (Build.VERSION.SDK_INT >= 11) {
            this.f18689j.setLayerType(1, null);
        }
        this.f18689j.setLayoutParams(layoutParams);
        this.f18684e = new FrameLayout(this.f18690k);
        layoutParams.gravity = 17;
        this.f18684e.setLayoutParams(layoutParams);
        this.f18684e.addView(this.f18689j);
        this.f18684e.addView(this.f18686g);
        setContentView(this.f18684e);
    }

    /* renamed from: c */
    private void m5765c() {
        TextView textView;
        this.f18687h = new ProgressBar(this.f18690k);
        this.f18687h.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f18685f = new LinearLayout(this.f18690k);
        if (this.f18688i.equals("action_login")) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 16;
            layoutParams.leftMargin = 5;
            textView = new TextView(this.f18690k);
            if (Locale.getDefault().getLanguage().equals("zh")) {
                textView.setText("登录中...");
            } else {
                textView.setText("Logging in...");
            }
            textView.setTextColor(Color.rgb((int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, (int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, (int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN));
            textView.setTextSize(18.0f);
            textView.setLayoutParams(layoutParams);
        } else {
            textView = null;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        this.f18685f.setLayoutParams(layoutParams2);
        this.f18685f.addView(this.f18687h);
        if (textView != null) {
            this.f18685f.addView(textView);
        }
        this.f18686g = new FrameLayout(this.f18690k);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = 80;
        layoutParams3.rightMargin = 80;
        layoutParams3.topMargin = 40;
        layoutParams3.bottomMargin = 40;
        layoutParams3.gravity = 17;
        this.f18686g.setLayoutParams(layoutParams3);
        this.f18686g.setBackgroundResource(17301504);
        this.f18686g.addView(this.f18685f);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: d */
    private void m5762d() {
        this.f18689j.setVerticalScrollBarEnabled(false);
        this.f18689j.setHorizontalScrollBarEnabled(false);
        this.f18689j.setWebViewClient(new C3990a());
        this.f18689j.setWebChromeClient(new WebChromeClient());
        this.f18689j.clearFormData();
        this.f18689j.clearSslPreferences();
        this.f18689j.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tencent.connect.auth.a.1
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                return true;
            }
        });
        this.f18689j.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.connect.auth.a.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case 0:
                    case 1:
                        if (view.hasFocus()) {
                            return false;
                        }
                        view.requestFocus();
                        return false;
                    default:
                        return false;
                }
            }
        });
        WebSettings settings = this.f18689j.getSettings();
        settings.setSavePassword(false);
        settings.setSaveFormData(false);
        settings.setCacheMode(-1);
        settings.setNeedInitialFocus(false);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setJavaScriptEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setDatabasePath(this.f18690k.getDir("databases", 0).getPath());
        settings.setDomStorageEnabled(true);
        C4195f.m5597a("openSDK_LOG.AuthDialog", "-->mUrl : " + this.f18680a);
        String str = this.f18680a;
        this.f18694o = str;
        this.f18689j.loadUrl(str);
        this.f18689j.setVisibility(4);
        this.f18689j.getSettings().setSavePassword(false);
        this.f18691l.m5636a(new SecureJsInterface(), "SecureJsInterface");
        SecureJsInterface.isPWDEdit = false;
        super.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tencent.connect.auth.a.3
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                try {
                    if (JniInterface.isJniOk) {
                        JniInterface.clearAllPWD();
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m5760e() {
        C3997b a = C3997b.m5745a();
        String c = a.m5742c();
        C3997b.C3998a aVar = new C3997b.C3998a();
        aVar.f18722a = this.f18682c;
        aVar.f18723b = this;
        aVar.f18724c = c;
        String a2 = a.m5744a(aVar);
        String str = this.f18680a;
        String substring = str.substring(0, str.indexOf("?"));
        Bundle b = C4244k.m5451b(this.f18680a);
        b.putString("token_key", c);
        b.putString("serial", a2);
        b.putString("browser", "1");
        this.f18680a = substring + "?" + HttpUtils.encodeUrl(b);
        return C4244k.m5464a(this.f18690k, this.f18680a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m5768b(Context context, String str) {
        try {
            JSONObject d = C4244k.m5445d(str);
            int i = d.getInt("type");
            Toast.makeText(context.getApplicationContext(), d.getString("msg"), i).show();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m5770a(String str, String str2) {
        this.f18689j.loadUrl("javascript:" + str + "(" + str2 + ");void(" + System.currentTimeMillis() + ");");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.f18698s.clear();
        this.f18683d.removeCallbacksAndMessages(null);
        if (isShowing()) {
            super.dismiss();
        }
        C4223c cVar = this.f18689j;
        if (cVar != null) {
            cVar.destroy();
            this.f18689j = null;
        }
    }
}
