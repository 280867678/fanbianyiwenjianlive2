package com.limit.cache.base;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.shuyu.gsyvideoplayer.C6565c;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6587i;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.OrientationOption;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1474g;

/* loaded from: classes.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends RxAppCompatActivity implements AbstractC6587i {

    /* renamed from: u */
    protected boolean f23069u;

    /* renamed from: v */
    protected boolean f23070v;

    /* renamed from: w */
    protected OrientationUtils f23071w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.base.GSYBaseActivityDetail$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5442a implements View.OnClickListener {
        View$OnClickListenerC5442a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseActivityDetail.this.m8471T0();
            GSYBaseActivityDetail.this.mo6537J0();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: H */
    public void mo5125H(String str, Object... objArr) {
    }

    /* renamed from: J0 */
    public abstract void mo6537J0();

    /* renamed from: K0 */
    public abstract boolean mo6535K0();

    /* renamed from: L0 */
    public abstract void mo6533L0();

    /* renamed from: M */
    public void mo5124M(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f23071w;
        Objects.requireNonNull(orientationUtils, "initVideo() or initVideoBuilderMode() first");
        orientationUtils.setEnable(mo6535K0() && !m8472S0());
        this.f23069u = true;
    }

    /* renamed from: M0 */
    public abstract T mo6531M0();

    /* renamed from: N0 */
    public OrientationOption mo8477N0() {
        return null;
    }

    /* renamed from: O0 */
    public boolean m8476O0() {
        return true;
    }

    /* renamed from: P */
    public void mo5123P(String str, Object... objArr) {
        this.f23071w.setEnable(true);
    }

    /* renamed from: P0 */
    public boolean m8475P0() {
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: Q */
    public void mo5122Q(String str, Object... objArr) {
    }

    /* renamed from: Q0 */
    public void mo8474Q0() {
        OrientationUtils orientationUtils = new OrientationUtils(this, mo6531M0(), mo8477N0());
        this.f23071w = orientationUtils;
        orientationUtils.setEnable(false);
        if (mo6531M0().getFullscreenButton() != null) {
            mo6531M0().getCurrentPlayer().getFullscreenButton().setOnClickListener(new View$OnClickListenerC5442a());
        }
    }

    /* renamed from: R0 */
    public void m8473R0() {
        mo8474Q0();
        mo6533L0();
        mo6531M0().getCurrentPlayer().setVideoAllCallBack(this);
    }

    /* renamed from: S0 */
    public boolean m8472S0() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: T */
    public void mo5121T(String str, Object... objArr) {
    }

    /* renamed from: T0 */
    public void m8471T0() {
        if (this.f23071w.getIsLand() != 1) {
            this.f23071w.resolveByClick();
        }
        mo6531M0().startWindowFullscreen(this, m8476O0(), m8475P0());
    }

    /* renamed from: V */
    public void mo5120V(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: W */
    public void mo5119W(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: Y */
    public void mo5118Y(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: Z */
    public void mo5117Z(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: c0 */
    public void mo5116c0(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: d0 */
    public void mo5115d0(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: e */
    public void mo5114e(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: e0 */
    public void mo5113e0(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: f */
    public void mo5112f(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: f0 */
    public void mo5111f0(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: h */
    public void mo5110h(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: l */
    public void mo5109l(String str, Object... objArr) {
        C1474g.m21706c("GSYBaseActivityDetail", "自动播放完成，地址：" + str);
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: m */
    public void mo5108m(String str, Object... objArr) {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f23071w;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6565c.m5149p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!this.f23069u || this.f23070v) {
            return;
        }
        mo6531M0().onConfigurationChanged(this, configuration, this.f23071w, m8476O0(), m8475P0());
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
        if (this.f23069u) {
            mo6531M0().getCurrentPlayer().release();
        }
        GSYVideoType.disableMediaCodec();
        OrientationUtils orientationUtils = this.f23071w;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        mo6531M0().getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f23071w;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(true);
        }
        this.f23070v = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        mo6531M0().getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f23071w;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(false);
        }
        this.f23070v = false;
    }

    /* renamed from: q */
    public void mo5107q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: r */
    public void mo5106r(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: u */
    public void mo5105u(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: v */
    public void mo5104v(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f23071w;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
            this.f23071w.setEnable(false);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: y */
    public void mo5103y(String str, Object... objArr) {
    }
}
