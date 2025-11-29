package com.one.cucumber.p292ui.main;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.loading.Gloading;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.GameActivity */
/* loaded from: classes4.dex */
public class GameActivity extends BaseActivity implements AbstractC9823b {

    /* renamed from: a */
    private static final String f32343a = "game_url";

    /* renamed from: b */
    private static final String f32344b = "KEY_DIRECTION";

    /* renamed from: c */
    private static final String f32345c = "appid";

    /* renamed from: d */
    private WebView f32346d;

    /* renamed from: e */
    private Gloading.Holder f32347e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.main.GameActivity$UIState */
    /* loaded from: classes4.dex */
    public enum UIState {
        LOADING(101),
        LINK_ERROR(102),
        NO_NET(103),
        LOADING_SUCCESS(104);
        
        private int type;

        UIState(int i) {
            this.type = i;
        }

        public int getType() {
            return this.type;
        }
    }

    /* renamed from: a */
    public static void m39545a(Context context, String str, String str2) {
        Intent intent = new Intent(context, GameActivity.class);
        intent.putExtra(f32343a, str);
        intent.putExtra(f32345c, str2);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m39546a(Context context, String str, int i) {
        Intent intent = new Intent(context, GameActivity.class);
        intent.putExtra(f32343a, str);
        intent.putExtra(f32344b, i);
        context.startActivity(intent);
    }

    /* renamed from: b */
    private void m39541b() {
        C7741b.m43991b(this);
        C7741b.m44000a(this, -16777216, 0);
        C7741b.m43971f(this);
        setBlackNavigationBarColor();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m39541b();
        if (getIntent().getIntExtra(f32344b, 1) == 1) {
            setRequestedOrientation(0);
        } else {
            setRequestedOrientation(1);
        }
        getWindow().setFlags(1024, 1024);
        this.f32347e = Gloading.inject(this.f32346d).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$GameActivity$bnzjwuwL2kQfON-LQujB74ZDRtg
            @Override // java.lang.Runnable
            public final void run() {
                GameActivity.this.m39539c();
            }
        });
        this.f32346d.setWebChromeClient(new WebChromeClient());
        WebSettings settings = this.f32346d.getSettings();
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setAppCacheEnabled(true);
        settings.setDomStorageEnabled(true);
        this.f32346d.setWebViewClient(new WebViewClient() { // from class: com.one.cucumber.ui.main.GameActivity.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                GameActivity.this.m39544a(UIState.LOADING_SUCCESS);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.loadUrl(str);
                return true;
            }
        });
        m39539c();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_game;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32346d = (WebView) findViewById(C8607R.C8610id.webView);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_game);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.iv_game) {
            m39537e();
        }
    }

    @Override // com.one.cucumber.p292ui.main.AbstractC9823b
    /* renamed from: a */
    public void mo39131a(String str) {
        this.f32346d.loadUrl(str);
    }

    @Override // com.one.cucumber.p292ui.main.AbstractC9823b
    /* renamed from: a */
    public void mo39133a() {
        m39544a(UIState.NO_NET);
    }

    @Override // com.one.cucumber.p292ui.main.AbstractC9823b
    /* renamed from: a */
    public void mo39132a(Exception exc) {
        m39544a(UIState.LINK_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m39539c() {
        m39544a(UIState.LOADING);
        this.f32346d.loadUrl(m39538d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.main.GameActivity$4 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C96744 {

        /* renamed from: a */
        static final /* synthetic */ int[] f32351a = new int[UIState.values().length];

        static {
            try {
                f32351a[UIState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32351a[UIState.NO_NET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32351a[UIState.LINK_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32351a[UIState.LOADING_SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39544a(UIState uIState) {
        int i = C96744.f32351a[uIState.ordinal()];
        if (i == 1) {
            this.f32347e.showLoading();
        } else if (i == 2) {
            this.f32347e.showNetError();
        } else if (i == 3) {
            this.f32347e.showLoadingStatus(4, C8607R.C8609drawable.interaction_page_abnormal_usuallyused_img, C8607R.string.game_into_fail, true);
        } else if (i == 4) {
            this.f32347e.showLoadSuccess();
        }
    }

    /* renamed from: d */
    private String m39538d() {
        return getIntent().getStringExtra(f32343a);
    }

    /* renamed from: a */
    public static <T> boolean m39542a(List<T> list) {
        return (list == null || list.size() == 0) ? false : true;
    }

    /* renamed from: b */
    public static <T> boolean m39540b(List<T> list) {
        return !m39542a(list);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        m39537e();
    }

    /* renamed from: e */
    private void m39537e() {
        new AlertDialog.Builder(this).setTitle(getString(C8607R.string.game_out)).setMessage(getString(C8607R.string.leave_here)).setNegativeButton(getString(C8607R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.one.cucumber.ui.main.GameActivity.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setPositiveButton(getString(C8607R.string.sure), new DialogInterface.OnClickListener() { // from class: com.one.cucumber.ui.main.GameActivity.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                GameActivity.this.finish();
            }
        }).create().show();
    }
}
