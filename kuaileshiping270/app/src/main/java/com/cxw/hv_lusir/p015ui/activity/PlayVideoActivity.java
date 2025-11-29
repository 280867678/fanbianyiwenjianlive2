package com.cxw.hv_lusir.p015ui.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.PropertyJZMediaExo;
import com.cxw.hv_lusir.bean.VideoUrlLineEntity;
import com.cxw.hv_lusir.net.LuSirViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o000O00;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_lusir.ui.activity.PlayVideoActivity */
/* loaded from: classes4.dex */
public final class PlayVideoActivity extends BaseActivity<LuSirViewModel, BasePlayVideoLayoutBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO0OO());
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooO0O0());

    /* renamed from: com.cxw.hv_lusir.ui.activity.PlayVideoActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideoUrlLineEntity>> {

        /* renamed from: com.cxw.hv_lusir.ui.activity.PlayVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2875OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideoUrlLineEntity, C2122zs> {
            public C2875OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideoUrlLineEntity videoUrlLineEntity) {
                C1907tw.OooO0o0(videoUrlLineEntity, "T");
                BasePlayVideoLayoutBinding OooOO0O = PlayVideoActivity.OooOO0O(PlayVideoActivity.this);
                OooOO0O.OooO0O0.setUp(C1907tw.OooO00o(PlayVideoActivity.this.OooOOO(), "av") ? videoUrlLineEntity.getLine().get(0).getLine().getS720() : videoUrlLineEntity.getLine().get(0).getLine().getS240(), videoUrlLineEntity.getData().getTitle(), 0, PropertyJZMediaExo.class);
                RequestManager with = Glide.with((FragmentActivity) PlayVideoActivity.this);
                with.load("LuSir" + videoUrlLineEntity.getData().getCover_thumb()).into(OooOO0O.OooO0O0.posterImageView);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideoUrlLineEntity videoUrlLineEntity) {
                OooO0O0(videoUrlLineEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<VideoUrlLineEntity> v0Var) {
            PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playVideoActivity, v0Var, new C2875OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.activity.PlayVideoActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO0O0() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(PlayVideoActivity.this.getIntent(), "id", null, 2, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(OooO0O0());
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.activity.PlayVideoActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(PlayVideoActivity.this.getIntent(), "VideoType", null, 2, null);
            return str != null ? str : "";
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
        OooOOOO();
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

    public final String OooOOO() {
        return (String) this.OooO0oo.getValue();
    }

    public final int OooOOO0() {
        return ((Number) this.OooO.getValue()).intValue();
    }

    public final void OooOOOO() {
        this.OooO0oO.clear();
        this.OooO0oO.put("mod", OooOOO());
        this.OooO0oO.put("id", Integer.valueOf(OooOOO0()));
        this.OooO0oO.put("code", "detail");
        OooO0o0().OooO0o0(this.OooO0oO, 1);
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
