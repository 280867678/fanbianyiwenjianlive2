package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import p067e.p291s.p292a.GSYVideoADManager;

/* loaded from: classes.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* renamed from: e */
    public OrientationUtils f4509e;

    /* renamed from: Q */
    public abstract R m18491Q();

    /* renamed from: R */
    public boolean m18490R() {
        return (m18491Q().getCurrentPlayer().getCurrentState() < 0 || m18491Q().getCurrentPlayer().getCurrentState() == 0 || m18491Q().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    /* renamed from: U */
    public abstract boolean m18489U();

    /* renamed from: V */
    public void m18488V() {
        if (this.f4509e.getIsLand() != 1) {
            this.f4509e.resolveByClick();
        }
        m18491Q().startWindowFullscreen(this, m18485C(), m18484G());
    }

    /* renamed from: a0 */
    public void m18487a0() {
        m18491Q().setVisibility(0);
        m18491Q().startPlayLogic();
        if (m18486B().getCurrentPlayer().isIfCurrentIsFullscreen()) {
            m18488V();
            m18491Q().setSaveBeforeFullSystemUiVisibility(m18486B().getSaveBeforeFullSystemUiVisibility());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: f */
    public void mo4665f(String str, Object... objArr) {
        super.mo4665f(str, objArr);
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: l */
    public void mo4659l(String str, Object... objArr) {
        super.mo4659l(str, objArr);
        if (m18489U()) {
            m18487a0();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, p067e.p291s.p292a.p295f.VideoAllCallBack
    /* renamed from: m */
    public void mo4658m(String str, Object... objArr) {
        super.mo4658m(str, objArr);
        ((GSYVideoPlayer) objArr[1]).getBackButton().setVisibility(8);
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f4509e;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (!GSYVideoADManager.m4706b(this)) {
            super.onBackPressed();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.f4510b;
        if (!this.f4511c && m18491Q().getVisibility() == 0 && m18490R()) {
            this.f4510b = false;
            m18491Q().getCurrentPlayer().onConfigurationChanged(this, configuration, this.f4509e, m18485C(), m18484G());
        }
        super.onConfigurationChanged(configuration);
        this.f4510b = z;
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        GSYVideoADManager.m4702i();
        OrientationUtils orientationUtils = this.f4509e;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        GSYVideoADManager.m4704g();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        GSYVideoADManager.m4703h();
    }
}
