package com.gen.p172mh.webapp_extensions.views.p178a;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import com.amazonaws.services.p092s3.internal.Constants;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.views.player.PlayerLoadingView;
import com.gen.p172mh.webapps.listener.PageLoadFinishListener;
import com.gen.p172mh.webapps.listener.WebViewClientLoadListener;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.views.DefaultWebView;
import com.google.gson.Gson;
import io.fabric.sdk.android.services.settings.C17720u;

/* renamed from: com.gen.mh.webapp_extensions.views.a.a */
/* loaded from: classes4.dex */
public class DialogC5512a extends Dialog implements WebViewClientLoadListener {

    /* renamed from: a */
    DefaultWebView f16060a;

    /* renamed from: b */
    AbstractC5516b f16061b;

    /* renamed from: c */
    String f16062c;

    /* renamed from: d */
    PlayerLoadingView f16063d;

    /* renamed from: e */
    Object f16064e;

    /* renamed from: f */
    boolean f16065f = false;

    /* renamed from: g */
    boolean f16066g = false;

    /* renamed from: com.gen.mh.webapp_extensions.views.a.a$b */
    /* loaded from: classes4.dex */
    public interface AbstractC5516b {
        /* renamed from: a */
        void mo51992a(String str, Object obj);
    }

    @Override // com.gen.p172mh.webapps.listener.WebViewClientLoadListener
    public void receiveTitle(String str) {
    }

    public DialogC5512a(@AbstractC0208af Context context, AbstractC5516b bVar) {
        super(context, C5201R.style.clear_dialog_theme);
        this.f16061b = bVar;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5201R.C5205layout.dialog_web_sdk_modal_view);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 1.0f;
        attributes.dimAmount = 0.0f;
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 17;
        window.setAttributes(attributes);
        m51993b();
    }

    /* renamed from: b */
    private void m51993b() {
        this.f16060a = (DefaultWebView) findViewById(C5201R.C5204id.web_view);
        this.f16060a.setNeedInject(false);
        this.f16063d = (PlayerLoadingView) findViewById(C5201R.C5204id.loading);
        this.f16060a.setWebViewClientLoadListener(this);
        this.f16060a.setBackgroundColor(Color.parseColor("#00000000"));
        this.f16060a.addJavascriptInterface(new C5514a(), "opener");
        this.f16060a.addJavascriptInterface(new C5517c(), "mh");
        String str = this.f16062c;
        if (str != null) {
            this.f16060a.loadUrl(str);
        }
        this.f16060a.setPageLoadFinishListener(new PageLoadFinishListener() { // from class: com.gen.mh.webapp_extensions.views.a.a.1
            @Override // com.gen.p172mh.webapps.listener.PageLoadFinishListener
            public void onLoadPageError(RuntimeException runtimeException) {
            }

            @Override // com.gen.p172mh.webapps.listener.PageLoadFinishListener
            public void onLoadPageFinish(String str2) {
                DialogC5512a.this.f16060a.setVisibility(0);
            }
        });
    }

    /* renamed from: a */
    public void m51994a(String str) {
        this.f16062c = str;
        DefaultWebView defaultWebView = this.f16060a;
        if (defaultWebView != null) {
            defaultWebView.loadUrl(str);
        }
    }

    @Override // com.gen.p172mh.webapps.listener.WebViewClientLoadListener
    public void show(boolean z) {
        PlayerLoadingView playerLoadingView = this.f16063d;
        if (playerLoadingView != null) {
            playerLoadingView.setVisibility(z ? 0 : 8);
        }
        if (!z && !this.f16066g) {
            this.f16066g = true;
            m51996a();
        }
    }

    /* renamed from: a */
    public void m51996a() {
        DefaultWebView defaultWebView = this.f16060a;
        if (defaultWebView != null && this.f16064e != null && !this.f16065f) {
            this.f16065f = true;
            String originalUrl = defaultWebView.getOriginalUrl();
            Logger.m51442e("xxx doPostMessage", this.f16064e.toString());
            DefaultWebView defaultWebView2 = this.f16060a;
            defaultWebView2.loadUrl("javascript:window.postMessage(" + this.f16064e + ",'" + originalUrl + "')");
        }
    }

    /* renamed from: a */
    public void m51995a(Object obj) {
        this.f16064e = new Gson().toJson(obj);
        if (this.f16066g) {
            m51996a();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("xxx postData messageDat =");
        Object obj2 = this.f16064e;
        sb.append(obj2 != null ? obj2.toString() : Constants.f8361n);
        Logger.m51443e(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.views.a.a$a */
    /* loaded from: classes4.dex */
    public class C5514a {
        C5514a() {
        }

        @JavascriptInterface
        public void postMessage(final String str) {
            DialogC5512a.this.f16060a.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.a.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (DialogC5512a.this.f16061b != null) {
                        Logger.m51442e("xxx", str);
                        DialogC5512a.this.f16061b.mo51992a(C17720u.f56325aw, str);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.views.a.a$c */
    /* loaded from: classes4.dex */
    public class C5517c {
        C5517c() {
        }

        @JavascriptInterface
        public void close() {
            DialogC5512a.this.f16060a.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.a.a.c.1
                @Override // java.lang.Runnable
                public void run() {
                    Logger.m51443e("close");
                    DialogC5512a.this.dismiss();
                }
            });
        }
    }
}
