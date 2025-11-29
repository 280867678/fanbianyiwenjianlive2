package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6218i;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends AppCompatActivity implements AbstractC6218i {

    /* renamed from: t */
    protected boolean f22981t;

    /* renamed from: u */
    protected boolean f22982u;

    /* renamed from: v */
    protected OrientationUtils f22983v;

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: A */
    public void mo19376A(String str, Object... objArr) {
    }

    /* renamed from: A0 */
    public boolean mo22457A0() {
        return true;
    }

    /* renamed from: B0 */
    public boolean mo22458B0() {
        return false;
    }

    /* renamed from: F */
    public void mo19266F(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f22983v;
        Objects.requireNonNull(orientationUtils, "initVideo() or initVideoBuilderMode() first");
        orientationUtils.setEnable(mo22459x0() && !mo22458B0());
        this.f22981t = true;
    }

    /* renamed from: G */
    public void mo19267G(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: H */
    public void mo19382H(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: J */
    public void mo19385J(String str, Object... objArr) {
    }

    /* renamed from: L */
    public void mo19364L(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: M */
    public void mo19387M(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: O */
    public void mo19388O(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: P */
    public void mo19389P(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: S */
    public void mo19390S(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: T */
    public void mo19391T(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: U */
    public void mo19392U(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: V */
    public void mo19393V(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: e */
    public void mo19394e(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: f */
    public void mo19395f(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: g */
    public void mo19396g(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: k */
    public void mo19268k(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: l */
    public void mo19397l(String str, Object... objArr) {
    }

    /* renamed from: n */
    public void mo19371n(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: o */
    public void mo19269o(String str, Object... objArr) {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.f22983v;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (C6196c.m26993p(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!this.f22981t || this.f22982u) {
            return;
        }
        mo22460y0().onConfigurationChanged(this, configuration, this.f22983v, mo22461z0(), mo22457A0());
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
        if (this.f22981t) {
            mo22460y0().getCurrentPlayer().release();
        }
        OrientationUtils orientationUtils = this.f22983v;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        mo22460y0().getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f22983v;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(true);
        }
        this.f22982u = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        mo22460y0().getCurrentPlayer().onVideoResume();
        OrientationUtils orientationUtils = this.f22983v;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(false);
        }
        this.f22982u = false;
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: q */
    public void mo19398q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: r */
    public void mo19270r(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f22983v;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: u */
    public void mo19399u(String str, Object... objArr) {
    }

    /* renamed from: x0 */
    public abstract boolean mo22459x0();

    /* renamed from: y0 */
    public abstract T mo22460y0();

    /* renamed from: z0 */
    public boolean mo22461z0() {
        return true;
    }
}
