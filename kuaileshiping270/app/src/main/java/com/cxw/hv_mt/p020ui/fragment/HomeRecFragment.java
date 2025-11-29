package com.cxw.hv_mt.p020ui.fragment;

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
import com.cxw.comment.databinding.BaseRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$layout;
import com.cxw.hv_mt.adapter.HomeRecAdapter;
import com.cxw.hv_mt.bean.CoverTitleEntity;
import com.cxw.hv_mt.bean.HomeRecSection;
import com.cxw.hv_mt.bean.PageEntity;
import com.cxw.hv_mt.net.MtViewModel;
import com.cxw.hv_mt.p020ui.activity.ChoicesTopicsActivity;
import com.cxw.hv_mt.p020ui.activity.PlayVideoActivity;
import com.cxw.hv_mt.p020ui.activity.PopularActressActivity;
import com.cxw.hv_mt.p020ui.activity.SectionMoreActivity;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_mt.ui.fragment.HomeRecFragment */
/* loaded from: classes5.dex */
public final class HomeRecFragment extends BaseFragment<MtViewModel, BaseRvLayoutBinding> {
    public static final OooO00o OooOO0O = new OooO00o(null);
    public List<HomeRecSection> OooO = new ArrayList();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooOO0());

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeRecFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO<T> implements Observer<AbstractC1948v0<? extends PageEntity>> {

        /* renamed from: com.cxw.hv_mt.ui.fragment.HomeRecFragment$OooO$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<PageEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(PageEntity pageEntity) {
                C1907tw.OooO0o0(pageEntity, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                HomeRecFragment.this.OooOo00();
                for (PageEntity.Data data : pageEntity.getList()) {
                    HomeRecFragment.this.OooO.add(new HomeRecSection(data.getStationId(), data.getStationName(), null, null, 0, 28, null));
                    List<CoverTitleEntity> slideVideoList = data.getSlideVideoList();
                    if (!(slideVideoList == null || slideVideoList.isEmpty())) {
                        for (CoverTitleEntity coverTitleEntity : data.getSlideVideoList()) {
                            HomeRecFragment.this.OooO.add(new HomeRecSection(0, null, coverTitleEntity.getCoverImg().get(0), coverTitleEntity.getTitle(), coverTitleEntity.getVideoId(), 3, null));
                        }
                    } else {
                        for (CoverTitleEntity coverTitleEntity2 : data.getVideoList()) {
                            HomeRecFragment.this.OooO.add(new HomeRecSection(0, null, coverTitleEntity2.getCoverImg().get(0), coverTitleEntity2.getTitle(), coverTitleEntity2.getVideoId(), 3, null));
                        }
                    }
                }
                HomeRecFragment.this.OooOo0().OoooOoo(HomeRecFragment.this.OooO);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PageEntity pageEntity) {
                OooO0O0(pageEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mt.ui.fragment.HomeRecFragment$OooO$OooO0O0 */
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

        public OooO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<PageEntity> v0Var) {
            HomeRecFragment homeRecFragment = HomeRecFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeRecFragment, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeRecFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final HomeRecFragment OooO00o(int i) {
            HomeRecFragment homeRecFragment = new HomeRecFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("NavId", i);
            C2122zs zsVar = C2122zs.OooO00o;
            homeRecFragment.setArguments(bundle);
            return homeRecFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeRecFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = HomeRecFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, ChoicesTopicsActivity.class);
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

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeRecFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1387f8.OooO0o("待开发", new Object[0]);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeRecFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = HomeRecFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, PopularActressActivity.class);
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

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeRecFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<HomeRecAdapter> {
        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HomeRecAdapter invoke() {
            return new HomeRecAdapter(R$layout.mt_item_rec_section_title_layout, R$layout.mt_item_base_section_content_layout, HomeRecFragment.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeRecFragment$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O implements oOO {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                HomeRecSection homeRecSection = (HomeRecSection) item;
                if (homeRecSection.isHeader()) {
                    HomeRecFragment homeRecFragment = HomeRecFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("contentId", Integer.valueOf(homeRecSection.getStationId())), C1976vs.OooO00o("name", homeRecSection.getStationName()), C1976vs.OooO00o("type", 1)};
                    FragmentActivity activity = homeRecFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, SectionMoreActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                HomeRecFragment homeRecFragment2 = HomeRecFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VideoId", Integer.valueOf(homeRecSection.getVideoId()))};
                FragmentActivity activity2 = homeRecFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mt.bean.HomeRecSection");
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOoo().observe(this, new OooO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        RecyclerView recyclerView = OooO0oO().OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo0(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(2), 0.0f, 0.0f, 0.0f));
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO().OooO0oO(6);
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0().OooooOo(new OooOO0O());
    }

    public final HomeRecAdapter OooOo0() {
        return (HomeRecAdapter) this.OooOO0.getValue();
    }

    public final void OooOo00() {
        if (OooOo0().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.mt_header_home_layout;
            RecyclerView recyclerView = OooO0oO().OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                View findViewById = inflate.findViewById(R$id.topic);
                C1907tw.OooO0Oo(findViewById, "head.findViewById<ImageView>(R.id.topic)");
                C1768q.OooO0O0(findViewById, 0L, new OooO0O0(), 1, null);
                View findViewById2 = inflate.findViewById(R$id.novel);
                C1907tw.OooO0Oo(findViewById2, "head.findViewById<ImageView>(R.id.novel)");
                C1768q.OooO0O0(findViewById2, 0L, OooO0OO.OooO0Oo, 1, null);
                View findViewById3 = inflate.findViewById(R$id.actor);
                C1907tw.OooO0Oo(findViewById3, "head.findViewById<ImageView>(R.id.actor)");
                C1768q.OooO0O0(findViewById3, 0L, new OooO0o(), 1, null);
                HomeRecAdapter OooOo0 = OooOo0();
                C1907tw.OooO0Oo(inflate, TtmlNode.TAG_HEAD);
                BaseQuickAdapter.OooO0o(OooOo0, inflate, 0, 0, 6, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getInt("NavId");
        }
    }
}
