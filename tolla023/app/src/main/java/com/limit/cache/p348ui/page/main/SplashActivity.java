package com.limit.cache.p348ui.page.main;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import cn.bingoogolapple.bgabanner.BGABanner;
import cn.bingoogolapple.bgabanner.C3283c;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.SplashActivity */
/* loaded from: classes.dex */
public final class SplashActivity extends PlayerBaseActivity {
    /* renamed from: Q0 */
    private final void m6368Q0() {
        C3283c c3283c = new C3283c(1080, 1920, 320.0f, 640.0f);
        BGABanner bGABanner = (BGABanner) findViewById(R$id.banner_guide_background);
        C7603l.m1982c(bGABanner);
        bGABanner.m15690w(c3283c, ImageView.ScaleType.FIT_CENTER, R.drawable.loading_01, R.drawable.loading_02, R.drawable.loading_03);
    }

    /* renamed from: R0 */
    private final void m6367R0() {
        C5160h.m9301q0(this).m9356D(EnumC5152b.FLAG_HIDE_BAR).m9355E();
    }

    /* renamed from: T0 */
    private final void m6365T0() {
        BGABanner bGABanner = (BGABanner) findViewById(R$id.banner_guide_background);
        C7603l.m1982c(bGABanner);
        bGABanner.m15688y(R.id.btn_guide_enter, R.id.tv_guide_skip, new BGABanner.AbstractC3276e() { // from class: com.limit.cache.ui.page.main.m0
            @Override // cn.bingoogolapple.bgabanner.BGABanner.AbstractC3276e
            /* renamed from: a */
            public final void mo6167a() {
                SplashActivity.m6364U0(SplashActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public static final void m6364U0(SplashActivity splashActivity) {
        C7603l.m1980e(splashActivity, "this$0");
        splashActivity.startActivity(new Intent(splashActivity, MainActivity.class));
        splashActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_splash);
        m6367R0();
        m6365T0();
        m6368Q0();
    }
}
