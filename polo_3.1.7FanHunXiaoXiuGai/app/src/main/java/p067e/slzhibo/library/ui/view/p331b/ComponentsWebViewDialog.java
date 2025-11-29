package p067e.slzhibo.library.ui.view.p331b;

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
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p067e.slzhibo.library.ui.p325d.WebViewJSCallback;
import p067e.slzhibo.library.ui.view.p331b.p333c4.BaseGeneralDialog;
import io1.reactivex.Flowable;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;
import org1.p534b.AbstractC6273c;

/* renamed from: e.t.a.h.f.b.u3 */
/* loaded from: classes2.dex */
public class ComponentsWebViewDialog extends BaseGeneralDialog {

    /* renamed from: i */
    public TextView f18768i;

    /* renamed from: j */
    public TextView f18769j;

    /* renamed from: k */
    public Html5WebView f18770k;

    /* renamed from: l */
    public String f18771l;

    /* renamed from: m */
    public String f18772m;

    /* renamed from: n */
    public String f18773n;

    /* renamed from: o */
    public String f18774o;

    /* renamed from: p */
    public ComponentsEntity f18775p;

    /* renamed from: t */
    public Disposable f18779t;

    /* renamed from: v */
    public WebViewJSCallback f18781v;

    /* renamed from: g */
    public String f18766g = "open_url";

    /* renamed from: h */
    public String f18767h = "url";

    /* renamed from: q */
    public boolean f18776q = false;

    /* renamed from: r */
    public double f18777r = 1.0d;

    /* renamed from: s */
    public volatile boolean f18778s = false;

    /* renamed from: u */
    public boolean f18780u = false;

    /* renamed from: f */
    public Handler f18765f = new Handler(Looper.getMainLooper());

    /* compiled from: ComponentsWebViewDialog.java */
    /* renamed from: e.t.a.h.f.b.u3$a */
    /* loaded from: classes2.dex */
    public class C5709a implements Consumer<AbstractC6273c> {
        public C5709a() {
        }

        /* renamed from: a */
        public void accept(AbstractC6273c cVar) throws Exception {
            ComponentsWebViewDialog.this.f18780u = true;
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* renamed from: e.t.a.h.f.b.u3$b */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC5710b implements View.OnTouchListener {
        public View$OnTouchListenerC5710b(ComponentsWebViewDialog u3Var) {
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
    /* renamed from: e.t.a.h.f.b.u3$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC5711c implements View.OnClickListener {
        public View$OnClickListenerC5711c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ComponentsWebViewDialog u3Var = ComponentsWebViewDialog.this;
            u3Var.m3414a(u3Var.f18775p);
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* renamed from: e.t.a.h.f.b.u3$d */
    /* loaded from: classes2.dex */
    public class RunnableC5712d implements Runnable {
        public RunnableC5712d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentsWebViewDialog u3Var = ComponentsWebViewDialog.this;
            u3Var.m3445a(u3Var.f18777r);
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* renamed from: e.t.a.h.f.b.u3$e */
    /* loaded from: classes2.dex */
    public class RunnableC5713e implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f18785b;

        public RunnableC5713e(String str) {
            this.f18785b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentsWebViewDialog.this.f18647b.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.f18785b)));
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* renamed from: e.t.a.h.f.b.u3$f */
    /* loaded from: classes2.dex */
    public class RunnableC5714f implements Runnable {
        public RunnableC5714f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ComponentsWebViewDialog.this.f18781v != null) {
                ComponentsWebViewDialog.this.f18781v.mo4262a();
            }
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* renamed from: e.t.a.h.f.b.u3$g */
    /* loaded from: classes2.dex */
    public class RunnableC5715g implements Runnable {
        public RunnableC5715g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentsWebViewDialog.this.dismiss();
            if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                SLLiveSDK.getSingleton().sdkCallbackListener.onLiveGameJSListener(ComponentsWebViewDialog.this.f18647b, "live_open_recharge");
            }
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* renamed from: e.t.a.h.f.b.u3$h */
    /* loaded from: classes2.dex */
    public class C5716h implements SLLiveSDK.OnCommonCallbackListener {
        public C5716h() {
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
        public void onDataFail(Throwable th, int i) {
            ComponentsWebViewDialog.this.m3408a((String) null);
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
        public void onDataSuccess(Context context, Object obj) {
            if (obj instanceof String) {
                ComponentsWebViewDialog.this.m3408a((String) obj);
            }
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* renamed from: e.t.a.h.f.b.u3$i */
    /* loaded from: classes2.dex */
    public class C5717i implements Action {
        public C5717i() {
        }

        @Override // p481f.p482a.p483a0.Action
        public void run() throws Exception {
            ComponentsWebViewDialog.this.f18780u = false;
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* renamed from: e.t.a.h.f.b.u3$j */
    /* loaded from: classes2.dex */
    public class C5718j implements Consumer<Long> {
        public C5718j(ComponentsWebViewDialog u3Var) {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
        }
    }

    /* compiled from: ComponentsWebViewDialog.java */
    /* renamed from: e.t.a.h.f.b.u3$k */
    /* loaded from: classes2.dex */
    public class C5719k extends Html5WebView.C2840b {
        public C5719k() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!ComponentsWebViewDialog.this.f18778s) {
                ComponentsWebViewDialog.this.m3415a(2);
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            ComponentsWebViewDialog.this.f18778s = false;
            if (ComponentsWebViewDialog.this.f18776q) {
                ComponentsWebViewDialog.this.m3415a(1);
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (Build.VERSION.SDK_INT < 23) {
                ComponentsWebViewDialog.this.f18778s = true;
                ComponentsWebViewDialog.this.m3415a(3);
            }
        }

        @Override // com.slzhibo.library.p018ui.view.widget.Html5WebView.C2840b, com.tencent.smtt.sdk.WebViewClient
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

        public /* synthetic */ C5719k(ComponentsWebViewDialog u3Var, View$OnTouchListenerC5710b bVar) {
            this();
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                ComponentsWebViewDialog.this.f18778s = true;
                ComponentsWebViewDialog.this.m3415a(3);
            }
        }
    }

    public ComponentsWebViewDialog(@NonNull Context context, WebViewJSCallback oVar) {
        super(context);
        this.f18781v = oVar;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.p333c4.BaseGeneralDialog
    /* renamed from: c */
    public float mo3404c() {
        return 0.0f;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.p333c4.BaseGeneralDialog
    /* renamed from: h */
    public void mo3362h() {
        this.f18770k.setOnTouchListener(new View$OnTouchListenerC5710b(this));
        this.f18769j.setOnClickListener(new View$OnClickListenerC5711c());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.p333c4.BaseGeneralDialog
    /* renamed from: j */
    public void mo3359j() {
        this.f18770k = (Html5WebView) findViewById(R$id.web_view);
        this.f18769j = (TextView) findViewById(R$id.tv_loading_fail);
        this.f18768i = (TextView) findViewById(R$id.tv_loading_view);
        m3397m();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.p333c4.BaseGeneralDialog
    /* renamed from: l */
    public boolean mo3398l() {
        return true;
    }

    /* renamed from: m */
    public final void m3397m() {
        this.f18770k.setBackgroundColor(0);
        this.f18770k.setWebViewClient(new C5719k(this, null));
        this.f18770k.addJavascriptInterface(this, "messageHandlers");
    }

    /* renamed from: n */
    public void m3396n() {
        Disposable bVar = this.f18779t;
        if (bVar != null && !bVar.isDisposed()) {
            this.f18780u = false;
            this.f18779t.dispose();
        }
    }

    /* renamed from: o */
    public final void m3395o() {
        m3415a(1);
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAppCommonCallbackListener(this.f18647b, 273, new C5716h());
        }
    }

    /* renamed from: p */
    public final void m3394p() {
        if (this.f18776q) {
            m3395o();
            return;
        }
        Html5WebView html5WebView = this.f18770k;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.f18771l);
        }
    }

    /* renamed from: q */
    public final void m3393q() {
        this.f18779t = Flowable.m577a(0L, 61L, 0L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m557b(new C5709a()).m570a(new C5718j(this)).m571a(new C5717i()).m553d();
    }

    @JavascriptInterface
    public double receiveMessageFromJS(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("action");
            if (string.equals("change_webview_frame")) {
                double d = jSONObject.getDouble("proportion");
                double d2 = this.f18648c;
                double d3 = this.f18649d;
                Double.isNaN(d2);
                Double.isNaN(d3);
                double d4 = d2 / d3;
                if (d < d4) {
                    d = d4;
                }
                this.f18765f.post(new RunnableC5712d());
                return d;
            } else if (TextUtils.equals(string, this.f18766g)) {
                this.f18765f.post(new RunnableC5713e(jSONObject.getString(this.f18767h)));
                return 0.0d;
            } else if (TextUtils.equals(string, "live_money_changed")) {
                this.f18765f.post(new RunnableC5714f());
                return 0.0d;
            } else if (!TextUtils.equals(string, "live_open_recharge")) {
                return 0.0d;
            } else {
                this.f18765f.post(new RunnableC5715g());
                return 0.0d;
            }
        } catch (JSONException e) {
            e.printStackTrace();
            return 0.0d;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p331b.p333c4.BaseGeneralDialog
    /* renamed from: f */
    public int mo3366f() {
        return R$layout.fq_dialog_bottom_webview_game;
    }

    /* renamed from: a */
    public final void m3415a(int i) {
        int i2 = 0;
        this.f18768i.setVisibility(i == 1 ? 0 : 4);
        this.f18769j.setVisibility(i == 3 ? 0 : 4);
        Html5WebView html5WebView = this.f18770k;
        if (html5WebView != null) {
            if (i != 2) {
                i2 = 4;
            }
            html5WebView.setVisibility(i2);
        }
    }

    /* renamed from: a */
    public void m3407a(boolean z, String str, String str2, ComponentsEntity componentsEntity) {
        this.f18776q = z;
        this.f18772m = str;
        this.f18773n = str2;
        ComponentsEntity componentsEntity2 = this.f18775p;
        if (componentsEntity2 == null) {
            m3414a(componentsEntity);
        } else if (!TextUtils.equals(componentsEntity2.f4633id, componentsEntity.f4633id)) {
            m3414a(componentsEntity);
        } else {
            this.f18775p = componentsEntity;
            ComponentsEntity componentsEntity3 = this.f18775p;
            this.f18777r = componentsEntity3 != null ? componentsEntity3.getHeightProportion() : 1.0d;
            ComponentsEntity componentsEntity4 = this.f18775p;
            String str3 = "";
            this.f18771l = componentsEntity4 != null ? componentsEntity4.targetUrl : str3;
            ComponentsEntity componentsEntity5 = this.f18775p;
            if (componentsEntity5 != null) {
                str3 = componentsEntity5.ratio;
            }
            this.f18774o = str3;
            if (!this.f18780u) {
                m3414a(componentsEntity);
            }
        }
        m3445a(this.f18777r);
        show();
    }

    /* renamed from: a */
    public final void m3414a(ComponentsEntity componentsEntity) {
        m3396n();
        this.f18775p = componentsEntity;
        ComponentsEntity componentsEntity2 = this.f18775p;
        this.f18777r = componentsEntity2 != null ? componentsEntity2.getHeightProportion() : 1.0d;
        ComponentsEntity componentsEntity3 = this.f18775p;
        String str = "";
        this.f18771l = componentsEntity3 != null ? componentsEntity3.targetUrl : str;
        ComponentsEntity componentsEntity4 = this.f18775p;
        if (componentsEntity4 != null) {
            str = componentsEntity4.ratio;
        }
        this.f18774o = str;
        if (!this.f18780u) {
            m3394p();
            m3393q();
        }
    }

    /* renamed from: a */
    public final void m3408a(String str) {
        if (TextUtils.isEmpty(str)) {
            m3415a(3);
            return;
        }
        this.f18771l = AppUtils.getComponentsGameWebUrl(this.f18775p, str, this.f18772m, this.f18773n, this.f18774o);
        Html5WebView html5WebView = this.f18770k;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.f18771l);
        }
    }
}
