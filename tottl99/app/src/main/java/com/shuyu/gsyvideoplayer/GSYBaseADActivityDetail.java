package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* loaded from: classes.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* renamed from: w */
    protected OrientationUtils f22980w;

    /* renamed from: C0 */
    public abstract R mo22452C0();

    /* renamed from: D0 */
    protected boolean mo22453D0() {
        return (mo22452C0().getCurrentPlayer().getCurrentState() < 0 || mo22452C0().getCurrentPlayer().getCurrentState() == 0 || mo22452C0().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    /* renamed from: E0 */
    public abstract boolean mo22454E0();

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: F */
    public void mo19266F(String str, Object... objArr) {
        super.mo19266F(str, objArr);
        if (mo22454E0()) {
            mo22456G0();
        }
    }

    /* renamed from: F0 */
    public void mo22455F0() {
        if (this.f22980w.getIsLand() != 1) {
            this.f22980w.resolveByClick();
        }
        mo22452C0().startWindowFullscreen(this, mo22461z0(), mo22457A0());
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: G */
    public void mo19267G(String str, Object... objArr) {
        super.mo19267G(str, objArr);
        ((GSYVideoPlayer) objArr[1]).getBackButton().setVisibility(8);
    }

    /* renamed from: G0 */
    public void mo22456G0() {
        mo22452C0().setVisibility(0);
        mo22452C0().startPlayLogic();
        if (mo22460y0().getCurrentPlayer().isIfCurrentIsFullscreen()) {
            mo22455F0();
            mo22452C0().m32910x680d6882(mo22460y0().m32911x95e46b76());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: L */
    public void mo19364L(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: n */
    public void mo19371n(String str, Object... objArr) {
        super.mo19371n(str, objArr);
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f22980w;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6185a.m26973p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.f22981t;
        if (!this.f22982u && mo22452C0().getVisibility() == 0 && mo22453D0()) {
            this.f22981t = false;
            mo22452C0().getCurrentPlayer().onConfigurationChanged(this, configuration, this.f22980w, mo22461z0(), mo22457A0());
        }
        super.onConfigurationChanged(configuration);
        this.f22981t = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6185a.m26977t();
        OrientationUtils orientationUtils = this.f22980w;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C6185a.m26975r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C6185a.m26976s();
    }
}
