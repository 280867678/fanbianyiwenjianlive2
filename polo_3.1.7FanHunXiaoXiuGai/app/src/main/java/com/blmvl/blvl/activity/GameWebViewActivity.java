package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p004v7.app.AppCompatActivity;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.comod.baselib.view.floatball.floatball.FloatBallCfg;
import com.gyf.immersionbar.BarHide;
import me.pzyhe.gdlrup.R;
import p067e.p130f.p131a.p135d.DensityUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p136e.p138c.FloatBallManager;
import p067e.p130f.p131a.p136e.p138c.p139d.FloatMenuCfg;
import p067e.p130f.p131a.p136e.p138c.p139d.MenuItem;
import p067e.p130f.p131a.p136e.p138c.p141f.BackGroudSeletor;
import p067e.p248k.p249a.ImmersionBar;

/* loaded from: classes.dex */
public class GameWebViewActivity extends AppCompatActivity {

    /* renamed from: b */
    public WebView f502b;

    /* renamed from: c */
    public ProgressBar f503c;

    /* renamed from: d */
    public FloatBallManager f504d;

    /* renamed from: com.blmvl.blvl.activity.GameWebViewActivity$a */
    /* loaded from: classes.dex */
    public class C0620a extends MenuItem {
        public C0620a(Drawable drawable) {
            super(drawable);
        }

        @Override // p067e.p130f.p131a.p136e.p138c.p139d.MenuItem
        /* renamed from: a */
        public void mo9038a() {
            try {
                IntentUtil.m9081a(GameWebViewActivity.this, GameRechargeActivity.class);
                GameWebViewActivity.this.f504d.m9056b();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.GameWebViewActivity$b */
    /* loaded from: classes.dex */
    public class C0621b extends MenuItem {
        public C0621b(Drawable drawable) {
            super(drawable);
        }

        @Override // p067e.p130f.p131a.p136e.p138c.p139d.MenuItem
        /* renamed from: a */
        public void mo9038a() {
            if (GameWebViewActivity.this.f502b != null) {
                GameWebViewActivity.this.f502b.reload();
            }
            GameWebViewActivity.this.f504d.m9056b();
        }
    }

    /* renamed from: com.blmvl.blvl.activity.GameWebViewActivity$c */
    /* loaded from: classes.dex */
    public class C0622c extends MenuItem {
        public C0622c(Drawable drawable) {
            super(drawable);
        }

        @Override // p067e.p130f.p131a.p136e.p138c.p139d.MenuItem
        /* renamed from: a */
        public void mo9038a() {
            GameWebViewActivity.this.finish();
            GameWebViewActivity.this.f504d.m9056b();
        }
    }

    /* renamed from: com.blmvl.blvl.activity.GameWebViewActivity$d */
    /* loaded from: classes.dex */
    public class C0623d extends WebViewClient {
        public C0623d(GameWebViewActivity gameWebViewActivity) {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            webView.loadUrl(str);
            return true;
        }
    }

    /* renamed from: com.blmvl.blvl.activity.GameWebViewActivity$e */
    /* loaded from: classes.dex */
    public class C0624e extends WebChromeClient {
        public C0624e() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (i == 100) {
                GameWebViewActivity.this.f503c.setVisibility(8);
            }
        }
    }

    /* renamed from: B */
    public final void m21128B() {
        FloatBallCfg floatBallCfg = new FloatBallCfg(DensityUtil.m9113a(this, 60.0f), BackGroudSeletor.m9029a("ic_game_float_ball", this), FloatBallCfg.Gravity.RIGHT_BOTTOM);
        floatBallCfg.m20056a(false);
        this.f504d = new FloatBallManager(this, floatBallCfg, new FloatMenuCfg(DensityUtil.m9113a(this, 180.0f), DensityUtil.m9113a(this, 60.0f)));
        m21122z();
    }

    /* renamed from: C */
    public final void m21127C() {
        this.f502b = (WebView) findViewById(R.id.webView);
        this.f503c = (ProgressBar) findViewById(R.id.progressbar);
        this.f502b.getSettings().setJavaScriptEnabled(true);
        this.f502b.getSettings().setLoadWithOverviewMode(true);
        this.f502b.getSettings().setUseWideViewPort(true);
        this.f502b.getSettings().setDomStorageEnabled(true);
        this.f502b.getSettings().setSupportZoom(true);
        this.f502b.getSettings().setUseWideViewPort(true);
        this.f502b.getSettings().setLoadWithOverviewMode(true);
        this.f502b.getSettings().setDisplayZoomControls(false);
        this.f502b.getSettings().setAppCacheEnabled(false);
        this.f502b.getSettings().setAllowFileAccess(true);
        this.f502b.requestFocus();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f502b.getSettings().setMixedContentMode(0);
            this.f502b.getSettings().setMixedContentMode(2);
        }
        this.f502b.setWebViewClient(new C0623d(this));
        this.f502b.setWebChromeClient(new C0624e());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        FloatBallManager aVar = this.f504d;
        if (aVar != null) {
            aVar.m9047k();
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5085a(BarHide.FLAG_HIDE_BAR);
        b.m5072c(R.color.black);
        b.m5045w();
        setContentView(R.layout.activity_game_webview);
        m21127C();
        String stringExtra = getIntent().getStringExtra("url");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f502b.loadUrl(stringExtra);
        }
        setRequestedOrientation(0);
        m21128B();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        FloatBallManager aVar = this.f504d;
        if (aVar != null) {
            aVar.m9052f();
        }
    }

    /* renamed from: z */
    public final void m21122z() {
        C0620a aVar = new C0620a(BackGroudSeletor.m9029a("btn_game_recharge", this));
        C0621b bVar = new C0621b(BackGroudSeletor.m9029a("btn_game_refresh", this));
        this.f504d.m9057a(aVar).m9057a(bVar).m9057a(new C0622c(BackGroudSeletor.m9029a("btn_game_back", this))).m9059a();
    }

    /* renamed from: a */
    public static void m21126a(Context context, String str) {
        Intent intent = new Intent(context, GameWebViewActivity.class);
        intent.putExtra("url", str);
        context.startActivity(intent);
    }
}
