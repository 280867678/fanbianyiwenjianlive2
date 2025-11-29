package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* loaded from: classes.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* renamed from: w */
    protected OrientationUtils f25132w;

    /* renamed from: C0 */
    public abstract R m5051C0();

    /* renamed from: D0 */
    protected boolean m5050D0() {
        return (m5051C0().getCurrentPlayer().getCurrentState() < 0 || m5051C0().getCurrentPlayer().getCurrentState() == 0 || m5051C0().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    /* renamed from: E0 */
    public abstract boolean m5049E0();

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: F */
    public void mo4997F(String str, Object... objArr) {
        super.mo4997F(str, objArr);
        if (m5049E0()) {
            m5047G0();
        }
    }

    /* renamed from: F0 */
    public void m5048F0() {
        if (this.f25132w.getIsLand() != 1) {
            this.f25132w.resolveByClick();
        }
        m5051C0().startWindowFullscreen(this, m5042z0(), m5046A0());
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: G */
    public void mo4996G(String str, Object... objArr) {
        super.mo4996G(str, objArr);
        ((GSYVideoPlayer) objArr[1]).getBackButton().setVisibility(8);
    }

    /* renamed from: G0 */
    public void m5047G0() {
        m5051C0().setVisibility(0);
        m5051C0().startPlayLogic();
        if (m5043y0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
            m5048F0();
            m5051C0().m4886x680d6882(m5043y0().m4887x95e46b76());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: L */
    public void mo4993L(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: n */
    public void mo4980n(String str, Object... objArr) {
        super.mo4980n(str, objArr);
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f25132w;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6212a.m5041p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.f25133t;
        if (!this.f25134u && m5051C0().getVisibility() == 0 && m5050D0()) {
            this.f25133t = false;
            m5051C0().getCurrentPlayer().onConfigurationChanged(this, configuration, this.f25132w, m5042z0(), m5046A0());
        }
        super.onConfigurationChanged(configuration);
        this.f25133t = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6212a.m5037t();
        OrientationUtils orientationUtils = this.f25132w;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C6212a.m5039r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C6212a.m5038s();
    }
}
