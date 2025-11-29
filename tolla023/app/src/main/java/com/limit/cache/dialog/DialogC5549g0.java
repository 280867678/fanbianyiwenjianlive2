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
import com.limit.cache.p341d.C5477j;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1478j;

/* renamed from: com.limit.cache.dialog.g0 */
/* loaded from: classes.dex */
public class DialogC5549g0 extends Dialog {

    /* renamed from: a */
    private WebView f23344a;

    /* renamed from: b */
    private final Context f23345b;

    /* renamed from: c */
    private final SystemPlacard f23346c;

    /* renamed from: com.limit.cache.dialog.g0$b */
    /* loaded from: classes.dex */
    private class C5551b extends WebViewClient {
        private C5551b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            DialogC5549g0.this.m8011c();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            C5477j.m8294s(DialogC5549g0.this.f23345b, str);
            return true;
        }
    }

    public DialogC5549g0(Context context, SystemPlacard systemPlacard) {
        super(context, R.style.home_notice_dialog);
        this.f23345b = context;
        this.f23346c = systemPlacard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m8011c() {
        this.f23344a.setBackgroundColor(0);
        this.f23344a.loadUrl("javascript:(function(){var obJs = document.getElementsByTagName('img'); for(var i=0;i<obJs.length;i++){ var img = obJs[i]; img.style.maxWidth = '100%'; img.style.height = '100%';}})()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m8009e(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m8007g(View view) {
        dismiss();
    }

    /* renamed from: h */
    public void m8006h() {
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
        C1478j.m21679o(this.f23346c.getTitle(), (TextView) findViewById(R.id.sys_note_title_t));
        linearLayout.removeAllViews();
        WebView webView = new WebView(this.f23345b);
        this.f23344a = webView;
        webView.setVerticalScrollBarEnabled(true);
        this.f23344a.setHorizontalScrollBarEnabled(false);
        WebSettings settings = this.f23344a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(true);
        this.f23344a.setWebViewClient(new C5551b());
        this.f23344a.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f23344a.loadDataWithBaseURL(null, this.f23346c.getContent(), "text/html; charset=UTF-8", null, null);
        this.f23344a.setHorizontalScrollBarEnabled(false);
        this.f23344a.setVerticalScrollBarEnabled(false);
        linearLayout.addView(this.f23344a);
        findViewById(R.id.sys_note_info_t).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5549g0.this.m8009e(view);
            }
        });
        findViewById(R.id.iv_finish).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5549g0.this.m8007g(view);
            }
        });
    }
}
