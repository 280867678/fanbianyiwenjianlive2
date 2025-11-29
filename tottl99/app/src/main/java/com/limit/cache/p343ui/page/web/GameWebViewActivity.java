package com.limit.cache.p343ui.page.web;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0568r;
import com.basics.frame.base.BaseActivity;
import com.gyf.immersionbar.C5062h;
import com.gyf.immersionbar.EnumC5054b;
import com.limit.cache.p343ui.fragment.web.AppWebFragment;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.page.web.GameWebViewActivity */
/* loaded from: classes.dex */
public final class GameWebViewActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f22288u;

    /* renamed from: G0 */
    private final void m26596G0() {
        Class<?> cls;
        findViewById(R.id.toolbar).setVisibility(8);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        this.f22288u = new AppWebFragment(extras.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL), extras.getBoolean("need_top_pad", true), extras.getBoolean("need_float_btn", true));
        AbstractC0568r mo3359i = mo3155c0().mo3359i();
        C7234l.m30616d(mo3359i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f22288u;
        C7234l.m30615c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f22288u;
        String str = null;
        if (appWebFragment2 != null && (cls = appWebFragment2.getClass()) != null) {
            str = cls.getSimpleName();
        }
        mo3359i.mo3470c(R.id.fl, appWebFragment, str);
        mo3359i.mo3233h();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f22288u;
        boolean z = false;
        if (appWebFragment != null && !appWebFragment.mo21393Q()) {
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
        C5062h.m22686q0(this).mo18453n(true).mo18431D(EnumC5054b.FLAG_HIDE_BAR).mo18439Q(true).mo18432E();
        m26596G0();
    }
}
