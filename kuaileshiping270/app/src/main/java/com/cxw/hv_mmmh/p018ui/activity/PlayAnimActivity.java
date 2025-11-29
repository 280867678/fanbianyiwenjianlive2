package com.cxw.hv_mmmh.p018ui.activity;

import android.os.Bundle;
import androidx.core.graphics.PaintCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.JZMediaExo;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_mmmh.net.MmMhViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1232b0;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1477hv;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2090yw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o000O00;
import java.io.File;
import java.util.Arrays;

/* renamed from: com.cxw.hv_mmmh.ui.activity.PlayAnimActivity */
/* loaded from: classes5.dex */
public final class PlayAnimActivity extends BaseActivity<MmMhViewModel, BasePlayVideoLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(new OooO0O0());
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO0OO());

    /* renamed from: com.cxw.hv_mmmh.ui.activity.PlayAnimActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends String>> {

        /* renamed from: com.cxw.hv_mmmh.ui.activity.PlayAnimActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2917OooO00o extends AbstractC1943uw implements AbstractC2015wv<String, C2122zs> {
            public C2917OooO00o() {
                super(1);
            }

            public final void OooO0O0(String str) {
                C1907tw.OooO0o0(str, PaintCompat.EM_STRING);
                C1477hv.OooO0OO(new File(PlayAnimActivity.this.OooOOOO()), str, null, 2, null);
                BasePlayVideoLayoutBinding OooOO0O = PlayAnimActivity.OooOO0O(PlayAnimActivity.this);
                PlayVideo playVideo = OooOO0O.OooO0O0;
                C2090yw ywVar = C2090yw.OooO00o;
                String format = String.format("http://127.0.0.1:%s%s", Arrays.copyOf(new Object[]{9682, PlayAnimActivity.this.OooOOOO()}, 2));
                C1907tw.OooO0Oo(format, "java.lang.String.format(format, *args)");
                String str2 = "";
                playVideo.setUp(format, str2, 0, JZMediaExo.class);
                RequestManager with = Glide.with((FragmentActivity) PlayAnimActivity.this);
                String str3 = (String) C2048xr.OooO0O0(PlayAnimActivity.this.getIntent(), "VideoCover", null, 2, null);
                if (str3 != null) {
                    str2 = str3;
                }
                with.load(str2).into(OooOO0O.OooO0O0.posterImageView);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(String str) {
                OooO0O0(str);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mmmh.ui.activity.PlayAnimActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<String> v0Var) {
            PlayAnimActivity playAnimActivity = PlayAnimActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playAnimActivity, v0Var, new C2917OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.activity.PlayAnimActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(PlayAnimActivity.this.getIntent(), "avKey", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.activity.PlayAnimActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            File filesDir = PlayAnimActivity.this.getFilesDir();
            C1907tw.OooO0Oo(filesDir, "filesDir");
            sb.append(filesDir.getPath());
            sb.append(File.separator);
            sb.append(PlayAnimActivity.this.OooOOO());
            sb.append(".m3u8");
            return sb.toString();
        }
    }

    public static final /* synthetic */ BasePlayVideoLayoutBinding OooOO0O(PlayAnimActivity playAnimActivity) {
        return playAnimActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0OO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooOO0o(OooOOO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
        C1232b0.OooOoO0();
    }

    public final String OooOOO() {
        return (String) this.OooO0oO.getValue();
    }

    public final String OooOOOO() {
        return (String) this.OooO0oo.getValue();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        File file = new File(OooOOOO());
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
