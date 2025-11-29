package com.limit.cache.base;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.shuyu.gsyvideoplayer.C6223c;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6245i;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.OrientationOption;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1459g;

/* loaded from: classes.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends RxAppCompatActivity implements AbstractC6245i {

    /* renamed from: u */
    protected boolean f22819u;

    /* renamed from: v */
    protected boolean f22820v;

    /* renamed from: w */
    protected OrientationUtils f22821w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.base.GSYBaseActivityDetail$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5349a implements View.OnClickListener {
        View$OnClickListenerC5349a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseActivityDetail.this.m7653J0();
            GSYBaseActivityDetail.this.mo6186z0();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: A */
    public void mo4998A(String str, Object... objArr) {
    }

    /* renamed from: A0 */
    public abstract boolean mo6239A0();

    /* renamed from: B0 */
    public abstract void mo6237B0();

    /* renamed from: C0 */
    public abstract T mo6235C0();

    /* renamed from: D0 */
    public OrientationOption mo7659D0() {
        return null;
    }

    /* renamed from: E0 */
    public boolean m7658E0() {
        return true;
    }

    /* renamed from: F */
    public void mo4997F(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f22821w;
        Objects.requireNonNull(orientationUtils, "initVideo() or initVideoBuilderMode() first");
        orientationUtils.setEnable(mo6239A0() && !m7654I0());
        this.f22819u = true;
    }

    /* renamed from: F0 */
    public boolean m7657F0() {
        return true;
    }

    /* renamed from: G */
    public void mo4996G(String str, Object... objArr) {
        this.f22821w.setEnable(true);
    }

    /* renamed from: G0 */
    public void mo7656G0() {
        OrientationUtils orientationUtils = new OrientationUtils(this, mo6235C0(), mo7659D0());
        this.f22821w = orientationUtils;
        orientationUtils.setEnable(false);
        if (mo6235C0().getFullscreenButton() != null) {
            mo6235C0().getCurrentPlayer().getFullscreenButton().setOnClickListener(new View$OnClickListenerC5349a());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: H */
    public void mo4995H(String str, Object... objArr) {
    }

    /* renamed from: H0 */
    public void m7655H0() {
        mo7656G0();
        mo6237B0();
        mo6235C0().getCurrentPlayer().setVideoAllCallBack(this);
    }

    /* renamed from: I0 */
    public boolean m7654I0() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: J */
    public void mo4994J(String str, Object... objArr) {
    }

    /* renamed from: J0 */
    public void m7653J0() {
        if (this.f22821w.getIsLand() != 1) {
            this.f22821w.resolveByClick();
        }
        mo6235C0().startWindowFullscreen(this, m7658E0(), m7657F0());
    }

    /* renamed from: L */
    public void mo4993L(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: M */
    public void mo4992M(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: O */
    public void mo4991O(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: P */
    public void mo4990P(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: S */
    public void mo4989S(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: T */
    public void mo4988T(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: U */
    public void mo4987U(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: V */
    public void mo4986V(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: e */
    public void mo4985e(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: f */
    public void mo4984f(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: g */
    public void mo4983g(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: k */
    public void mo4982k(String str, Object... objArr) {
        C1459g.m20685c("GSYBaseActivityDetail", "自动播放完成，地址：" + str);
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: l */
    public void mo4981l(String str, Object... objArr) {
    }

    /* renamed from: n */
    public void mo4980n(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: o */
    public void mo4979o(String str, Object... objArr) {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f22821w;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6223c.m5022p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!this.f22819u || this.f22820v) {
            return;
        }
        mo6235C0().onConfigurationChanged(this, configuration, this.f22821w, m7658E0(), m7657F0());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        GSYVideoType.enableMediaCodec();
        GSYVideoType.setShowType(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f22819u) {
            mo6235C0().getCurrentPlayer().release();
        }
        GSYVideoType.disableMediaCodec();
        OrientationUtils orientationUtils = this.f22821w;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        mo6235C0().getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f22821w;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(true);
        }
        this.f22820v = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        mo6235C0().getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f22821w;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(false);
        }
        this.f22820v = false;
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: q */
    public void mo4978q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: r */
    public void mo4977r(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f22821w;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
            this.f22821w.setEnable(false);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: u */
    public void mo4976u(String str, Object... objArr) {
    }

    /* renamed from: z0 */
    public abstract void mo6186z0();
}
