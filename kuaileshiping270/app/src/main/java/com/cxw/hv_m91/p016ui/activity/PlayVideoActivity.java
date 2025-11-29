package com.cxw.hv_m91.p016ui.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.JZMediaExo;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_m91.net.M91ViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1232b0;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1274c5;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1419g5;
import com.google.android.exoplayer2.util.C1590l1;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2025x4;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2090yw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.c60;
import com.google.android.exoplayer2.util.o000O00;
import java.io.File;
import java.util.Arrays;

/* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity */
/* loaded from: classes4.dex */
public final class PlayVideoActivity extends BaseActivity<M91ViewModel, BasePlayVideoLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(new OooOO0O());
    public String OooO0oo = "";
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooO());
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooOO0());
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooO0o());

    /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            File filesDir = PlayVideoActivity.this.getFilesDir();
            C1907tw.OooO0Oo(filesDir, "filesDir");
            sb.append(filesDir.getPath());
            sb.append(File.separator);
            sb.append("Film");
            sb.append(File.separator);
            return sb.toString();
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends c60>> {

        /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2890OooO00o extends AbstractC1943uw implements AbstractC2015wv<c60, C2122zs> {
            public C2890OooO00o() {
                super(1);
            }

            public final void OooO0O0(c60 c60Var) {
                C1907tw.OooO0o0(c60Var, WebvttCueParser.TAG_VOICE);
                C1419g5.OooO00o.OooO00o(PlayVideoActivity.this.OooOOoo(), c60Var);
                C1590l1.OooO00o(PlayVideoActivity.this.OooOo00(), PlayVideoActivity.this.OooOOoo(), "hv.m3u8");
                PlayVideoActivity.this.OooO0OO();
                BasePlayVideoLayoutBinding OooOO0O = PlayVideoActivity.OooOO0O(PlayVideoActivity.this);
                PlayVideo playVideo = OooOO0O.OooO0O0;
                C2090yw ywVar = C2090yw.OooO00o;
                String format = String.format("http://127.0.0.1:%s%s", Arrays.copyOf(new Object[]{9682, PlayVideoActivity.this.OooOOo()}, 2));
                C1907tw.OooO0Oo(format, "java.lang.String.format(format, *args)");
                playVideo.setUp(format, "", 0, JZMediaExo.class);
                RequestManager with = Glide.with((FragmentActivity) PlayVideoActivity.this);
                with.load("M91" + PlayVideoActivity.this.OooO0oo).into(OooOO0O.OooO0O0.posterImageView);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(c60 c60Var) {
                OooO0O0(c60Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<? extends c60> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new C2890OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends C1274c5>> {

        /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<C1274c5, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(C1274c5 c5Var) {
                C1907tw.OooO0o0(c5Var, WebvttCueParser.TAG_VOICE);
                PlayVideoActivity.this.OooO0o0().OooOooO(c5Var.OooO00o());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C1274c5 c5Var) {
                OooO0O0(c5Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2891OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2891OooO0O0 OooO0Oo = new C2891OooO0O0();

            public C2891OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<C1274c5> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new OooO00o(), C2891OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO<T> implements Observer<AbstractC1948v0<? extends C2025x4>> {

        /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooO0OO$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<C2025x4, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(C2025x4 x4Var) {
                C1907tw.OooO0o0(x4Var, WebvttCueParser.TAG_VOICE);
                PlayVideoActivity.this.OooO0oo = x4Var.OooO00o();
                PlayVideoActivity.this.OooO0o0();
                x4Var.OooO0O0().OooO00o();
                throw null;
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C2025x4 x4Var) {
                OooO0O0(x4Var);
                throw null;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooO0OO$OooO0O0 */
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

        public OooO0OO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<C2025x4> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            return PlayVideoActivity.this.OooOOoo() + "hv.m3u8";
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            return PlayVideoActivity.this.OooOOoo() + "hv.zip";
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.PlayVideoActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(PlayVideoActivity.this.getIntent(), "SnsId", null, 2, null);
            return str != null ? str : "";
        }
    }

    public static final /* synthetic */ BasePlayVideoLayoutBinding OooOO0O(PlayVideoActivity playVideoActivity) {
        return playVideoActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOO0O().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooOoO0(OooOo0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooO0o0().OoooO0O().observe(this, new OooO0O0());
        OooO0o0().OooO0oo().observe(this, new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1232b0.OooOoO0();
        OooOOo0();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
    }

    public final String OooOOo() {
        return (String) this.OooOO0O.getValue();
    }

    public final void OooOOo0() {
        File file = new File(OooOo00());
        File file2 = new File(OooOOo());
        if (file.isFile() && file.exists()) {
            file.delete();
        }
        if (file2.isFile() && file2.exists()) {
            file2.delete();
        }
    }

    public final String OooOOoo() {
        return (String) this.OooO.getValue();
    }

    public final String OooOo0() {
        return (String) this.OooO0oO.getValue();
    }

    public final String OooOo00() {
        return (String) this.OooOO0.getValue();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        OooOOo0();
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
