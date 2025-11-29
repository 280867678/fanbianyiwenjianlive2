package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import android.view.View;
import com.shuyu.gsyvideoplayer.p322a.C11633a;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11651h;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* loaded from: classes4.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends AppCompatActivity implements AbstractC11651h {

    /* renamed from: b */
    protected boolean f39722b;

    /* renamed from: c */
    protected boolean f39723c;

    /* renamed from: d */
    protected OrientationUtils f39724d;

    /* renamed from: c */
    public void mo33102c(String str, Object... objArr) {
    }

    /* renamed from: d */
    public abstract void mo33150d();

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: e */
    public void mo33100e(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: f */
    public void mo33099f(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: g */
    public void mo33098g(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: h */
    public void mo33097h(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: i */
    public void mo33096i(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: j */
    public void mo33095j(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: k */
    public void mo33094k(String str, Object... objArr) {
    }

    /* renamed from: k */
    public boolean m33149k() {
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: l */
    public void mo33093l(String str, Object... objArr) {
    }

    /* renamed from: l */
    public boolean m33148l() {
        return true;
    }

    /* renamed from: m */
    public abstract T m33147m();

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: m */
    public void mo33092m(String str, Object... objArr) {
    }

    /* renamed from: n */
    public abstract C11633a m33146n();

    /* renamed from: n */
    public void mo33091n(String str, Object... objArr) {
    }

    /* renamed from: o */
    public abstract boolean m33145o();

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: p */
    public void mo33089p(String str, Object... objArr) {
    }

    /* renamed from: p */
    public boolean m33144p() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: q */
    public void mo33088q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: r */
    public void mo33087r(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: s */
    public void mo33086s(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: t */
    public void mo33085t(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: u */
    public void mo33084u(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: v */
    public void mo33083v(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: w */
    public void mo33082w(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: x */
    public void mo33081x(String str, Object... objArr) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* renamed from: a */
    public void mo33153a() {
        this.f39724d = new OrientationUtils(this, m33147m());
        this.f39724d.setEnable(false);
        if (m33147m().getFullscreenButton() != null) {
            m33147m().getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.GSYBaseActivityDetail.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GSYBaseActivityDetail.this.mo33151c();
                    GSYBaseActivityDetail.this.mo33150d();
                }
            });
        }
    }

    /* renamed from: b */
    public void mo33152b() {
        mo33153a();
        m33146n().setVideoAllCallBack(this).build(m33147m());
    }

    /* renamed from: c */
    public void mo33151c() {
        if (this.f39724d.getIsLand() != 1) {
            this.f39724d.resolveByClick();
        }
        m33147m().startWindowFullscreen(this, m33149k(), m33148l());
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f39724d;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (!C11665e.m33029a((Context) this)) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m33147m().getCurrentPlayer().onVideoPause();
        this.f39723c = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m33147m().getCurrentPlayer().onVideoResume();
        this.f39723c = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f39722b) {
            m33147m().getCurrentPlayer().release();
        }
        OrientationUtils orientationUtils = this.f39724d;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f39722b && !this.f39723c) {
            m33147m().onConfigurationChanged(this, configuration, this.f39724d, m33149k(), m33148l());
        }
    }

    /* renamed from: d */
    public void mo33101d(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f39724d;
        if (orientationUtils != null) {
            orientationUtils.setEnable(m33145o() && !m33144p());
            this.f39722b = true;
            return;
        }
        throw new NullPointerException("initVideo() or initVideoBuilderMode() first");
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: o */
    public void mo33090o(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f39724d;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
    }
}
