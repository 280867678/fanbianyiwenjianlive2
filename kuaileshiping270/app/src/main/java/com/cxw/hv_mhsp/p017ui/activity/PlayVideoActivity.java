package com.cxw.hv_mhsp.p017ui.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.JZMediaHlsExo;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_mhsp.bean.Video;
import com.cxw.hv_mhsp.net.MhSpViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1660n0;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.exoplayer2.util.u50;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_mhsp.ui.activity.PlayVideoActivity */
/* loaded from: classes5.dex */
public final class PlayVideoActivity extends BaseActivity<MhSpViewModel, BasePlayVideoLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(new OooO0O0());
    public final Map<String, Object> OooO0oo = new LinkedHashMap();

    /* renamed from: com.cxw.hv_mhsp.ui.activity.PlayVideoActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends Video>> {

        /* renamed from: com.cxw.hv_mhsp.ui.activity.PlayVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2908OooO00o extends AbstractC1943uw implements AbstractC2015wv<Video, C2122zs> {
            public C2908OooO00o() {
                super(1);
            }

            public final void OooO0O0(Video video) {
                C1907tw.OooO0o0(video, WebvttCueParser.TAG_VOICE);
                PlayVideoActivity.this.OooOOO(C1450h1.OooO0Oo(C1450h1.OooO0O0, "MhSpVideoUrl", null, 2, null) + video.getVod_url(), "MhSp" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MhSpImageUrl", null, 2, null) + video.getVod_pic());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(Video video) {
                OooO0O0(video);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mhsp.ui.activity.PlayVideoActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<Video> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new C2908OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.activity.PlayVideoActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<Boolean> {
        public OooO0O0() {
            super(0);
        }

        public final boolean OooO0O0() {
            Boolean bool = (Boolean) C2048xr.OooO0O0(PlayVideoActivity.this.getIntent(), "shortVideo", null, 2, null);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(OooO0O0());
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        if (OooOO0o()) {
            StringBuilder sb = new StringBuilder();
            sb.append(C1450h1.OooO0Oo(C1450h1.OooO0O0, "MhSpShortVideoUrl", null, 2, null));
            String str = (String) C2048xr.OooO0O0(getIntent(), "url", null, 2, null);
            String str2 = "";
            if (str == null) {
                str = str2;
            }
            sb.append(str);
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append("MhSp");
            sb3.append(C1450h1.OooO0Oo(C1450h1.OooO0O0, "MhSpImageUrl", null, 2, null));
            String str3 = (String) C2048xr.OooO0O0(getIntent(), "img", null, 2, null);
            if (str3 != null) {
                str2 = str3;
            }
            sb3.append(str2);
            OooOOO(sb2, sb3.toString());
            return;
        }
        OooOOO0();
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

    public final boolean OooOO0o() {
        return ((Boolean) this.OooO0oO.getValue()).booleanValue();
    }

    public final void OooOOO(String str, String str2) {
        PlayVideo playVideo = OooO0Oo().OooO0O0;
        playVideo.setUp(str, "", 0, JZMediaHlsExo.class);
        Glide.with((FragmentActivity) this).load(str2).into(playVideo.posterImageView);
    }

    public final void OooOOO0() {
        this.OooO0oo.clear();
        Map<String, Object> map = this.OooO0oo;
        int OooO0O02 = C2048xr.OooO0O0(getIntent(), "vodId", null, 2, null);
        if (OooO0O02 == null) {
            OooO0O02 = 0;
        }
        map.put("vod_id", OooO0O02);
        a60 OooO0OO = a60.OooO0OO(u50.OooO0Oo("application/json"), C1660n0.OooO0O0(C1623m.OooO00o(this.OooO0oo)));
        C1907tw.OooO0Oo(OooO0OO, "RequestBody.create(\n    …m.toJson())\n            )");
        OooO0o0().OooOOo(OooO0OO);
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
