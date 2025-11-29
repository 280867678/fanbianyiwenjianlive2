package com.cxw.hv_dxj.p009ui;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.JZMediaExo;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_dxj.bean.VodEntity;
import com.cxw.hv_dxj.net.DxjViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o000O00;

/* renamed from: com.cxw.hv_dxj.ui.PlayVideoActivity */
/* loaded from: classes3.dex */
public final class PlayVideoActivity extends BaseActivity<DxjViewModel, BasePlayVideoLayoutBinding> {

    /* renamed from: com.cxw.hv_dxj.ui.PlayVideoActivity$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VodEntity>> {

        /* renamed from: com.cxw.hv_dxj.ui.PlayVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2807OooO00o extends AbstractC1943uw implements AbstractC2015wv<VodEntity, C2122zs> {
            public C2807OooO00o() {
                super(1);
            }

            public final void OooO0O0(VodEntity vodEntity) {
                C1907tw.OooO0o0(vodEntity, WebvttCueParser.TAG_VOICE);
                BasePlayVideoLayoutBinding OooOO0O = PlayVideoActivity.OooOO0O(PlayVideoActivity.this);
                PlayVideo playVideo = OooOO0O.OooO0O0;
                playVideo.setUp(vodEntity.getXl().getXl1() + vodEntity.getVideoinfo().getVurl(), vodEntity.getVideoinfo().getTitle(), 0, JZMediaExo.class);
                Glide.with((FragmentActivity) PlayVideoActivity.this).load(vodEntity.getVideoinfo().getCoverimg()).into(OooOO0O.OooO0O0.posterImageView);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VodEntity vodEntity) {
                OooO0O0(vodEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<VodEntity> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new C2807OooO00o(), null, null, 12, null);
        }
    }

    public static final /* synthetic */ BasePlayVideoLayoutBinding OooOO0O(PlayVideoActivity playVideoActivity) {
        return playVideoActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        DxjViewModel OooO0o0 = OooO0o0();
        Integer num = (Integer) C2048xr.OooO0O0(getIntent(), "VodId", null, 2, null);
        OooO0o0.OooO0o0(num != null ? num.intValue() : 0);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!o000O00.backPress()) {
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        o000O00.releaseAllVideos();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        o000O00.goOnPlayOnPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        o000O00.goOnPlayOnResume();
    }
}
