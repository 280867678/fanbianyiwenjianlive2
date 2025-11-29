package com.limit.cache.p342ui.page.web;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.gyf.immersionbar.C5087h;
import com.gyf.immersionbar.EnumC5079b;
import com.limit.cache.p342ui.fragment.web.AppWebFragment;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.page.web.GameWebViewActivity */
/* loaded from: classes.dex */
public final class GameWebViewActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f24440u;

    /* renamed from: G0 */
    private final void m5339G0() {
        Class<?> cls;
        findViewById(R.id.toolbar).setVisibility(8);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        this.f24440u = new AppWebFragment(extras.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL), extras.getBoolean("need_top_pad", true), extras.getBoolean("need_float_btn", true));
        AbstractC0579r m24163i = m24335c0().m24163i();
        C7261l.m1864d(m24163i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f24440u;
        C7261l.m1865c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f24440u;
        String str = null;
        if (appWebFragment2 != null && (cls = appWebFragment2.getClass()) != null) {
            str = cls.getSimpleName();
        }
        m24163i.m24063c(R.id.fl, appWebFragment, str);
        m24163i.mo24058h();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f24440u;
        boolean z = false;
        if (appWebFragment != null && !appWebFragment.m6400Q()) {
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
        C5087h.m8391q0(this).m8398n(true).m8446D(EnumC5079b.FLAG_HIDE_BAR).m8433Q(true).m8445E();
        m5339G0();
    }
}
