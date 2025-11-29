package com.cxw.hv_m91porn;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.JZMediaExo;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_m91porn.net.M91pornViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1454h5;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1801qy;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o000O00;

/* loaded from: classes7.dex */
public final class PlayVideoActivity extends BaseActivity<M91pornViewModel, BasePlayVideoLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(new OooO0O0());

    /* loaded from: classes7.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends String>> {

        /* renamed from: com.cxw.hv_m91porn.PlayVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C2903OooO00o extends AbstractC1943uw implements AbstractC2015wv<String, C2122zs> {
            public C2903OooO00o() {
                super(1);
            }

            public final void OooO0O0(String str) {
                C1907tw.OooO0o0(str, WebvttCueParser.TAG_VOICE);
                String OooO0OO = C1454h5.OooO0OO(str);
                BasePlayVideoLayoutBinding OooOO0O = PlayVideoActivity.OooOO0O(PlayVideoActivity.this);
                String str2 = "";
                OooOO0O.OooO0O0.setUp(OooO0OO, str2, 0, JZMediaExo.class);
                RequestManager with = Glide.with((FragmentActivity) PlayVideoActivity.this);
                String str3 = (String) C2048xr.OooO0O0(PlayVideoActivity.this.getIntent(), "VodImg", null, 2, null);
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

        /* loaded from: classes7.dex */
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
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new C2903OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* loaded from: classes7.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(PlayVideoActivity.this.getIntent(), "VodImg", null, 2, null);
            return str != null ? str : "";
        }
    }

    public static final /* synthetic */ BasePlayVideoLayoutBinding OooOO0O(PlayVideoActivity playVideoActivity) {
        return playVideoActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0Oo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        String OooOO0o = OooOO0o();
        int Oooo00o = C1801qy.Oooo00o(OooOO0o(), "/", 0, false, 6, null) + 1;
        if (OooOO0o != null) {
            String substring = OooOO0o.substring(Oooo00o);
            C1907tw.OooO0Oo(substring, "(this as java.lang.String).substring(startIndex)");
            String str = (String) C1801qy.OoooO0(substring, new String[]{"."}, false, 0, 6, null).get(0);
            String.valueOf(str);
            BasePlayVideoLayoutBinding OooO0Oo = OooO0Oo();
            PlayVideo playVideo = OooO0Oo.OooO0O0;
            playVideo.setUp("https://la.killcovid2021.com/m3u8/" + str + WebvttCueParser.CHAR_SLASH + str + ".m3u8", "", 0, JZMediaExo.class);
            Glide.with((FragmentActivity) this).load(OooOO0o()).into(OooO0Oo.OooO0O0.posterImageView);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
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

    public final String OooOO0o() {
        return (String) this.OooO0oO.getValue();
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
