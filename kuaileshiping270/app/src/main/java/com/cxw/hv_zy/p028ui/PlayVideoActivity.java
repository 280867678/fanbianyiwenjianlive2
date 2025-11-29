package com.cxw.hv_zy.p028ui;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.PlayVideo;
import com.cxw.comment.video.PropertyJZMediaExo;
import com.cxw.hv_zy.bean.Video;
import com.cxw.hv_zy.net.ZYViewModel;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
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
import com.google.android.exoplayer2.util.o000O00;

/* renamed from: com.cxw.hv_zy.ui.PlayVideoActivity */
/* loaded from: classes6.dex */
public final class PlayVideoActivity extends BaseActivity<ZYViewModel, BasePlayVideoLayoutBinding> {

    /* renamed from: com.cxw.hv_zy.ui.PlayVideoActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends Video>> {

        /* renamed from: com.cxw.hv_zy.ui.PlayVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C3002OooO00o extends AbstractC1943uw implements AbstractC2015wv<Video, C2122zs> {
            public C3002OooO00o() {
                super(1);
            }

            public final void OooO0O0(Video video) {
                C1907tw.OooO0o0(video, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                BasePlayVideoLayoutBinding OooOO0O = PlayVideoActivity.OooOO0O(PlayVideoActivity.this);
                PlayVideo playVideo = OooOO0O.OooO0O0;
                playVideo.setUp("https://avapp.clapia.me/api/m3u8/decode/brush?path=" + video.getVideoUrl(), video.getTitle(), 0, PropertyJZMediaExo.class);
                RequestManager with = Glide.with((FragmentActivity) PlayVideoActivity.this);
                with.load("Mt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "ZYImgUrl", null, 2, null) + WebvttCueParser.CHAR_SLASH + video.getCoverImg().get(0)).into(OooOO0O.OooO0O0.posterImageView);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(Video video) {
                OooO0O0(video);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zy.ui.PlayVideoActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<Video> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new C3002OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    public static final /* synthetic */ BasePlayVideoLayoutBinding OooOO0O(PlayVideoActivity playVideoActivity) {
        return playVideoActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0oo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        ZYViewModel OooO0o0 = OooO0o0();
        Integer num = (Integer) C2048xr.OooO0O0(getIntent(), "VideoId", null, 2, null);
        OooO0o0.OooOOOO(num != null ? num.intValue() : 0);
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
