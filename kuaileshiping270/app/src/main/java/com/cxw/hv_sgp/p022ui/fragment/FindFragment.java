package com.cxw.hv_sgp.p022ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_sgp.adapter.FindAdapter;
import com.cxw.hv_sgp.bean.FindEntity;
import com.cxw.hv_sgp.bean.FindSection;
import com.cxw.hv_sgp.net.SgpViewModel;
import com.cxw.hv_sgp.p022ui.activity.ArticleActivity;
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
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.cxw.hv_sgp.ui.fragment.FindFragment */
/* loaded from: classes5.dex */
public final class FindFragment extends BaseFragment<SgpViewModel, BaseRefreshRvLayoutBinding> {
    public final ArrayList<FindSection> OooO = new ArrayList<>();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO0OO.OooO0Oo);

    /* renamed from: com.cxw.hv_sgp.ui.fragment.FindFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends FindEntity>> {

        /* renamed from: com.cxw.hv_sgp.ui.fragment.FindFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2955OooO00o extends AbstractC1943uw implements AbstractC2015wv<FindEntity, C2122zs> {
            public C2955OooO00o() {
                super(1);
            }

            public final void OooO0O0(FindEntity findEntity) {
                C1907tw.OooO0o0(findEntity, "f");
                FindFragment.OooOOo0(FindFragment.this).OooO0OO.OooOOo0();
                FindFragment.this.OooO.add(new FindSection("本周推荐", null, null, 0, 14, null));
                for (FindEntity.Recommend recommend : findEntity.getRecommend()) {
                    FindFragment.this.OooO.add(new FindSection(null, recommend.getTitle(), recommend.getImg_url(), recommend.getLibrary_id(), 1, null));
                }
                FindFragment.this.OooO.add(new FindSection("最新热门", null, null, 0, 14, null));
                for (FindEntity.NewHot.Data data : findEntity.getNewHot().getData()) {
                    FindFragment.this.OooO.add(new FindSection(null, data.getTitle(), data.getImg_url(), data.getId(), 1, null));
                }
                FindFragment.this.OooOo00().OoooOoo(FindFragment.this.OooO);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(FindEntity findEntity) {
                OooO0O0(findEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_sgp.ui.fragment.FindFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<FindEntity> v0Var) {
            FindFragment findFragment = FindFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(findFragment, v0Var, new C2955OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.FindFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            FindFragment.this.OooO().OooOOOo();
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.FindFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<FindAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final FindAdapter invoke() {
            return new FindAdapter(0, 0, null, 7, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.FindFragment$OooO0o */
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
                FindSection findSection = (FindSection) item;
                if (!findSection.isHeader()) {
                    FindFragment findFragment = FindFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("Id", Integer.valueOf(findSection.getId())), C1976vs.OooO00o("LType", 1)};
                    FragmentActivity activity = findFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, ArticleActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_sgp.bean.FindSection");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(FindFragment findFragment) {
        return findFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0o0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo00(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(2), C1257bp.OooO0O0(2), 0.0f, 0.0f));
        OooO0oO.OooO0OO.OooOooO(false);
        OooO0oO.OooO0OO.Oooo0(new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo00().OooooOo(new OooO0o());
    }

    public final FindAdapter OooOo00() {
        return (FindAdapter) this.OooOO0.getValue();
    }
}
