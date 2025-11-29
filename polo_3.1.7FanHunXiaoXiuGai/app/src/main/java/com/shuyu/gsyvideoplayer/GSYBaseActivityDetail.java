package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.p004v7.app.AppCompatActivity;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import p067e.p291s.p292a.GSYVideoManager;
import p067e.p291s.p292a.p295f.VideoAllCallBack;

/* loaded from: classes.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends AppCompatActivity implements VideoAllCallBack {

    /* renamed from: b */
    public boolean f4510b;

    /* renamed from: c */
    public boolean f4511c;

    /* renamed from: d */
    public OrientationUtils f4512d;

    /* renamed from: B */
    public abstract T m18486B();

    /* renamed from: C */
    public boolean m18485C() {
        return true;
    }

    /* renamed from: G */
    public boolean m18484G() {
        return true;
    }

    /* renamed from: N */
    public boolean m18483N() {
        return false;
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: a */
    public void mo4670a(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: b */
    public void mo4669b(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: c */
    public void mo4668c(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: d */
    public void mo4667d(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: e */
    public void mo4666e(String str, Object... objArr) {
    }

    /* renamed from: f */
    public void mo4665f(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: g */
    public void mo4664g(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: h */
    public void mo4663h(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: i */
    public void mo4662i(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f4512d;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: j */
    public void mo4661j(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: k */
    public void mo4660k(String str, Object... objArr) {
    }

    /* renamed from: l */
    public void mo4659l(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f4512d;
        if (orientationUtils != null) {
            orientationUtils.setEnable(m18482z() && !m18483N());
            this.f4510b = true;
            return;
        }
        throw new NullPointerException("initVideo() or initVideoBuilderMode() first");
    }

    /* renamed from: m */
    public void mo4658m(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: n */
    public void mo4657n(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: o */
    public void mo4656o(String str, Object... objArr) {
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f4512d;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (!GSYVideoManager.m4687b(this)) {
            super.onBackPressed();
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f4510b && !this.f4511c) {
            m18486B().onConfigurationChanged(this, configuration, this.f4512d, m18485C(), m18484G());
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f4510b) {
            m18486B().getCurrentPlayer().release();
        }
        OrientationUtils orientationUtils = this.f4512d;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m18486B().getCurrentPlayer().onVideoPause();
        this.f4511c = true;
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m18486B().getCurrentPlayer().onVideoResume();
        this.f4511c = false;
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: p */
    public void mo4655p(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: q */
    public void mo4654q(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: r */
    public void mo4653r(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: s */
    public void mo4652s(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: t */
    public void mo4651t(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: u */
    public void mo4650u(String str, Object... objArr) {
    }

    @Override // p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: v */
    public void mo4649v(String str, Object... objArr) {
    }

    /* renamed from: z */
    public abstract boolean m18482z();
}
