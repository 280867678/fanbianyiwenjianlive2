package e.t.a.h.f.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.AppUtils;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.sdk.WebView;
import e.t.a.h.d.o;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ComponentsWebViewDialog.java */
/* loaded from: classes2.dex */
public class u3 extends e.t.a.h.f.b.c4.e {

    /* renamed from: i  reason: collision with root package name */
    public TextView f12950i;
    public TextView j;
    public Html5WebView k;
    public String l;
    public String m;
    public String n;
    public String o;
    public ComponentsEntity p;
    public f.a.y.b t;
    public o v;

    /* renamed from: g  reason: collision with root package name */
    public String f12948g = "open_url";

    /* renamed from: h  reason: collision with root package name */
    public String f12949h = "url";
    public boolean q = false;
    public double r = 1.0d;
    public volatile boolean s = false;
    public boolean u = false;

    /* renamed from: f  reason: collision with root package name */
    public Handler f12947f = new Handler(Looper.getMainLooper());

    /* compiled from: ComponentsWebViewDialog.java */
    /* loaded from: classes2.dex */
    public class a implements f.a.a0.e<h.b.c> {
        public a() {
        }

        /* renamed from: a */
        public void accept(h.b.c cVar) throws Exception {
            u3.this.u = true;
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnTouchListener {
        public b(u3 u3Var) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if ((action != 0 && action != 1) || view.hasFocus()) {
                return false;
            }
            view.requestFocus();
            return false;
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            u3 u3Var = u3.this;
            u3Var.a(u3Var.p);
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u3 u3Var = u3.this;
            u3Var.a(u3Var.r);
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* loaded from: classes2.dex */
    public class e implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f12954b;

        public e(String str) {
            this.f12954b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            u3.this.f12829b.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.f12954b)));
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* loaded from: classes2.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u3.this.v != null) {
                u3.this.v.a();
            }
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* loaded from: classes2.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u3.this.dismiss();
            if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                SLLiveSDK.getSingleton().sdkCallbackListener.onLiveGameJSListener(u3.this.f12829b, "live_open_recharge");
            }
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* loaded from: classes2.dex */
    public class h implements SLLiveSDK.OnCommonCallbackListener {
        public h() {
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
        public void onDataFail(Throwable th, int i2) {
            u3.this.a((String) null);
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
        public void onDataSuccess(Context context, Object obj) {
            if (obj instanceof String) {
                u3.this.a((String) obj);
            }
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* loaded from: classes2.dex */
    public class i implements f.a.a0.a {
        public i() {
        }

        @Override // f.a.a0.a
        public void run() throws Exception {
            u3.this.u = false;
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* loaded from: classes2.dex */
    public class j implements f.a.a0.e<Long> {
        public j(u3 u3Var) {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* loaded from: classes2.dex */
    public class k extends Html5WebView.b {
        public k() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!u3.this.s) {
                u3.this.a(2);
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            u3.this.s = false;
            if (u3.this.q) {
                u3.this.a(1);
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            super.onReceivedError(webView, i2, str, str2);
            if (Build.VERSION.SDK_INT < 23) {
                u3.this.s = true;
                u3.this.a(3);
            }
        }

        @Override // com.slzhibo.library.ui.view.widget.Html5WebView.b, com.tencent.smtt.sdk.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith("http") && !str.startsWith("https")) {
                return true;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                return false;
            }
            webView.loadUrl(str);
            return true;
        }

        public /* synthetic */ k(u3 u3Var, b bVar) {
            this();
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                u3.this.s = true;
                u3.this.a(3);
            }
        }
    }

    public u3(@NonNull Context context, o oVar) {
        super(context);
        this.v = oVar;
    }

    @Override // e.t.a.h.f.b.c4.e
    public float c() {
        return 0.0f;
    }

    @Override // e.t.a.h.f.b.c4.e
    public void h() {
        this.k.setOnTouchListener(new b(this));
        this.j.setOnClickListener(new c());
    }

    @Override // e.t.a.h.f.b.c4.e
    public void j() {
        this.k = (Html5WebView) findViewById(R$id.web_view);
        this.j = (TextView) findViewById(R$id.tv_loading_fail);
        this.f12950i = (TextView) findViewById(R$id.tv_loading_view);
        m();
    }

    @Override // e.t.a.h.f.b.c4.e
    public boolean l() {
        return true;
    }

    public final void m() {
        this.k.setBackgroundColor(0);
        this.k.setWebViewClient(new k(this, null));
        this.k.addJavascriptInterface(this, "messageHandlers");
    }

    public void n() {
        f.a.y.b bVar = this.t;
        if (bVar != null && !bVar.isDisposed()) {
            this.u = false;
            this.t.dispose();
        }
    }

    public final void o() {
        a(1);
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAppCommonCallbackListener(this.f12829b, 273, new h());
        }
    }

    public final void p() {
        if (this.q) {
            o();
            return;
        }
        Html5WebView html5WebView = this.k;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.l);
        }
    }

    public final void q() {
        this.t = f.a.f.a(0L, 61L, 0L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).b(new a()).a(new j(this)).a(new i()).d();
    }

    @JavascriptInterface
    public double receiveMessageFromJS(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("action");
            if (string.equals("change_webview_frame")) {
                double d2 = jSONObject.getDouble("proportion");
                double d3 = this.f12830c;
                double d4 = this.f12831d;
                Double.isNaN(d3);
                Double.isNaN(d4);
                double d5 = d3 / d4;
                if (d2 < d5) {
                    d2 = d5;
                }
                this.f12947f.post(new d());
                return d2;
            } else if (TextUtils.equals(string, this.f12948g)) {
                this.f12947f.post(new e(jSONObject.getString(this.f12949h)));
                return 0.0d;
            } else if (TextUtils.equals(string, "live_money_changed")) {
                this.f12947f.post(new f());
                return 0.0d;
            } else if (!TextUtils.equals(string, "live_open_recharge")) {
                return 0.0d;
            } else {
                this.f12947f.post(new g());
                return 0.0d;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
            return 0.0d;
        }
    }

    @Override // e.t.a.h.f.b.c4.e
    public int f() {
        return R$layout.fq_dialog_bottom_webview_game;
    }

    public final void a(int i2) {
        int i3 = 0;
        this.f12950i.setVisibility(i2 == 1 ? 0 : 4);
        this.j.setVisibility(i2 == 3 ? 0 : 4);
        Html5WebView html5WebView = this.k;
        if (html5WebView != null) {
            if (i2 != 2) {
                i3 = 4;
            }
            html5WebView.setVisibility(i3);
        }
    }

    public void a(boolean z, String str, String str2, ComponentsEntity componentsEntity) {
        this.q = z;
        this.m = str;
        this.n = str2;
        ComponentsEntity componentsEntity2 = this.p;
        if (componentsEntity2 == null) {
            a(componentsEntity);
        } else if (!TextUtils.equals(componentsEntity2.id, componentsEntity.id)) {
            a(componentsEntity);
        } else {
            this.p = componentsEntity;
            ComponentsEntity componentsEntity3 = this.p;
            this.r = componentsEntity3 != null ? componentsEntity3.getHeightProportion() : 1.0d;
            ComponentsEntity componentsEntity4 = this.p;
            String str3 = "";
            this.l = componentsEntity4 != null ? componentsEntity4.targetUrl : str3;
            ComponentsEntity componentsEntity5 = this.p;
            if (componentsEntity5 != null) {
                str3 = componentsEntity5.ratio;
            }
            this.o = str3;
            if (!this.u) {
                a(componentsEntity);
            }
        }
        a(this.r);
        show();
    }

    public final void a(ComponentsEntity componentsEntity) {
        n();
        this.p = componentsEntity;
        ComponentsEntity componentsEntity2 = this.p;
        this.r = componentsEntity2 != null ? componentsEntity2.getHeightProportion() : 1.0d;
        ComponentsEntity componentsEntity3 = this.p;
        String str = "";
        this.l = componentsEntity3 != null ? componentsEntity3.targetUrl : str;
        ComponentsEntity componentsEntity4 = this.p;
        if (componentsEntity4 != null) {
            str = componentsEntity4.ratio;
        }
        this.o = str;
        if (!this.u) {
            p();
            q();
        }
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            a(3);
            return;
        }
        this.l = AppUtils.getComponentsGameWebUrl(this.p, str, this.m, this.n, this.o);
        Html5WebView html5WebView = this.k;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.l);
        }
    }
}
