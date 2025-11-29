package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6587i;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends AppCompatActivity implements AbstractC6587i {

    /* renamed from: t */
    protected boolean f25891t;

    /* renamed from: u */
    protected boolean f25892u;

    /* renamed from: v */
    protected OrientationUtils f25893v;

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: H */
    public void mo5125H(String str, Object... objArr) {
    }

    /* renamed from: H0 */
    public abstract boolean m5173H0();

    /* renamed from: I0 */
    public abstract T m5172I0();

    /* renamed from: J0 */
    public boolean m5171J0() {
        return true;
    }

    /* renamed from: K0 */
    public boolean m5170K0() {
        return true;
    }

    /* renamed from: L0 */
    public boolean m5169L0() {
        return false;
    }

    /* renamed from: M */
    public void mo5124M(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f25893v;
        Objects.requireNonNull(orientationUtils, "initVideo() or initVideoBuilderMode() first");
        orientationUtils.setEnable(m5173H0() && !m5169L0());
        this.f25891t = true;
    }

    /* renamed from: P */
    public void mo5123P(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: Q */
    public void mo5122Q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: T */
    public void mo5121T(String str, Object... objArr) {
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
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: m */
    public void mo5108m(String str, Object... objArr) {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f25893v;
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
        if (!this.f25891t || this.f25892u) {
            return;
        }
        m5172I0().onConfigurationChanged(this, configuration, this.f25893v, m5171J0(), m5170K0());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f25891t) {
            m5172I0().getCurrentPlayer().release();
        }
        OrientationUtils orientationUtils = this.f25893v;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m5172I0().getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f25893v;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(true);
        }
        this.f25892u = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m5172I0().getCurrentPlayer().onVideoResume();
        OrientationUtils orientationUtils = this.f25893v;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(false);
        }
        this.f25892u = false;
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
        OrientationUtils orientationUtils = this.f25893v;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
    /* renamed from: y */
    public void mo5103y(String str, Object... objArr) {
    }
}
