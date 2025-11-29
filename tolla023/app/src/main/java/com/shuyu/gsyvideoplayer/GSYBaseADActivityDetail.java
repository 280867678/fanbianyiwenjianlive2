package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* loaded from: classes.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* renamed from: w */
    protected OrientationUtils f25890w;

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: M */
    public void mo5124M(String str, Object... objArr) {
        super.mo5124M(str, objArr);
        if (m5176O0()) {
            m5174Q0();
        }
    }

    /* renamed from: M0 */
    public abstract R m5178M0();

    /* renamed from: N0 */
    protected boolean m5177N0() {
        return (m5178M0().getCurrentPlayer().getCurrentState() < 0 || m5178M0().getCurrentPlayer().getCurrentState() == 0 || m5178M0().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    /* renamed from: O0 */
    public abstract boolean m5176O0();

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: P */
    public void mo5123P(String str, Object... objArr) {
        super.mo5123P(str, objArr);
        ((GSYVideoPlayer) objArr[1]).getBackButton().setVisibility(8);
    }

    /* renamed from: P0 */
    public void m5175P0() {
        if (this.f25890w.getIsLand() != 1) {
            this.f25890w.resolveByClick();
        }
        m5178M0().startWindowFullscreen(this, m5171J0(), m5170K0());
    }

    /* renamed from: Q0 */
    public void m5174Q0() {
        m5178M0().setVisibility(0);
        m5178M0().startPlayLogic();
        if (m5172I0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
            m5175P0();
            m5178M0().m5013x680d6882(m5172I0().m5014x95e46b76());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: V */
    public void mo5120V(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f25890w;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6554a.m5168p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.f25891t;
        if (!this.f25892u && m5178M0().getVisibility() == 0 && m5177N0()) {
            this.f25891t = false;
            m5178M0().getCurrentPlayer().onConfigurationChanged(this, configuration, this.f25890w, m5171J0(), m5170K0());
        }
        super.onConfigurationChanged(configuration);
        this.f25891t = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6554a.m5164t();
        OrientationUtils orientationUtils = this.f25890w;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C6554a.m5166r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C6554a.m5165s();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: q */
    public void mo5107q(String str, Object... objArr) {
        super.mo5107q(str, objArr);
    }
}
