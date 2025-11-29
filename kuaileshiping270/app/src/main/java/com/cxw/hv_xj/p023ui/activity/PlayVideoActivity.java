package com.cxw.hv_xj.p023ui.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.JZMediaAly;
import com.cxw.hv_xj.bean.VodInfoEntity;
import com.cxw.hv_xj.net.XjViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o000O00;

/* renamed from: com.cxw.hv_xj.ui.activity.PlayVideoActivity */
/* loaded from: classes5.dex */
public final class PlayVideoActivity extends BaseActivity<XjViewModel, BasePlayVideoLayoutBinding> {

    /* renamed from: com.cxw.hv_xj.ui.activity.PlayVideoActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VodInfoEntity>> {

        /* renamed from: com.cxw.hv_xj.ui.activity.PlayVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2960OooO00o extends AbstractC1943uw implements AbstractC2015wv<VodInfoEntity, C2122zs> {
            public C2960OooO00o() {
                super(1);
            }

            public final void OooO0O0(VodInfoEntity vodInfoEntity) {
                C1907tw.OooO0o0(vodInfoEntity, WebvttCueParser.TAG_VOICE);
                BasePlayVideoLayoutBinding OooOO0O = PlayVideoActivity.OooOO0O(PlayVideoActivity.this);
                String str = "";
                OooOO0O.OooO0O0.setUp(vodInfoEntity.getHttpurl(), str, 0, JZMediaAly.class);
                RequestManager with = Glide.with((FragmentActivity) PlayVideoActivity.this);
                String str2 = (String) C2048xr.OooO0O0(PlayVideoActivity.this.getIntent(), "Pic", null, 2, null);
                if (str2 != null) {
                    str = str2;
                }
                with.load(str).into(OooOO0O.OooO0O0.posterImageView);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VodInfoEntity vodInfoEntity) {
                OooO0O0(vodInfoEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_xj.ui.activity.PlayVideoActivity$OooO00o$OooO0O0 */
        /* loaded from: classes5.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final OooO0O0 OooO0Oo = new OooO0O0();

            public OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                C1387f8.OooO0o(yVar.OooO00o(), new Object[0]);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C2057y yVar) {
                OooO0O0(yVar);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<VodInfoEntity> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new C2960OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    public static final /* synthetic */ BasePlayVideoLayoutBinding OooOO0O(PlayVideoActivity playVideoActivity) {
        return playVideoActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0oO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        XjViewModel OooO0o0 = OooO0o0();
        String str = (String) C2048xr.OooO0O0(getIntent(), "Path", null, 2, null);
        if (str == null) {
            str = "vod";
        }
        String str2 = (String) C2048xr.OooO0O0(getIntent(), "VodId", null, 2, null);
        if (str2 == null) {
            str2 = "";
        }
        OooO0o0.OooOOOO(str, str2);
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
