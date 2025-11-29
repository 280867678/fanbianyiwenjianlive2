package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import e.s.a.c;
import e.s.a.f.h;

/* loaded from: classes.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends AppCompatActivity implements h {

    /* renamed from: b  reason: collision with root package name */
    public boolean f3036b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3037c;

    /* renamed from: d  reason: collision with root package name */
    public OrientationUtils f3038d;

    public abstract T B();

    public boolean C() {
        return true;
    }

    public boolean G() {
        return true;
    }

    public boolean N() {
        return false;
    }

    @Override // e.s.a.f.h
    public void a(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void b(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void c(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void d(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void e(String str, Object... objArr) {
    }

    public void f(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void g(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void h(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void i(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f3038d;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
    }

    @Override // e.s.a.f.h
    public void j(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void k(String str, Object... objArr) {
    }

    public void l(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f3038d;
        if (orientationUtils != null) {
            orientationUtils.setEnable(z() && !N());
            this.f3036b = true;
            return;
        }
        throw new NullPointerException("initVideo() or initVideoBuilderMode() first");
    }

    public void m(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void n(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void o(String str, Object... objArr) {
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f3038d;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (!c.b(this)) {
            super.onBackPressed();
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f3036b && !this.f3037c) {
            B().onConfigurationChanged(this, configuration, this.f3038d, C(), G());
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f3036b) {
            B().getCurrentPlayer().release();
        }
        OrientationUtils orientationUtils = this.f3038d;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        B().getCurrentPlayer().onVideoPause();
        this.f3037c = true;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        B().getCurrentPlayer().onVideoResume();
        this.f3037c = false;
    }

    @Override // e.s.a.f.h
    public void p(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void q(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void r(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void s(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void t(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void u(String str, Object... objArr) {
    }

    @Override // e.s.a.f.h
    public void v(String str, Object... objArr) {
    }

    public abstract boolean z();
}
