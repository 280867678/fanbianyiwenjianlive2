package com.cxw.hv_zlt.p027ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_zlt.adapter.VideosAdapter;
import com.cxw.hv_zlt.bean.HomeVideosEntity;
import com.cxw.hv_zlt.bean.Vod;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.cxw.hv_zlt.p027ui.activity.ActressDetailActivity;
import com.cxw.hv_zlt.p027ui.activity.PlayVideoActivity;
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
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1832rt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.oOO0OoO0;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.fragment.HomeChildFragment */
/* loaded from: classes6.dex */
public final class HomeChildFragment extends BaseFragment<ZltViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public int OooO = 1;
    public String OooOO0 = "";
    public final Map<String, Object> OooOO0O = new LinkedHashMap();
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_zlt.ui.fragment.HomeChildFragment$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.HomeChildFragment$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final HomeChildFragment OooO00o(int i, String str) {
            C1907tw.OooO0o0(str, "navId");
            HomeChildFragment homeChildFragment = new HomeChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            bundle.putString("NavId", str);
            C2122zs zsVar = C2122zs.OooO00o;
            homeChildFragment.setArguments(bundle);
            return homeChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.HomeChildFragment$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends HomeVideosEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.fragment.HomeChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<HomeVideosEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(HomeVideosEntity homeVideosEntity) {
                C1907tw.OooO0o0(homeVideosEntity, "lv");
                SmartRefreshLayout smartRefreshLayout = HomeChildFragment.OooOOo0(HomeChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    HomeChildFragment.this.OooOo0O().OoooOoo(C1832rt.OooOOoo(homeVideosEntity.getTopContent(), homeVideosEntity.getRecContent().getList()));
                } else if (homeVideosEntity.getRecContent().getHasNextPage() == 0) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    HomeChildFragment.this.OooOo0O().OooO0Oo(homeVideosEntity.getRecContent().getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(HomeVideosEntity homeVideosEntity) {
                OooO0O0(homeVideosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.fragment.HomeChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2992OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2992OooO0O0 OooO0Oo = new C2992OooO0O0();

            public C2992OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<HomeVideosEntity> v0Var) {
            HomeChildFragment homeChildFragment = HomeChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeChildFragment, v0Var, new OooO00o(), C2992OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.HomeChildFragment$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HomeChildFragment.this.OooO = 1;
            HomeChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.HomeChildFragment$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HomeChildFragment.this.OooO++;
            HomeChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.HomeChildFragment$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                HomeChildFragment homeChildFragment = HomeChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VodId", ((Vod) item).getVideo_uuid())};
                FragmentActivity activity = homeChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.Vod");
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.HomeChildFragment$OooOO0O */
    /* loaded from: classes6.dex */
    public static final class OooOO0O implements oOO0OoO0 {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.oOO0OoO0
        public final void OooO00o(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                Vod vod = (Vod) item;
                HomeChildFragment homeChildFragment = HomeChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("AuthorId", vod.getAuthor_uuid()), C1976vs.OooO00o("AuthorName", vod.getAuthor_name()), C1976vs.OooO00o("AuthorImg", vod.getAuthor_img())};
                FragmentActivity activity = homeChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ActressDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.Vod");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(HomeChildFragment homeChildFragment) {
        return homeChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0oO().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0O(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOO0());
        OooOo0O().Ooooo0o(new OooOO0O());
    }

    public final VideosAdapter OooOo0O() {
        return (VideosAdapter) this.OooOO0o.getValue();
    }

    public final void OooOo0o() {
        this.OooOO0O.clear();
        this.OooOO0O.put("page", Integer.valueOf(this.OooO));
        this.OooOO0O.put(CacheFileMetadataIndex.COLUMN_LENGTH, 10);
        this.OooOO0O.put("modular_uuid", this.OooOO0);
        OooO().OooOo0(this.OooOO0O);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getInt("PageIndex");
            String string = arguments.getString("NavId");
            if (string == null) {
                string = "";
            }
            this.OooOO0 = string;
        }
    }
}
