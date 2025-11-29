package com.limit.cache.base;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.shuyu.gsyvideoplayer.C6196c;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6218i;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.OrientationOption;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1441g;

/* loaded from: classes.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends RxAppCompatActivity implements AbstractC6218i {

    /* renamed from: u */
    protected boolean f20666u;

    /* renamed from: v */
    protected boolean f20667v;

    /* renamed from: w */
    protected OrientationUtils f20668w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.base.GSYBaseActivityDetail$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5324a implements View.OnClickListener {
        View$OnClickListenerC5324a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseActivityDetail.this.mo19386J0();
            GSYBaseActivityDetail.this.mo19372z0();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: A */
    public void mo19376A(String str, Object... objArr) {
    }

    /* renamed from: A0 */
    public abstract boolean mo19377A0();

    /* renamed from: B0 */
    public abstract void mo19378B0();

    /* renamed from: C0 */
    public abstract T mo19379C0();

    /* renamed from: D0 */
    public OrientationOption mo19362D0() {
        return null;
    }

    /* renamed from: E0 */
    public boolean mo19380E0() {
        return true;
    }

    /* renamed from: F */
    public void mo19266F(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f20668w;
        Objects.requireNonNull(orientationUtils, "initVideo() or initVideoBuilderMode() first");
        orientationUtils.setEnable(mo19377A0() && !mo19384I0());
        this.f20666u = true;
    }

    /* renamed from: F0 */
    public boolean mo19381F0() {
        return true;
    }

    /* renamed from: G */
    public void mo19267G(String str, Object... objArr) {
        this.f20668w.setEnable(true);
    }

    /* renamed from: G0 */
    public void mo19363G0() {
        OrientationUtils orientationUtils = new OrientationUtils(this, mo19379C0(), mo19362D0());
        this.f20668w = orientationUtils;
        orientationUtils.setEnable(false);
        if (mo19379C0().getFullscreenButton() != null) {
            mo19379C0().getCurrentPlayer().getFullscreenButton().setOnClickListener(new View$OnClickListenerC5324a());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: H */
    public void mo19382H(String str, Object... objArr) {
    }

    /* renamed from: H0 */
    public void mo19383H0() {
        mo19363G0();
        mo19378B0();
        mo19379C0().getCurrentPlayer().setVideoAllCallBack(this);
    }

    /* renamed from: I0 */
    public boolean mo19384I0() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: J */
    public void mo19385J(String str, Object... objArr) {
    }

    /* renamed from: J0 */
    public void mo19386J0() {
        if (this.f20668w.getIsLand() != 1) {
            this.f20668w.resolveByClick();
        }
        mo19379C0().startWindowFullscreen(this, mo19380E0(), mo19381F0());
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
        C1441g.m7355c("GSYBaseActivityDetail", "自动播放完成，地址：" + str);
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
        OrientationUtils orientationUtils = this.f20668w;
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
        if (!this.f20666u || this.f20667v) {
            return;
        }
        mo19379C0().onConfigurationChanged(this, configuration, this.f20668w, mo19380E0(), mo19381F0());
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
        if (this.f20666u) {
            mo19379C0().getCurrentPlayer().release();
        }
        GSYVideoType.disableMediaCodec();
        OrientationUtils orientationUtils = this.f20668w;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        mo19379C0().getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f20668w;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(true);
        }
        this.f20667v = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        mo19379C0().getCurrentPlayer().onVideoPause();
        OrientationUtils orientationUtils = this.f20668w;
        if (orientationUtils != null) {
            orientationUtils.setIsPause(false);
        }
        this.f20667v = false;
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: q */
    public void mo19398q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: r */
    public void mo19270r(String str, Object... objArr) {
        OrientationUtils orientationUtils = this.f20668w;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
            this.f20668w.setEnable(false);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
    /* renamed from: u */
    public void mo19399u(String str, Object... objArr) {
    }

    /* renamed from: z0 */
    public abstract void mo19372z0();
}
