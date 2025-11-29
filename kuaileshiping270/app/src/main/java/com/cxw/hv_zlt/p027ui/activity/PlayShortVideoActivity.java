package com.cxw.hv_zlt.p027ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.adapter.ShortVideosAdapter;
import com.cxw.hv_zlt.bean.RecShortVideosEntity;
import com.cxw.hv_zlt.databinding.ZltPlayShortVideoBinding;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.O0O0;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.exoplayer2.util.oOO0OoO0;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity */
/* loaded from: classes6.dex */
public final class PlayShortVideoActivity extends BaseActivity<ZltViewModel, ZltPlayShortVideoBinding> {
    public LinearLayoutManager OooO0oo;
    public int OooOO0;
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOOO0.OooO0Oo);
    public int OooO = 1;
    public final Map<String, Object> OooOO0O = new LinkedHashMap();

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO implements oOO0OoO0 {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO0OoO0
        public final void OooO00o(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                RecShortVideosEntity.C1037T t = (RecShortVideosEntity.C1037T) item;
                PlayShortVideoActivity playShortVideoActivity = PlayShortVideoActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("AuthorId", t.getAuthor_uuid()), C1976vs.OooO00o("AuthorName", t.getName()), C1976vs.OooO00o("ShortVideo", Boolean.TRUE)};
                Intent intent = new Intent(playShortVideoActivity, ActressDetailActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                playShortVideoActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.RecShortVideosEntity.T");
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends RecShortVideosEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2986OooO00o extends AbstractC1943uw implements AbstractC2015wv<RecShortVideosEntity, C2122zs> {
            public C2986OooO00o() {
                super(1);
            }

            public final void OooO0O0(RecShortVideosEntity recShortVideosEntity) {
                C1907tw.OooO0o0(recShortVideosEntity, GoogleApiAvailabilityLight.TRACKING_SOURCE_NOTIFICATION);
                SmartRefreshLayout smartRefreshLayout = PlayShortVideoActivity.OooOO0O(PlayShortVideoActivity.this).OooO0O0;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    PlayShortVideoActivity.this.OooOOoo().OoooOoo(recShortVideosEntity.getList());
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    PlayShortVideoActivity.this.OooOOoo().OooO0Oo(recShortVideosEntity.getList());
                    ViewPager2 viewPager2 = PlayShortVideoActivity.OooOO0O(PlayShortVideoActivity.this).OooO0OO;
                    C1907tw.OooO0Oo(viewPager2, "binding.vp2");
                    viewPager2.setCurrentItem(PlayShortVideoActivity.this.OooOO0 + 1);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(RecShortVideosEntity recShortVideosEntity) {
                OooO0O0(recShortVideosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<RecShortVideosEntity> v0Var) {
            PlayShortVideoActivity playShortVideoActivity = PlayShortVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(playShortVideoActivity, v0Var, new C2986OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<C2122zs> {
        public OooO0O0() {
            super(0);
        }

        public final void OooO0O0() {
            PlayShortVideoActivity.this.OooO0OO();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ C2122zs invoke() {
            OooO0O0();
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<AdError, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(AdError adError) {
            C1907tw.OooO0o0(adError, "it");
            PlayShortVideoActivity.this.OooO0OO();
            PlayShortVideoActivity.OooOO0O(PlayShortVideoActivity.this).OooO0O0.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(AdError adError) {
            OooO0O0(adError);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<C2122zs> {
        public OooO0o() {
            super(0);
        }

        public final void OooO0O0() {
            PlayShortVideoActivity.this.OooO0OO();
            PlayShortVideoActivity.OooOO0O(PlayShortVideoActivity.this).OooO0O0.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ C2122zs invoke() {
            OooO0O0();
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 implements AbstractC1404fr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            PlayShortVideoActivity.this.OooO = 1;
            PlayShortVideoActivity.this.OooOo0();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity$OooOO0O */
    /* loaded from: classes6.dex */
    public static final class OooOO0O implements AbstractC1332dr {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            PlayShortVideoActivity.this.OooO++;
            PlayShortVideoActivity.this.OooOo0();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity$OooOOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC1618lv<ShortVideosAdapter> {
        public static final OooOOO0 OooO0Oo = new OooOOO0();

        public OooOOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ShortVideosAdapter invoke() {
            return new ShortVideosAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ ZltPlayShortVideoBinding OooOO0O(PlayShortVideoActivity playShortVideoActivity) {
        return playShortVideoActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOO0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooOO0("需要看广告强制");
        O0O0.OooO00o.OooO00o(this, new OooO0O0(), new OooO0o(), new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOoo().Ooooo0o(new OooO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        ZltPlayShortVideoBinding OooO0Oo = OooO0Oo();
        ViewPager2 viewPager2 = OooO0Oo.OooO0OO;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(OooOOoo());
        View childAt = OooO0Oo.OooO0OO.getChildAt(0);
        if (childAt != null) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) childAt).getLayoutManager();
            if (layoutManager != null) {
                this.OooO0oo = (LinearLayoutManager) layoutManager;
                OooO0Oo.OooO0OO.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.cxw.hv_zlt.ui.activity.PlayShortVideoActivity$initView$$inlined$with$lambda$1
                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public void onPageSelected(int i) {
                        super.onPageSelected(i);
                        PlayShortVideoActivity.this.OooOO0 = i;
                        PlayShortVideoActivity.this.OooOo00();
                    }
                });
                OooO0Oo.OooO0O0.Oooo0(new OooOO0());
                OooO0Oo.OooO0O0.Oooo00o(new OooOO0O());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
    }

    public final ShortVideosAdapter OooOOoo() {
        return (ShortVideosAdapter) this.OooO0oO.getValue();
    }

    public final void OooOo0() {
        this.OooOO0O.clear();
        this.OooOO0O.put("page", Integer.valueOf(this.OooO));
        this.OooOO0O.put(CacheFileMetadataIndex.COLUMN_LENGTH, 10);
        Map<String, Object> map = this.OooOO0O;
        Object OooO0O02 = C2048xr.OooO0O0(getIntent(), "VideoId", null, 2, null);
        if (OooO0O02 == null) {
            OooO0O02 = "";
        }
        map.put("video_uuid", OooO0O02);
        OooO0o0().OooOoOO(this.OooOO0O);
    }

    public final void OooOo00() {
        View findViewByPosition;
        TikTokPlayer tikTokPlayer;
        o000O00.releaseAllVideos();
        LinearLayoutManager linearLayoutManager = this.OooO0oo;
        if (linearLayoutManager != null && (findViewByPosition = linearLayoutManager.findViewByPosition(this.OooOO0)) != null && (tikTokPlayer = (TikTokPlayer) findViewByPosition.findViewById(R$id.vod)) != null) {
            tikTokPlayer.startVideoAfterPreloading();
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
