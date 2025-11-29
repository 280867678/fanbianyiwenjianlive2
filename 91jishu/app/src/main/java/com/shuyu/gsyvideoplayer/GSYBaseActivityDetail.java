package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6245i;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends AppCompatActivity implements AbstractC6245i {

    /* renamed from: t */
    protected boolean f25133t;

    /* renamed from: u */
    protected boolean f25134u;

    /* renamed from: v */
    protected OrientationUtils f25135v;

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: A */
    public void mo4998A(String str, Object... objArr) {
    }

    /* renamed from: A0 */
    public boolean m5046A0() {
        return true;
    }

    /* renamed from: B0 */
    public boolean m5045B0() {
        return false;
    }

    /* renamed from: F */
    public void mo4997F(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f25135v;
        Objects.requireNonNull(orientationUtils, "initVideo() or initVideoBuilderMode() first");
        orientationUtils.setEnable(m5044x0() && !m5045B0());
        this.f25133t = true;
    }

    /* renamed from: G */
    public void mo4996G(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: H */
    public void mo4995H(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: J */
    public void mo4994J(String str, Object... objArr) {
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
        OrientationUtils orientationUtils = this.f25135v;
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
        if (!this.f25133t || this.f25134u) {
            return;
        }
        m5043y0().onConfigurationChanged(this, configuration, this.f25135v, m5042z0(), m5046A0());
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
        if (this.f25133t) {
            m5043y0().getCurrentPlayer().release();
        }
        OrientationUtils orientationUtils = this.f25135v;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m5043y0().getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f25135v;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(true);
        }
        this.f25134u = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m5043y0().getCurrentPlayer().onVideoResume();
        OrientationUtils orientationUtils = this.f25135v;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(false);
        }
        this.f25134u = false;
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: q */
    public void mo4978q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: r */
    public void mo4977r(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f25135v;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
    /* renamed from: u */
    public void mo4976u(String str, Object... objArr) {
    }

    /* renamed from: x0 */
    public abstract boolean m5044x0();

    /* renamed from: y0 */
    public abstract T m5043y0();

    /* renamed from: z0 */
    public boolean m5042z0() {
        return true;
    }
}
