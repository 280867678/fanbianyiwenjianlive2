package com.cxw.hv_khsp.p012ui.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.JZMediaHlsExo;
import com.cxw.hv_khsp.bean.VideoEntity;
import com.cxw.hv_khsp.net.KhSpViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1519j1;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o000O00;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_khsp.ui.activity.PlayVideoActivity */
/* loaded from: classes4.dex */
public final class PlayVideoActivity extends BaseActivity<KhSpViewModel, BasePlayVideoLayoutBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();

    /* renamed from: com.cxw.hv_khsp.ui.activity.PlayVideoActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideoEntity>> {

        /* renamed from: com.cxw.hv_khsp.ui.activity.PlayVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2835OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideoEntity, C2122zs> {
            public C2835OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideoEntity videoEntity) {
                C1907tw.OooO0o0(videoEntity, WebvttCueParser.TAG_VOICE);
                BasePlayVideoLayoutBinding OooOO0O = PlayVideoActivity.OooOO0O(PlayVideoActivity.this);
                OooOO0O.OooO0O0.setUp(C1766py.OooOOOO(videoEntity.getUrl(), C1519j1.OooO00o.OooO00o(videoEntity.getUrl()), C1450h1.OooO0Oo(C1450h1.OooO0O0, "KhSpM3u8Url", null, 2, null), false, 4, null), videoEntity.getTitle(), 0, JZMediaHlsExo.class);
                Glide.with((FragmentActivity) PlayVideoActivity.this).load(videoEntity.getCover()).into(OooOO0O.OooO0O0.posterImageView);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideoEntity videoEntity) {
                OooO0O0(videoEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_khsp.ui.activity.PlayVideoActivity$OooO00o$OooO0O0 */
        /* loaded from: classes4.dex */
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
        public final void onChanged(AbstractC1948v0<VideoEntity> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new C2835OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    public static final /* synthetic */ BasePlayVideoLayoutBinding OooOO0O(PlayVideoActivity playVideoActivity) {
        return playVideoActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOoO0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        this.OooO0oO.clear();
        Map<String, Object> map = this.OooO0oO;
        Object OooO0O0 = C2048xr.OooO0O0(getIntent(), "ChannelId", null, 2, null);
        Object obj = "";
        if (OooO0O0 == null) {
            OooO0O0 = obj;
        }
        map.put("channelId", OooO0O0);
        Map<String, Object> map2 = this.OooO0oO;
        Object OooO0O02 = C2048xr.OooO0O0(getIntent(), "VideoId", null, 2, null);
        if (OooO0O02 != null) {
            obj = OooO0O02;
        }
        map2.put("id", obj);
        this.OooO0oO.put("type", 2);
        OooO0o0().OooOo00(this.OooO0oO);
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
