package com.cxw.hv_mt.p020ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_mt.R$layout;
import com.cxw.hv_mt.adapter.OriginalAdapter;
import com.cxw.hv_mt.bean.CoverTitleEntity;
import com.cxw.hv_mt.bean.OriginalEntity;
import com.cxw.hv_mt.bean.OriginalSection;
import com.cxw.hv_mt.databinding.MtFragmentOriginalBinding;
import com.cxw.hv_mt.net.MtViewModel;
import com.cxw.hv_mt.p020ui.activity.PlayVideoActivity;
import com.cxw.hv_mt.p020ui.activity.SectionMoreActivity;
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
import com.google.android.exoplayer2.util.C1832rt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.cxw.hv_mt.ui.fragment.OriginalFragment */
/* loaded from: classes5.dex */
public final class OriginalFragment extends BaseFragment<MtViewModel, MtFragmentOriginalBinding> {
    public int OooOO0;
    public List<OriginalSection> OooO = new ArrayList();
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooO0OO());

    /* renamed from: com.cxw.hv_mt.ui.fragment.OriginalFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends OriginalEntity>> {

        /* renamed from: com.cxw.hv_mt.ui.fragment.OriginalFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2939OooO00o extends AbstractC1943uw implements AbstractC2015wv<OriginalEntity, C2122zs> {
            public C2939OooO00o() {
                super(1);
            }

            public final void OooO0O0(OriginalEntity originalEntity) {
                C1907tw.OooO0o0(originalEntity, "original");
                Iterator<T> it = originalEntity.getData().iterator();
                while (it.hasNext()) {
                    OriginalEntity.Data data = (OriginalEntity.Data) it.next();
                    OriginalFragment.this.OooO.add(new OriginalSection(data.getContentId(), data.getContentName(), data.getHeadImg(), data.getInfo(), 0, null, null, 112, null));
                    for (CoverTitleEntity coverTitleEntity : data.getVideoList()) {
                        it = it;
                        OriginalFragment.this.OooO.add(new OriginalSection(0, null, null, null, coverTitleEntity.getVideoId(), coverTitleEntity.getTitle(), null, 79, null));
                    }
                }
                SmartRefreshLayout smartRefreshLayout = OriginalFragment.OooOOo0(OriginalFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    OriginalFragment.this.OooOo0O().OoooOoo(OriginalFragment.this.OooO);
                } else if (originalEntity.getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    OriginalFragment.this.OooOo0O().OooO0Oo(OriginalFragment.this.OooO);
                }
                OriginalFragment.this.OooOO0 = ((OriginalEntity.Data) C1832rt.OooOOo0(originalEntity.getData())).getContentId();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(OriginalEntity originalEntity) {
                OooO0O0(originalEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mt.ui.fragment.OriginalFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<OriginalEntity> v0Var) {
            OriginalFragment originalFragment = OriginalFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(originalFragment, v0Var, new C2939OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.OriginalFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            OriginalFragment.this.OooO().OooO0oo(OriginalFragment.this.OooOO0, 30);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.OriginalFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<OriginalAdapter> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final OriginalAdapter invoke() {
            return new OriginalAdapter(R$layout.mt_item_original_section_title_layout, R$layout.mt_item_base_section_content_layout, OriginalFragment.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.OriginalFragment$OooO0o */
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
                OriginalSection originalSection = (OriginalSection) item;
                if (originalSection.isHeader()) {
                    OriginalFragment originalFragment = OriginalFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("contentId", Integer.valueOf(originalSection.getContentId())), C1976vs.OooO00o("name", originalSection.getContentName())};
                    FragmentActivity activity = originalFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, SectionMoreActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                OriginalFragment originalFragment2 = OriginalFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VideoId", Integer.valueOf(originalSection.getVideoId()))};
                FragmentActivity activity2 = originalFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mt.bean.OriginalSection");
        }
    }

    public static final /* synthetic */ MtFragmentOriginalBinding OooOOo0(OriginalFragment originalFragment) {
        return originalFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        MtFragmentOriginalBinding OooO0oO = OooO0oO();
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Ooooooo(OooO0oO.OooO0Oo);
        o00oO0o.Oooo00o();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo0O(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(2), 0.0f, 0.0f, 0.0f));
        OooO0oO.OooO0OO.Oooo0(new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooO0o());
    }

    public final OriginalAdapter OooOo0O() {
        return (OriginalAdapter) this.OooOO0O.getValue();
    }
}
