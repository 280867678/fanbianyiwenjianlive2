package com.cxw.hv_xj.p023ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_xj.R$id;
import com.cxw.hv_xj.R$layout;
import com.cxw.hv_xj.adapter.BannerPicAdapter;
import com.cxw.hv_xj.adapter.BaseSectionAdapter;
import com.cxw.hv_xj.bean.BaseSection;
import com.cxw.hv_xj.bean.HomeEntity;
import com.cxw.hv_xj.bean.Vod;
import com.cxw.hv_xj.databinding.XjFragmentHomeBinding;
import com.cxw.hv_xj.net.XjViewModel;
import com.cxw.hv_xj.p023ui.activity.ChannelSectionMoreActivity;
import com.cxw.hv_xj.p023ui.activity.ClassifyActivity;
import com.cxw.hv_xj.p023ui.activity.PlayVideoActivity;
import com.cxw.hv_xj.p023ui.activity.SearchActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1832rt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.noober.background.view.BLLinearLayout;
import com.youth.banner.Banner;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnBannerListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_xj.ui.fragment.HomeFragment */
/* loaded from: classes5.dex */
public final class HomeFragment extends BaseFragment<XjViewModel, XjFragmentHomeBinding> {
    public final ArrayList<BaseSection> OooO = new ArrayList<>();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooO0OO());

    /* renamed from: com.cxw.hv_xj.ui.fragment.HomeFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = HomeFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, SearchActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 0));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.HomeFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends HomeEntity>> {

        /* renamed from: com.cxw.hv_xj.ui.fragment.HomeFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2963OooO00o extends AbstractC1943uw implements AbstractC2015wv<HomeEntity, C2122zs> {
            public C2963OooO00o() {
                super(1);
            }

            public final void OooO0O0(HomeEntity homeEntity) {
                C1907tw.OooO0o0(homeEntity, WebvttCueParser.TAG_VOICE);
                HomeFragment.this.OooOo0O(homeEntity.getV2sliderows());
                HomeFragment.OooOOo0(HomeFragment.this).OooO0o0.OooOOo0();
                HomeFragment.this.OooO.add(new BaseSection("香蕉头条", null, null, null, null, null, 62, null));
                for (Vod vod : C1832rt.OooOo0O(homeEntity.getDayrows(), 6)) {
                    HomeFragment.this.OooO.add(new BaseSection(null, null, vod.getVodid(), vod.getTitle(), vod.getCoverpic(), vod.getDuration(), 3, null));
                }
                HomeFragment.this.OooO.add(new BaseSection("最新视频", null, null, null, null, null, 62, null));
                for (Vod vod2 : C1832rt.OooOo0O(homeEntity.getLatestrows(), 6)) {
                    HomeFragment.this.OooO.add(new BaseSection(null, null, vod2.getVodid(), vod2.getTitle(), vod2.getCoverpic(), vod2.getDuration(), 3, null));
                }
                HomeFragment.this.OooO.add(new BaseSection("猜你喜欢", null, null, null, null, null, 62, null));
                for (Vod vod3 : C1832rt.OooOo0O(homeEntity.getLikerows(), 6)) {
                    HomeFragment.this.OooO.add(new BaseSection(null, null, vod3.getVodid(), vod3.getTitle(), vod3.getCoverpic(), vod3.getDuration(), 3, null));
                }
                HomeFragment.this.OooO.add(new BaseSection("偷拍自拍", null, null, null, null, null, 62, null));
                for (Vod vod4 : C1832rt.OooOo0O(homeEntity.getA_vodrows(), 6)) {
                    HomeFragment.this.OooO.add(new BaseSection(null, null, vod4.getVodid(), vod4.getTitle(), vod4.getCoverpic(), vod4.getDuration(), 3, null));
                }
                HomeFragment.this.OooO.add(new BaseSection("成人动漫", null, null, null, null, null, 62, null));
                for (Vod vod5 : C1832rt.OooOo0O(homeEntity.getB_vodrows(), 6)) {
                    HomeFragment.this.OooO.add(new BaseSection(null, null, vod5.getVodid(), vod5.getTitle(), vod5.getCoverpic(), vod5.getDuration(), 3, null));
                }
                HomeFragment.this.OooO.add(new BaseSection("金典伦理", null, null, null, null, null, 62, null));
                for (Vod vod6 : C1832rt.OooOo0O(homeEntity.getC_vodrows(), 6)) {
                    HomeFragment.this.OooO.add(new BaseSection(null, null, vod6.getVodid(), vod6.getTitle(), vod6.getCoverpic(), vod6.getDuration(), 3, null));
                }
                HomeFragment.this.OooO.add(new BaseSection("中文字幕", null, null, null, null, null, 62, null));
                for (Vod vod7 : C1832rt.OooOo0O(homeEntity.getD_vodrows(), 6)) {
                    HomeFragment.this.OooO.add(new BaseSection(null, null, vod7.getVodid(), vod7.getTitle(), vod7.getCoverpic(), vod7.getDuration(), 3, null));
                }
                HomeFragment.this.OooO.add(new BaseSection("不雅视频", null, null, null, null, null, 62, null));
                for (Vod vod8 : C1832rt.OooOo0O(homeEntity.getTagvodrows(), 6)) {
                    HomeFragment.this.OooO.add(new BaseSection(null, null, vod8.getVodid(), vod8.getTitle(), vod8.getCoverpic(), vod8.getDuration(), 3, null));
                }
                HomeFragment.this.OooO.add(new BaseSection("热片视频", null, null, null, null, null, 62, null));
                for (Vod vod9 : C1832rt.OooOo0O(homeEntity.getHotrows(), 6)) {
                    HomeFragment.this.OooO.add(new BaseSection(null, null, vod9.getVodid(), vod9.getTitle(), vod9.getCoverpic(), vod9.getDuration(), 3, null));
                }
                HomeFragment.this.OooOo0().OoooOoo(HomeFragment.this.OooO);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(HomeEntity homeEntity) {
                OooO0O0(homeEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_xj.ui.fragment.HomeFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<HomeEntity> v0Var) {
            HomeFragment homeFragment = HomeFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeFragment, v0Var, new C2963OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.HomeFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HomeFragment.this.OooO.clear();
            HomeFragment.this.OooO().OooOO0O();
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.HomeFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<BaseSectionAdapter> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseSectionAdapter invoke() {
            return new BaseSectionAdapter(R$layout.xj_item_base_section_title_layout, R$layout.xj_item_base_section_content_layout, HomeFragment.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.HomeFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                BaseSection baseSection = (BaseSection) item;
                if (baseSection.isHeader()) {
                    C1795qs[] qsVarArr = new C1795qs[0];
                    FragmentActivity activity = HomeFragment.this.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, ClassifyActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 0));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                HomeFragment homeFragment = HomeFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VodId", baseSection.getVodid()), C1976vs.OooO00o("Pic", baseSection.getCover())};
                FragmentActivity activity2 = homeFragment.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 2));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_xj.bean.BaseSection");
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.HomeFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0<T> implements OnBannerListener<Object> {
        public OooOO0(List list) {
        }

        @Override // com.youth.banner.listener.OnBannerListener
        public final void OnBannerClick(Object obj, int i) {
            if (obj != null) {
                HomeEntity.V2SlideRows v2SlideRows = (HomeEntity.V2SlideRows) obj;
                HomeFragment homeFragment = HomeFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("SpId", v2SlideRows.getSpid()), C1976vs.OooO00o("Title", v2SlideRows.getTitle())};
                FragmentActivity activity = homeFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ChannelSectionMoreActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_xj.bean.HomeEntity.V2SlideRows");
        }
    }

    public static final /* synthetic */ XjFragmentHomeBinding OooOOo0(HomeFragment homeFragment) {
        return homeFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0o0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        XjFragmentHomeBinding OooO0oO = OooO0oO();
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Ooooooo(OooO0oO.OooO0O0);
        o00oO0o.Oooo00o();
        RecyclerView recyclerView = OooO0oO.OooO0OO;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo0(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(3), 0.0f, 0.0f, 0.0f));
        OooO0oO.OooO0o0.Oooo0(new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0o0.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0().OooooOo(new OooO0o());
        BLLinearLayout bLLinearLayout = OooO0oO().OooO0Oo;
        C1907tw.OooO0Oo(bLLinearLayout, "binding.search");
        C1768q.OooO0O0(bLLinearLayout, 0L, new OooO(), 1, null);
    }

    public final BaseSectionAdapter OooOo0() {
        return (BaseSectionAdapter) this.OooOO0.getValue();
    }

    public final void OooOo0O(List<HomeEntity.V2SlideRows> list) {
        if (OooOo0().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.banner_layout;
            RecyclerView recyclerView = OooO0oO().OooO0OO;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                Banner banner = (Banner) inflate.findViewById(R$id.banner);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (C1907tw.OooO00o(((HomeEntity.V2SlideRows) obj).getScene(), "special.detail")) {
                        arrayList.add(obj);
                    }
                }
                Banner addBannerLifecycleObserver = banner.setAdapter(new BannerPicAdapter(arrayList)).setOnBannerListener(new OooOO0(list)).addBannerLifecycleObserver(this);
                C1907tw.OooO0Oo(addBannerLifecycleObserver, "setAdapter(BannerPicAdap…server(this@HomeFragment)");
                addBannerLifecycleObserver.setIndicator(new CircleIndicator(banner.getContext()));
                BaseSectionAdapter OooOo0 = OooOo0();
                C1907tw.OooO0Oo(inflate, TtmlNode.TAG_HEAD);
                BaseQuickAdapter.OooO0o(OooOo0, inflate, 0, 0, 6, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }
}
