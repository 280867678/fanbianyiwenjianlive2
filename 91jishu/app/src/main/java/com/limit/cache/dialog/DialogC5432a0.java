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
import com.limit.cache.p336d.C5377i;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p093l.C1462i;

/* renamed from: com.limit.cache.dialog.a0 */
/* loaded from: classes.dex */
public class DialogC5432a0 extends Dialog {

    /* renamed from: a */
    private WebView f23036a;

    /* renamed from: b */
    private final Context f23037b;

    /* renamed from: c */
    private final SystemPlacard f23038c;

    /* renamed from: com.limit.cache.dialog.a0$b */
    /* loaded from: classes.dex */
    private class C5434b extends WebViewClient {
        private C5434b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            DialogC5432a0.this.m7253c();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            C5377i.m7499o(DialogC5432a0.this.f23037b, str);
            return true;
        }
    }

    public DialogC5432a0(Context context, SystemPlacard systemPlacard) {
        super(context, R.style.home_notice_dialog);
        this.f23037b = context;
        this.f23038c = systemPlacard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7253c() {
        this.f23036a.setBackgroundColor(0);
        this.f23036a.loadUrl("javascript:(function(){var obJs = document.getElementsByTagName('img'); for(var i=0;i<obJs.length;i++){ var img = obJs[i]; img.style.maxWidth = '100%'; img.style.height = '100%';}})()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m7251e(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m7249g(View view) {
        dismiss();
    }

    /* renamed from: h */
    public void m7248h() {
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
        C1462i.m20662k(this.f23038c.getTitle(), (TextView) findViewById(R.id.sys_note_title_t));
        linearLayout.removeAllViews();
        WebView webView = new WebView(this.f23037b);
        this.f23036a = webView;
        webView.setVerticalScrollBarEnabled(true);
        this.f23036a.setHorizontalScrollBarEnabled(false);
        WebSettings settings = this.f23036a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(true);
        this.f23036a.setWebViewClient(new C5434b());
        this.f23036a.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f23036a.loadDataWithBaseURL(null, this.f23038c.getContent(), "text/html; charset=UTF-8", null, null);
        this.f23036a.setHorizontalScrollBarEnabled(false);
        this.f23036a.setVerticalScrollBarEnabled(false);
        linearLayout.addView(this.f23036a);
        findViewById(R.id.sys_note_info_t).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5432a0.this.m7251e(view);
            }
        });
        findViewById(R.id.iv_finish).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5432a0.this.m7249g(view);
            }
        });
    }
}
