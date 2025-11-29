package com.cxw.hv_fulao2.p010ui.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.JZMediaExo;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_fulao2.bean.VideoEntity;
import com.cxw.hv_fulao2.net.Fl2ViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1232b0;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1477hv;
import com.google.android.exoplayer2.util.C1519j1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2024x3;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2090yw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o000O00;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_fulao2.ui.activity.PlayVideoActivity */
/* loaded from: classes4.dex */
public final class PlayVideoActivity extends BaseActivity<Fl2ViewModel, BasePlayVideoLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(new OooO());
    public final Map<String, Object> OooO0oo = new LinkedHashMap();
    public String OooO = "";
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooO0o());
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooO0OO());

    /* renamed from: com.cxw.hv_fulao2.ui.activity.PlayVideoActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(PlayVideoActivity.this.getIntent(), "VideoId", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.PlayVideoActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideoEntity>> {

        /* renamed from: com.cxw.hv_fulao2.ui.activity.PlayVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2812OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideoEntity, C2122zs> {
            public C2812OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideoEntity videoEntity) {
                C1907tw.OooO0o0(videoEntity, WebvttCueParser.TAG_VOICE);
                PlayVideoActivity.this.OooO = videoEntity.getThumb();
                PlayVideoActivity.this.OooO0o0().OooO0oO(videoEntity.getVideo_urls().getP480() + "&token=" + C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideoEntity videoEntity) {
                OooO0O0(videoEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_fulao2.ui.activity.PlayVideoActivity$OooO00o$OooO0O0 */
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
            C1268c.OooO0OO(playVideoActivity, v0Var, new C2812OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.PlayVideoActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends String>> {

        /* renamed from: com.cxw.hv_fulao2.ui.activity.PlayVideoActivity$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<String, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(String str) {
                C1907tw.OooO0o0(str, "s");
                String str2 = "=======" + str;
                C1477hv.OooO0OO(new File(PlayVideoActivity.this.OooOOOo()), str, null, 2, null);
                BasePlayVideoLayoutBinding OooOO0O = PlayVideoActivity.OooOO0O(PlayVideoActivity.this);
                PlayVideo playVideo = OooOO0O.OooO0O0;
                C2090yw ywVar = C2090yw.OooO00o;
                String format = String.format("http://127.0.0.1:%s%s", Arrays.copyOf(new Object[]{9682, PlayVideoActivity.this.OooOOOo()}, 2));
                C1907tw.OooO0Oo(format, "java.lang.String.format(format, *args)");
                playVideo.setUp(format, "", 0, JZMediaExo.class);
                Glide.with((FragmentActivity) PlayVideoActivity.this).load("FuLao2https://images.whkthouse.com" + PlayVideoActivity.this.OooO).into(OooOO0O.OooO0O0.posterImageView);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(String str) {
                OooO0O0(str);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_fulao2.ui.activity.PlayVideoActivity$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2813OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2813OooO0O0 OooO0Oo = new C2813OooO0O0();

            public C2813OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<String> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new OooO00o(), C2813OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.PlayVideoActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            return PlayVideoActivity.this.OooOOo0() + "fl2.m3u8";
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.PlayVideoActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            File filesDir = PlayVideoActivity.this.getFilesDir();
            C1907tw.OooO0Oo(filesDir, "filesDir");
            sb.append(filesDir.getPath());
            sb.append(File.separator);
            sb.append("FuLao2");
            sb.append(File.separator);
            return sb.toString();
        }
    }

    public static final /* synthetic */ BasePlayVideoLayoutBinding OooOO0O(PlayVideoActivity playVideoActivity) {
        return playVideoActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOooo().observe(this, new OooO00o());
        OooO0o0().OooOooO().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooOOoo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1232b0.OooOoO0();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
        File file = new File(OooOOo0());
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public final String OooOOOo() {
        return (String) this.OooOO0O.getValue();
    }

    public final String OooOOo() {
        return (String) this.OooO0oO.getValue();
    }

    public final String OooOOo0() {
        return (String) this.OooOO0.getValue();
    }

    public final void OooOOoo() {
        this.OooO0oo.clear();
        this.OooO0oo.put("an_quality", "480");
        this.OooO0oo.put("an_stream", "https://tv-as.cblhealth.com");
        this.OooO0oo.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        Map<String, Object> map = this.OooO0oo;
        map.put("path", "v1/video/info/" + OooOOo());
        this.OooO0oo.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO0o0().OooOOoo(OooOOo(), C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooO0oo)));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        File file = new File(OooOOOo());
        if (file.isFile() && file.exists()) {
            file.delete();
        }
        C1232b0.OooOoO();
        o000O00.releaseAllVideos();
        super.onDestroy();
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
