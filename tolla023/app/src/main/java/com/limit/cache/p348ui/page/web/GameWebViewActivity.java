package com.limit.cache.p348ui.page.web;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.limit.cache.p348ui.fragment.web.AppWebFragment;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.page.web.GameWebViewActivity */
/* loaded from: classes.dex */
public final class GameWebViewActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f25186u;

    /* renamed from: Q0 */
    private final void m5470Q0() {
        Class<?> cls;
        findViewById(R.id.toolbar).setVisibility(8);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        this.f25186u = new AppWebFragment(extras.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL), extras.getBoolean("need_top_pad", true), extras.getBoolean("need_float_btn", true));
        AbstractC0579r m25198i = m25370m0().m25198i();
        C7603l.m1981d(m25198i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f25186u;
        C7603l.m1982c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f25186u;
        String str = null;
        if (appWebFragment2 != null && (cls = appWebFragment2.getClass()) != null) {
            str = cls.getSimpleName();
        }
        m25198i.m25098c(R.id.fl, appWebFragment, str);
        m25198i.mo25093h();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f25186u;
        boolean z = false;
        if (appWebFragment != null && !appWebFragment.m6839V()) {
            z = true;
        }
        if (z) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_game_webview);
        C5160h.m9301q0(this).m9308n(true).m9356D(EnumC5152b.FLAG_HIDE_BAR).m9343Q(true).m9355E();
        m5470Q0();
    }
}
