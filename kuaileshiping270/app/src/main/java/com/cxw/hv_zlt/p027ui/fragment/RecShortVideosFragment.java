package com.cxw.hv_zlt.p027ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.ViewPagerLayoutManager;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.adapter.ShortVideosAdapter;
import com.cxw.hv_zlt.bean.RecShortVideosEntity;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.cxw.hv_zlt.p027ui.activity.ActressDetailActivity;
import com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1732p;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o0000OO0;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.exoplayer2.util.oOO0OoO0;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.fragment.RecShortVideosFragment */
/* loaded from: classes6.dex */
public final class RecShortVideosFragment extends BaseFragment<ZltViewModel, BaseRefreshRvLayoutBinding> {
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO.OooO0Oo);
    public int OooOO0 = 1;
    public final Map<String, Object> OooOO0O = new LinkedHashMap();

    /* renamed from: com.cxw.hv_zlt.ui.fragment.RecShortVideosFragment$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<ShortVideosAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ShortVideosAdapter invoke() {
            return new ShortVideosAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.RecShortVideosFragment$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends RecShortVideosEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.fragment.RecShortVideosFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2994OooO00o extends AbstractC1943uw implements AbstractC2015wv<RecShortVideosEntity, C2122zs> {
            public C2994OooO00o() {
                super(1);
            }

            public final void OooO0O0(RecShortVideosEntity recShortVideosEntity) {
                C1907tw.OooO0o0(recShortVideosEntity, GoogleApiAvailabilityLight.TRACKING_SOURCE_NOTIFICATION);
                SmartRefreshLayout smartRefreshLayout = RecShortVideosFragment.OooOOo0(RecShortVideosFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    RecShortVideosFragment.this.OooOo0o().OoooOoo(recShortVideosEntity.getList());
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    RecShortVideosFragment.this.OooOo0o().OooO0Oo(recShortVideosEntity.getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(RecShortVideosEntity recShortVideosEntity) {
                OooO0O0(recShortVideosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.fragment.RecShortVideosFragment$OooO00o$OooO0O0 */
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
            RecShortVideosFragment recShortVideosFragment = RecShortVideosFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(recShortVideosFragment, v0Var, new C2994OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.RecShortVideosFragment$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 implements AbstractC1732p {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO00o(int i, boolean z) {
            RecShortVideosFragment.this.OooOo(i);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO0O0(boolean z, int i) {
            o000O00 o000o00;
            View Oooo0O0 = RecShortVideosFragment.this.OooOo0o().Oooo0O0(i, R$id.vod);
            if (Oooo0O0 != null && (o000o00 = o000O00.CURRENT_JZVD) != null) {
                if (Oooo0O0 != null) {
                    o0000OO0 o0000oo0 = ((TikTokPlayer) Oooo0O0).jzDataSource;
                    o0000OO0 o0000oo02 = o000o00.jzDataSource;
                    C1907tw.OooO0Oo(o0000oo02, "Jzvd.CURRENT_JZVD.jzDataSource");
                    if (o0000oo0.OooO0O0(o0000oo02.OooO0Oo())) {
                        o000O00.releaseAllVideos();
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cxw.comment.video.TikTokPlayer");
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO0OO() {
            RecShortVideosFragment.this.OooOo(0);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.RecShortVideosFragment$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            RecShortVideosFragment.this.OooOO0 = 1;
            RecShortVideosFragment.this.OooOoO0();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.RecShortVideosFragment$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            RecShortVideosFragment.this.OooOO0++;
            RecShortVideosFragment.this.OooOoO0();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.RecShortVideosFragment$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 implements oOO0OoO0 {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO0OoO0
        public final void OooO00o(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                RecShortVideosEntity.C1037T t = (RecShortVideosEntity.C1037T) item;
                RecShortVideosFragment recShortVideosFragment = RecShortVideosFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("AuthorId", t.getAuthor_uuid()), C1976vs.OooO00o("AuthorName", t.getName()), C1976vs.OooO00o("ShortVideo", Boolean.TRUE)};
                FragmentActivity activity = recShortVideosFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ActressDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.RecShortVideosEntity.T");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(RecShortVideosFragment recShortVideosFragment) {
        return recShortVideosFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOO0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        OooO0oO.OooO0OO.Oooo000(false);
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        ViewPagerLayoutManager viewPagerLayoutManager = new ViewPagerLayoutManager(getContext(), 1);
        viewPagerLayoutManager.OooO0Oo(new OooO0O0());
        C2122zs zsVar = C2122zs.OooO00o;
        CustomViewExtKt.OooO0Oo(recyclerView, viewPagerLayoutManager, OooOo0o(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0o().Ooooo0o(new OooOO0());
    }

    public final void OooOo(int i) {
        View Oooo0O0 = OooOo0o().Oooo0O0(i, R$id.vod);
        if (Oooo0O0 != null && o000O00.CURRENT_JZVD == null) {
            if (Oooo0O0 != null) {
                ((TikTokPlayer) Oooo0O0).startVideoAfterPreloading();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.comment.video.TikTokPlayer");
        }
    }

    public final ShortVideosAdapter OooOo0o() {
        return (ShortVideosAdapter) this.OooO.getValue();
    }

    public final void OooOoO0() {
        this.OooOO0O.clear();
        this.OooOO0O.put("page", Integer.valueOf(this.OooOO0));
        this.OooOO0O.put(CacheFileMetadataIndex.COLUMN_LENGTH, 10);
        OooO().OooOoOO(this.OooOO0O);
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        o000O00.releaseAllVideos();
    }
}
