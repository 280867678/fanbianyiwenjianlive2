package com.slzhibo.library.p018ui.view.dialog;

import android.annotation.TargetApi;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.dialog.WebViewDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.widget.Html5WebView;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.DownloadListener;
import com.tencent.smtt.sdk.WebView;

/* renamed from: com.slzhibo.library.ui.view.dialog.WebViewDialog */
/* loaded from: classes2.dex */
public class WebViewDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public ProgressBar f7560f;

    /* renamed from: g */
    public FrameLayout f7561g;

    /* renamed from: h */
    public FrameLayout f7562h;

    /* renamed from: i */
    public Html5WebView f7563i;

    /* renamed from: j */
    public String f7564j;

    /* renamed from: k */
    public String f7565k;

    /* renamed from: l */
    public volatile boolean f7566l = false;

    /* renamed from: com.slzhibo.library.ui.view.dialog.WebViewDialog$a */
    /* loaded from: classes2.dex */
    public class DialogInterface$OnKeyListenerC2741a implements DialogInterface.OnKeyListener {
        public DialogInterface$OnKeyListenerC2741a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0 || i != 4 || WebViewDialog.this.f7563i == null || !WebViewDialog.this.f7563i.canGoBack()) {
                return false;
            }
            WebViewDialog.this.f7563i.goBack();
            return true;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.WebViewDialog$b */
    /* loaded from: classes2.dex */
    public class C2742b extends Html5WebView.C2839a {
        public C2742b() {
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            WebViewDialog.this.f7560f.setProgress(i);
        }

        public /* synthetic */ C2742b(WebViewDialog webViewDialog, DialogInterface$OnKeyListenerC2741a aVar) {
            this();
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7565k = bundle.getString("title");
        this.f7564j = bundle.getString("url");
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return this.f7670e;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_bottom_webview;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_btn_reload).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.r3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WebViewDialog.this.m14808a(view2);
            }
        });
        Dialog dialog = this.f7668c;
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface$OnKeyListenerC2741a());
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_title);
        this.f7560f = (ProgressBar) view.findViewById(R$id.f4542pb);
        this.f7561g = (FrameLayout) view.findViewById(R$id.fl_content_view);
        this.f7562h = (FrameLayout) view.findViewById(R$id.fl_retry_view);
        textView.setText(TextUtils.isEmpty(this.f7565k) ? "" : this.f7565k);
        m14799r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        Html5WebView html5WebView = this.f7563i;
        if (html5WebView != null) {
            html5WebView.m14368j();
            this.f7563i = null;
        }
        super.onDestroy();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onPause() {
        super.onPause();
        Html5WebView html5WebView = this.f7563i;
        if (html5WebView != null) {
            html5WebView.onPause();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        Html5WebView html5WebView = this.f7563i;
        if (html5WebView != null) {
            html5WebView.onResume();
        }
    }

    /* renamed from: r */
    public final void m14799r() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f7563i = new Html5WebView(this.mContext.getApplicationContext());
        this.f7563i.setLayoutParams(layoutParams);
        this.f7561g.addView(this.f7563i);
        this.f7563i.setWebChromeClient(new C2742b(this, null));
        this.f7563i.setWebViewClient(new C2743c());
        this.f7563i.setDownloadListener(new DownloadListener() { // from class: e.t.a.h.f.b.q3
            @Override // com.tencent.smtt.sdk.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                WebViewDialog.this.m14803a(str, str2, str3, str4, j);
            }
        });
        Html5WebView html5WebView = this.f7563i;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.f7564j);
        }
    }

    /* renamed from: t */
    public final void m14798t() {
        this.f7566l = true;
        m14809a(3);
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.WebViewDialog$c */
    /* loaded from: classes2.dex */
    public class C2743c extends Html5WebView.C2840b {
        public C2743c() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (WebViewDialog.this.f7566l) {
                WebViewDialog.this.m14798t();
                return;
            }
            WebViewDialog.this.f7566l = false;
            WebViewDialog.this.m14809a(2);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            WebViewDialog.this.f7566l = false;
            WebViewDialog.this.m14809a(1);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (Build.VERSION.SDK_INT < 23) {
                WebViewDialog.this.m14798t();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame()) {
                WebViewDialog.this.m14798t();
            }
        }

        @Override // com.slzhibo.library.p018ui.view.widget.Html5WebView.C2840b, com.tencent.smtt.sdk.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("pt://")) {
                try {
                    WebViewDialog.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                } catch (Exception unused) {
                    webView.loadUrl("https://www.potato.im/p/androids");
                }
                return false;
            } else if (!str.startsWith("http") || !str.startsWith("https")) {
                return true;
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    return false;
                }
                webView.loadUrl(str);
                return true;
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                WebViewDialog.this.m14798t();
            }
        }
    }

    /* renamed from: a */
    public static WebViewDialog m14804a(String str, String str2) {
        Bundle bundle = new Bundle();
        WebViewDialog webViewDialog = new WebViewDialog();
        bundle.putString("title", str);
        bundle.putString("url", str2);
        webViewDialog.setArguments(bundle);
        return webViewDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m14808a(View view) {
        Html5WebView html5WebView = this.f7563i;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.f7564j);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m14803a(String str, String str2, String str3, String str4, long j) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m14809a(int i) {
        int i2 = 0;
        this.f7560f.setVisibility(i == 1 ? 0 : 8);
        this.f7562h.setVisibility(i == 3 ? 0 : 4);
        Html5WebView html5WebView = this.f7563i;
        if (html5WebView != null) {
            if (i != 2) {
                i2 = 4;
            }
            html5WebView.setVisibility(i2);
        }
    }
}
