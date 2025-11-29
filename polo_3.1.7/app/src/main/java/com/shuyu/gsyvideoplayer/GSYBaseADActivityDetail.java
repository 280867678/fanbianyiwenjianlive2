package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import e.s.a.a;

/* loaded from: classes.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* renamed from: e  reason: collision with root package name */
    public OrientationUtils f3035e;

    public abstract R Q();

    public boolean R() {
        return (Q().getCurrentPlayer().getCurrentState() < 0 || Q().getCurrentPlayer().getCurrentState() == 0 || Q().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    public abstract boolean U();

    public void V() {
        if (this.f3035e.getIsLand() != 1) {
            this.f3035e.resolveByClick();
        }
        Q().startWindowFullscreen(this, C(), G());
    }

    public void a0() {
        Q().setVisibility(0);
        Q().startPlayLogic();
        if (B().getCurrentPlayer().isIfCurrentIsFullscreen()) {
            V();
            Q().setSaveBeforeFullSystemUiVisibility(B().getSaveBeforeFullSystemUiVisibility());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, e.s.a.f.h
    public void f(String str, Object... objArr) {
        super.f(str, objArr);
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, e.s.a.f.h
    public void l(String str, Object... objArr) {
        super.l(str, objArr);
        if (U()) {
            a0();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, e.s.a.f.h
    public void m(String str, Object... objArr) {
        super.m(str, objArr);
        ((GSYVideoPlayer) objArr[1]).getBackButton().setVisibility(8);
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f3035e;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (!a.b(this)) {
            super.onBackPressed();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.f3036b;
        if (!this.f3037c && Q().getVisibility() == 0 && R()) {
            this.f3036b = false;
            Q().getCurrentPlayer().onConfigurationChanged(this, configuration, this.f3035e, C(), G());
        }
        super.onConfigurationChanged(configuration);
        this.f3036b = z;
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        a.i();
        OrientationUtils orientationUtils = this.f3035e;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        a.g();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        a.h();
    }
}
