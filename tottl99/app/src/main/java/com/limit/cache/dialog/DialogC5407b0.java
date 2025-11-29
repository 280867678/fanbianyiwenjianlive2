package com.limit.cache.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.limit.cache.bean.SystemPlacard;
import com.limit.cache.p337d.C5352i;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p093l.C1444i;

/* renamed from: com.limit.cache.dialog.b0 */
/* loaded from: classes.dex */
public class DialogC5407b0 extends Dialog {

    /* renamed from: a */
    private WebView f20887a;

    /* renamed from: b */
    private final Context f20888b;

    /* renamed from: c */
    private final SystemPlacard f20889c;

    /* renamed from: com.limit.cache.dialog.b0$b */
    /* loaded from: classes.dex */
    private class C5409b extends WebViewClient {
        private C5409b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            DialogC5407b0.this.m24130c();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            C5352i.m23837o(DialogC5407b0.this.f20888b, str);
            return true;
        }
    }

    public DialogC5407b0(Context context, SystemPlacard systemPlacard) {
        super(context, R.style.home_notice_dialog);
        this.f20888b = context;
        this.f20889c = systemPlacard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m24130c() {
        this.f20887a.setBackgroundColor(0);
        this.f20887a.loadUrl("javascript:(function(){var obJs = document.getElementsByTagName('img'); for(var i=0;i<obJs.length;i++){ var img = obJs[i]; img.style.maxWidth = '100%'; img.style.height = '100%';}})()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void mo20933e(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void mo20934g(View view) {
        dismiss();
    }

    /* renamed from: h */
    public void mo20935h() {
        show();
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 17;
        attributes.width = -1;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(false);
    }

    @Override // android.app.Dialog
    @SuppressLint({"SetJavaScriptEnabled"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.layout_home_note);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.sys_note_content_t);
        linearLayout.setLayerType(1, null);
        C1444i.m7378k(this.f20889c.getTitle(), (TextView) findViewById(R.id.sys_note_title_t));
        linearLayout.removeAllViews();
        WebView webView = new WebView(this.f20888b);
        this.f20887a = webView;
        webView.setVerticalScrollBarEnabled(true);
        this.f20887a.setHorizontalScrollBarEnabled(false);
        WebSettings settings = this.f20887a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(true);
        this.f20887a.setWebViewClient(new C5409b());
        this.f20887a.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f20887a.loadDataWithBaseURL(null, this.f20889c.getContent(), "text/html; charset=UTF-8", null, null);
        this.f20887a.setHorizontalScrollBarEnabled(false);
        this.f20887a.setVerticalScrollBarEnabled(false);
        linearLayout.addView(this.f20887a);
        findViewById(R.id.sys_note_info_t).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5407b0.this.mo20933e(view);
            }
        });
        findViewById(R.id.iv_finish).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5407b0.this.mo20934g(view);
            }
        });
    }
}
