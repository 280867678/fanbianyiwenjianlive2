package com.cxw.hv_mmmh.p018ui.fragment;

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
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;
import com.cxw.hv_mmmh.adapter.ComicSectionAdapter;
import com.cxw.hv_mmmh.bean.Comic;
import com.cxw.hv_mmmh.bean.ComicEntity;
import com.cxw.hv_mmmh.bean.ComicSection;
import com.cxw.hv_mmmh.databinding.MmmhFragmentComicChildBinding;
import com.cxw.hv_mmmh.net.MmMhViewModel;
import com.cxw.hv_mmmh.p018ui.activity.BaseClassifyActivity;
import com.cxw.hv_mmmh.p018ui.activity.ReadComicActivity;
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
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicChildFragment */
/* loaded from: classes5.dex */
public final class ComicChildFragment extends BaseFragment<MmMhViewModel, MmmhFragmentComicChildBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public int OooOO0;
    public Integer[] OooO = {null, 4, 1, 3, 6, 5, 2};
    public final ArrayList<ComicSection> OooOO0O = new ArrayList<>();
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(new OooOO0O());

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicChildFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO<T> implements Observer<AbstractC1948v0<? extends ComicEntity>> {

        /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicChildFragment$OooO$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ComicEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ComicEntity comicEntity) {
                C1907tw.OooO0o0(comicEntity, "c");
                ComicChildFragment.this.OooOo0o();
                ComicChildFragment.OooOOo(ComicChildFragment.this).OooO0OO.OooOOo0();
                ComicChildFragment.this.OooOO0O.clear();
                ComicChildFragment.this.OooOO0O.add(new ComicSection("最新漫画", 0, null, null, 0, 0, null, 126, null));
                for (Comic comic : comicEntity.getSuccess().getNew().getData()) {
                    ArrayList arrayList = ComicChildFragment.this.OooOO0O;
                    int id = comic.getId();
                    String name = comic.getName();
                    String series_stamp = comic.getSeries_stamp();
                    arrayList.add(new ComicSection(null, id, name, series_stamp, comic.getPages(), comic.getMax_chapter(), "https://d.aisxdz.cn" + comic.getCover_path(), 1, null));
                }
                int i = ComicChildFragment.this.OooOO0;
                if (i == 0) {
                    Iterator<T> it = comicEntity.getSuccess().getType().iterator();
                    while (it.hasNext()) {
                        ComicEntity.Success.Base base = (ComicEntity.Success.Base) it.next();
                        it = it;
                        ComicChildFragment.this.OooOO0O.add(new ComicSection(base.getInfo().getName(), 0, null, null, 0, 0, null, 126, null));
                        Iterator<T> it2 = base.getData().iterator();
                        while (it2.hasNext()) {
                            Comic comic2 = (Comic) it2.next();
                            ArrayList arrayList2 = ComicChildFragment.this.OooOO0O;
                            int id2 = comic2.getId();
                            String name2 = comic2.getName();
                            String series_stamp2 = comic2.getSeries_stamp();
                            it2 = it2;
                            arrayList2.add(new ComicSection(null, id2, name2, series_stamp2, comic2.getPages(), comic2.getMax_chapter(), "https://d.aisxdz.cn" + comic2.getCover_path(), 1, null));
                        }
                    }
                    ComicChildFragment.this.OooOO0O.add(new ComicSection("今日人气榜", 0, null, null, 0, 0, null, 126, null));
                    for (Comic comic3 : comicEntity.getSuccess().getRanking().getData()) {
                        ArrayList arrayList3 = ComicChildFragment.this.OooOO0O;
                        int id3 = comic3.getId();
                        String name3 = comic3.getName();
                        String series_stamp3 = comic3.getSeries_stamp();
                        arrayList3.add(new ComicSection(null, id3, name3, series_stamp3, comic3.getPages(), comic3.getMax_chapter(), "https://d.aisxdz.cn" + comic3.getCover_path(), 1, null));
                    }
                } else if (i != 1) {
                    ComicChildFragment.this.OooOO0O.add(new ComicSection("迷妹推荐", 0, null, null, 0, 0, null, 126, null));
                    for (Comic comic4 : comicEntity.getSuccess().getRecommend().getData()) {
                        ArrayList arrayList4 = ComicChildFragment.this.OooOO0O;
                        int id4 = comic4.getId();
                        String name4 = comic4.getName();
                        String series_stamp4 = comic4.getSeries_stamp();
                        arrayList4.add(new ComicSection(null, id4, name4, series_stamp4, comic4.getPages(), comic4.getMax_chapter(), "https://d.aisxdz.cn" + comic4.getCover_path(), 1, null));
                    }
                    Iterator<T> it3 = comicEntity.getSuccess().getCategory().iterator();
                    while (it3.hasNext()) {
                        ComicEntity.Success.Base base2 = (ComicEntity.Success.Base) it3.next();
                        if (!base2.getData().isEmpty()) {
                            ComicChildFragment.this.OooOO0O.add(new ComicSection(base2.getInfo().getName(), 0, null, null, 0, 0, null, 126, null));
                            for (Comic comic5 : base2.getData()) {
                                ArrayList arrayList5 = ComicChildFragment.this.OooOO0O;
                                int id5 = comic5.getId();
                                String name5 = comic5.getName();
                                String series_stamp5 = comic5.getSeries_stamp();
                                it3 = it3;
                                arrayList5.add(new ComicSection(null, id5, name5, series_stamp5, comic5.getPages(), comic5.getMax_chapter(), "https://d.aisxdz.cn" + comic5.getCover_path(), 1, null));
                            }
                        }
                        it3 = it3;
                    }
                } else {
                    ComicChildFragment.this.OooOO0O.add(new ComicSection("迷妹推荐", 0, null, null, 0, 0, null, 126, null));
                    Iterator<T> it4 = comicEntity.getSuccess().getRecommend().getData().iterator();
                    while (it4.hasNext()) {
                        Comic comic6 = (Comic) it4.next();
                        ArrayList arrayList6 = ComicChildFragment.this.OooOO0O;
                        int id6 = comic6.getId();
                        String name6 = comic6.getName();
                        String series_stamp6 = comic6.getSeries_stamp();
                        it4 = it4;
                        arrayList6.add(new ComicSection(null, id6, name6, series_stamp6, comic6.getPages(), comic6.getMax_chapter(), "https://d.aisxdz.cn" + comic6.getCover_path(), 1, null));
                    }
                    ComicChildFragment.this.OooOO0O.add(new ComicSection("连载韩漫", 0, null, null, 0, 0, null, 126, null));
                    Iterator<T> it5 = comicEntity.getSuccess().getKorea_serial().getData().iterator();
                    while (it5.hasNext()) {
                        Comic comic7 = (Comic) it5.next();
                        ArrayList arrayList7 = ComicChildFragment.this.OooOO0O;
                        int id7 = comic7.getId();
                        String name7 = comic7.getName();
                        String series_stamp7 = comic7.getSeries_stamp();
                        it5 = it5;
                        arrayList7.add(new ComicSection(null, id7, name7, series_stamp7, comic7.getPages(), comic7.getMax_chapter(), "https://d.aisxdz.cn" + comic7.getCover_path(), 1, null));
                    }
                    ComicChildFragment.this.OooOO0O.add(new ComicSection("完结韩漫", 0, null, null, 0, 0, null, 126, null));
                    Iterator<T> it6 = comicEntity.getSuccess().getKorea_end().getData().iterator();
                    while (it6.hasNext()) {
                        Comic comic8 = (Comic) it6.next();
                        ArrayList arrayList8 = ComicChildFragment.this.OooOO0O;
                        int id8 = comic8.getId();
                        String name8 = comic8.getName();
                        String series_stamp8 = comic8.getSeries_stamp();
                        it6 = it6;
                        arrayList8.add(new ComicSection(null, id8, name8, series_stamp8, comic8.getPages(), comic8.getMax_chapter(), "https://d.aisxdz.cn" + comic8.getCover_path(), 1, null));
                    }
                    ComicChildFragment.this.OooOO0O.add(new ComicSection("今日人气榜", 0, null, null, 0, 0, null, 126, null));
                    for (Comic comic9 : comicEntity.getSuccess().getRanking().getData()) {
                        ArrayList arrayList9 = ComicChildFragment.this.OooOO0O;
                        int id9 = comic9.getId();
                        String name9 = comic9.getName();
                        String series_stamp9 = comic9.getSeries_stamp();
                        arrayList9.add(new ComicSection(null, id9, name9, series_stamp9, comic9.getPages(), comic9.getMax_chapter(), "https://d.aisxdz.cn" + comic9.getCover_path(), 1, null));
                    }
                }
                ComicChildFragment.this.OooOo().OoooOoo(ComicChildFragment.this.OooOO0O);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ComicEntity comicEntity) {
                OooO0O0(comicEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicChildFragment$OooO$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<ComicEntity> v0Var) {
            ComicChildFragment comicChildFragment = ComicChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(comicChildFragment, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicChildFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final ComicChildFragment OooO00o(int i) {
            ComicChildFragment comicChildFragment = new ComicChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            comicChildFragment.setArguments(bundle);
            return comicChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicChildFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ComicChildFragment comicChildFragment = ComicChildFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("ClassifyId", 1), C1976vs.OooO00o("paramIndex", 0), C1976vs.OooO00o("ClassifyName", "最新上架")};
            FragmentActivity activity = comicChildFragment.getActivity();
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

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicChildFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ComicChildFragment comicChildFragment = ComicChildFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("ClassifyId", 1), C1976vs.OooO00o("paramIndex", 2), C1976vs.OooO00o("ClassifyName", "推荐漫画")};
            FragmentActivity activity = comicChildFragment.getActivity();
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

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicChildFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ComicChildFragment comicChildFragment = ComicChildFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("ClassifyId", 1), C1976vs.OooO00o("paramIndex", 1), C1976vs.OooO00o("ClassifyName", "漫画排行")};
            FragmentActivity activity = comicChildFragment.getActivity();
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

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicChildFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 implements AbstractC1404fr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ComicChildFragment.this.OooOO0O.clear();
            ComicChildFragment.this.OooO().OooOOO0(ComicChildFragment.this.OooO[ComicChildFragment.this.OooOO0]);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicChildFragment$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<ComicSectionAdapter> {
        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ComicSectionAdapter invoke() {
            return new ComicSectionAdapter(R$layout.mmmh_item_base_section_title_layout, R$layout.mmmh_item_base_section_content_layout, ComicChildFragment.this.OooOO0O);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.ComicChildFragment$OooOOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOOO0 implements oOO {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ComicSection comicSection = (ComicSection) item;
                if (!comicSection.isHeader()) {
                    ComicChildFragment comicChildFragment = ComicChildFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("ComicId", Integer.valueOf(comicSection.getId()))};
                    FragmentActivity activity = comicChildFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, ReadComicActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmmh.bean.ComicSection");
        }
    }

    public static final /* synthetic */ MmmhFragmentComicChildBinding OooOOo(ComicChildFragment comicChildFragment) {
        return comicChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0o().observe(this, new OooO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        MmmhFragmentComicChildBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(2), 0.0f, 0.0f, 0.0f));
        OooO0oO.OooO0OO.Oooo0(new OooOO0());
        OooOo().OoooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo().OooooOo(new OooOOO0());
    }

    public final ComicSectionAdapter OooOo() {
        return (ComicSectionAdapter) this.OooOO0o.getValue();
    }

    public final void OooOo0o() {
        if (OooOo().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.mmmh_comic_header_layout;
            RecyclerView recyclerView = OooO0oO().OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                ComicSectionAdapter OooOo = OooOo();
                C1907tw.OooO0Oo(inflate, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                BaseQuickAdapter.OoooOoO(OooOo, inflate, 0, 0, 6, null);
                View findViewById = inflate.findViewById(R$id.newest);
                C1907tw.OooO0Oo(findViewById, "header.findViewById<TextView>(R.id.newest)");
                C1768q.OooO0O0(findViewById, 0L, new OooO0O0(), 1, null);
                View findViewById2 = inflate.findViewById(R$id.rec);
                C1907tw.OooO0Oo(findViewById2, "header.findViewById<TextView>(R.id.rec)");
                C1768q.OooO0O0(findViewById2, 0L, new OooO0OO(), 1, null);
                View findViewById3 = inflate.findViewById(R$id.rank);
                C1907tw.OooO0Oo(findViewById3, "header.findViewById<TextView>(R.id.rank)");
                C1768q.OooO0O0(findViewById3, 0L, new OooO0o(), 1, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooOO0 = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
