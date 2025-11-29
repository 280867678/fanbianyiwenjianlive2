package com.cxw.hv_zlt.p027ui.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.JZMediaSecretIjk;
import com.cxw.hv_zlt.bean.UserEntity;
import com.cxw.hv_zlt.bean.VideoInfoEntity;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.O0O0;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.gms.ads.AdError;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.activity.PlayVideoActivity */
/* loaded from: classes6.dex */
public final class PlayVideoActivity extends BaseActivity<ZltViewModel, BasePlayVideoLayoutBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayVideoActivity$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<C2122zs> {
        public OooO() {
            super(0);
        }

        public final void OooO0O0() {
            PlayVideoActivity.this.OooO0OO();
            PlayVideoActivity.this.OooO0o0().OooOOOo();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ C2122zs invoke() {
            OooO0O0();
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayVideoActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends UserEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.activity.PlayVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2987OooO00o extends AbstractC1943uw implements AbstractC2015wv<UserEntity, C2122zs> {
            public C2987OooO00o() {
                super(1);
            }

            public final void OooO0O0(UserEntity userEntity) {
                C1907tw.OooO0o0(userEntity, WebvttCueParser.TAG_UNDERLINE);
                userEntity.getUserToken();
                C1450h1.OooO0O0.OooO0o0("ZltToken", userEntity.getUserToken());
                PlayVideoActivity.this.OooOOO0();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(UserEntity userEntity) {
                OooO0O0(userEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.activity.PlayVideoActivity$OooO00o$OooO0O0 */
        /* loaded from: classes6.dex */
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
        public final void onChanged(AbstractC1948v0<UserEntity> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new C2987OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayVideoActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends VideoInfoEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.activity.PlayVideoActivity$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideoInfoEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideoInfoEntity videoInfoEntity) {
                C1907tw.OooO0o0(videoInfoEntity, WebvttCueParser.TAG_VOICE);
                BasePlayVideoLayoutBinding OooOO0O = PlayVideoActivity.OooOO0O(PlayVideoActivity.this);
                OooOO0O.OooO0O0.setUp(videoInfoEntity.getVideo().getEncryption_video_url(), "", 0, JZMediaSecretIjk.class);
                RequestManager with = Glide.with((FragmentActivity) PlayVideoActivity.this);
                with.load("Zlt" + videoInfoEntity.getVideo().getImg().get(0).getImg()).into(OooOO0O.OooO0O0.posterImageView);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideoInfoEntity videoInfoEntity) {
                OooO0O0(videoInfoEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.activity.PlayVideoActivity$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2988OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2988OooO0O0 OooO0Oo = new C2988OooO0O0();

            public C2988OooO0O0() {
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

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<VideoInfoEntity> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new OooO00o(), C2988OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayVideoActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<C2122zs> {
        public OooO0OO() {
            super(0);
        }

        public final void OooO0O0() {
            PlayVideoActivity.this.OooO0OO();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ C2122zs invoke() {
            OooO0O0();
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayVideoActivity$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<AdError, C2122zs> {
        public OooO0o() {
            super(1);
        }

        public final void OooO0O0(AdError adError) {
            C1907tw.OooO0o0(adError, "it");
            PlayVideoActivity.this.OooO0OO();
            PlayVideoActivity.this.OooO0o0().OooOOOo();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(AdError adError) {
            OooO0O0(adError);
            return C2122zs.OooO00o;
        }
    }

    public static final /* synthetic */ BasePlayVideoLayoutBinding OooOO0O(PlayVideoActivity playVideoActivity) {
        return playVideoActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOOO0().observe(this, new OooO00o());
        OooO0o0().OooOOO().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooOO0("需要看广告强制");
        O0O0.OooO00o.OooO00o(this, new OooO0OO(), new OooO(), new OooO0o());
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

    public final void OooOOO0() {
        this.OooO0oO.clear();
        Map<String, Object> map = this.OooO0oO;
        Object OooO0O02 = C2048xr.OooO0O0(getIntent(), "VodId", null, 2, null);
        if (OooO0O02 == null) {
            OooO0O02 = "";
        }
        map.put("video_uuid", OooO0O02);
        OooO0o0().OooOooO(this.OooO0oO);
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
