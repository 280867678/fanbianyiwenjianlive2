package com.cxw.hv_mmmh.p018ui.fragment;

import android.content.Intent;
import android.graphics.Color;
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
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;
import com.cxw.hv_mmmh.adapter.NovelSectionAdapter;
import com.cxw.hv_mmmh.bean.Novel;
import com.cxw.hv_mmmh.bean.NovelEntity;
import com.cxw.hv_mmmh.bean.NovelSection;
import com.cxw.hv_mmmh.net.MmMhViewModel;
import com.cxw.hv_mmmh.p018ui.activity.BaseClassifyActivity;
import com.cxw.hv_mmmh.p018ui.activity.ReadNovelActivity;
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
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.cxw.hv_mmmh.ui.fragment.NovelFragment */
/* loaded from: classes5.dex */
public final class NovelFragment extends BaseFragment<MmMhViewModel, BaseRefreshRvLayoutBinding> {
    public final ArrayList<NovelSection> OooO = new ArrayList<>();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooOO0());

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.NovelFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements AbstractC1404fr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            NovelFragment.this.OooO.clear();
            NovelFragment.this.OooO().OooOOo0();
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.NovelFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            NovelFragment novelFragment = NovelFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("ClassifyId", 3), C1976vs.OooO00o("paramIndex", 0), C1976vs.OooO00o("ClassifyName", "最新小说")};
            FragmentActivity activity = novelFragment.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, BaseClassifyActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.NovelFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            NovelFragment novelFragment = NovelFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("ClassifyId", 3), C1976vs.OooO00o("paramIndex", 2), C1976vs.OooO00o("ClassifyName", "推荐小说")};
            FragmentActivity activity = novelFragment.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, BaseClassifyActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.NovelFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            NovelFragment novelFragment = NovelFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("ClassifyId", 3), C1976vs.OooO00o("paramIndex", 1), C1976vs.OooO00o("ClassifyName", "小说排行")};
            FragmentActivity activity = novelFragment.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, BaseClassifyActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.NovelFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o<T> implements Observer<AbstractC1948v0<? extends NovelEntity>> {

        /* renamed from: com.cxw.hv_mmmh.ui.fragment.NovelFragment$OooO0o$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<NovelEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(NovelEntity novelEntity) {
                C1907tw.OooO0o0(novelEntity, GoogleApiAvailabilityLight.TRACKING_SOURCE_NOTIFICATION);
                NovelFragment.this.OooO.clear();
                NovelFragment.this.OooOo0();
                NovelFragment.OooOOo(NovelFragment.this).OooO0OO.OooOOo0();
                NovelFragment.this.OooO.add(new NovelSection("最新小说", null, null, null, 14, null));
                for (Novel novel : novelEntity.getSuccess().getNew().getData()) {
                    NovelFragment.this.OooO.add(new NovelSection(null, novel.getTitle(), novel.getDesc(), novel.getFilepath(), 1, null));
                }
                NovelFragment.this.OooO.add(new NovelSection("迷妹推荐", null, null, null, 14, null));
                for (Novel novel2 : novelEntity.getSuccess().getRecommend().getData()) {
                    NovelFragment.this.OooO.add(new NovelSection(null, novel2.getTitle(), novel2.getDesc(), novel2.getFilepath(), 1, null));
                }
                for (NovelEntity.Success.Category category : novelEntity.getSuccess().getCategory()) {
                    NovelFragment.this.OooO.add(new NovelSection(category.getInfo().getName(), null, null, null, 14, null));
                    for (Novel novel3 : category.getData()) {
                        NovelFragment.this.OooO.add(new NovelSection(null, novel3.getTitle(), novel3.getDesc(), novel3.getFilepath(), 1, null));
                    }
                }
                NovelFragment.this.OooO.add(new NovelSection("今日人气榜", null, null, null, 14, null));
                for (Novel novel4 : novelEntity.getSuccess().getRanking().getData()) {
                    NovelFragment.this.OooO.add(new NovelSection(null, novel4.getTitle(), novel4.getDesc(), novel4.getFilepath(), 1, null));
                }
                NovelFragment.this.OooOo0O().OoooOoo(NovelFragment.this.OooO);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(NovelEntity novelEntity) {
                OooO0O0(novelEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mmmh.ui.fragment.NovelFragment$OooO0o$OooO0O0 */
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

        public OooO0o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<NovelEntity> v0Var) {
            NovelFragment novelFragment = NovelFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(novelFragment, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.NovelFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<NovelSectionAdapter> {
        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final NovelSectionAdapter invoke() {
            return new NovelSectionAdapter(R$layout.mmmh_item_base_section_title_layout, R$layout.mmmh_item_novel_section_content_layout, NovelFragment.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.NovelFragment$OooOO0O */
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
                NovelSection novelSection = (NovelSection) item;
                if (!novelSection.isHeader()) {
                    NovelFragment novelFragment = NovelFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("Filepath", novelSection.getFilepath())};
                    FragmentActivity activity = novelFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, ReadNovelActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmmh.bean.NovelSection");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo(NovelFragment novelFragment) {
        return novelFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOo0o().observe(this, new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        OooO0oO.OooO0OO.setBackgroundColor(Color.parseColor("#ffffff"));
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo0O(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(2), 0.0f, 0.0f, 0.0f));
        OooO0oO.OooO0OO.Oooo0(new OooO());
        OooOo0O().OoooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOO0O());
    }

    public final void OooOo0() {
        if (OooOo0O().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.mmmh_comic_header_layout;
            RecyclerView recyclerView = OooO0oO().OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                NovelSectionAdapter OooOo0O = OooOo0O();
                C1907tw.OooO0Oo(inflate, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                BaseQuickAdapter.OoooOoO(OooOo0O, inflate, 0, 0, 6, null);
                View findViewById = inflate.findViewById(R$id.newest);
                C1907tw.OooO0Oo(findViewById, "header.findViewById<TextView>(R.id.newest)");
                C1768q.OooO0O0(findViewById, 0L, new OooO00o(), 1, null);
                View findViewById2 = inflate.findViewById(R$id.rec);
                C1907tw.OooO0Oo(findViewById2, "header.findViewById<TextView>(R.id.rec)");
                C1768q.OooO0O0(findViewById2, 0L, new OooO0O0(), 1, null);
                View findViewById3 = inflate.findViewById(R$id.rank);
                C1907tw.OooO0Oo(findViewById3, "header.findViewById<TextView>(R.id.rank)");
                C1768q.OooO0O0(findViewById3, 0L, new OooO0OO(), 1, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    public final NovelSectionAdapter OooOo0O() {
        return (NovelSectionAdapter) this.OooOO0.getValue();
    }
}
