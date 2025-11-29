package com.cxw.hv_m91.p016ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_m91.adapter.FlexBoxAdapter;
import com.cxw.hv_m91.adapter.LabelsAdapter;
import com.cxw.hv_m91.databinding.M91ActivityLabelsBinding;
import com.cxw.hv_m91.net.M91ViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2062y4;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.flexbox.FlexboxLayoutManager;
import java.util.Arrays;

/* renamed from: com.cxw.hv_m91.ui.activity.LabelsActivity */
/* loaded from: classes4.dex */
public final class LabelsActivity extends BaseActivity<M91ViewModel, M91ActivityLabelsBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_m91.ui.activity.LabelsActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<FlexBoxAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final FlexBoxAdapter invoke() {
            return new FlexBoxAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.LabelsActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends C2062y4>> {

        /* renamed from: com.cxw.hv_m91.ui.activity.LabelsActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2887OooO00o extends AbstractC1943uw implements AbstractC2015wv<C2062y4, C2122zs> {
            public C2887OooO00o() {
                super(1);
            }

            public final void OooO0O0(C2062y4 y4Var) {
                C1907tw.OooO0o0(y4Var, "l");
                LabelsActivity.this.OooOOO().OoooOoo(y4Var.OooO00o());
                LabelsActivity.this.OooOOO0().OoooOoo(y4Var.OooO0O0());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C2062y4 y4Var) {
                OooO0O0(y4Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.activity.LabelsActivity$OooO00o$OooO0O0 */
        /* loaded from: classes4.dex */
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
        public final void onChanged(AbstractC1948v0<C2062y4> v0Var) {
            LabelsActivity labelsActivity = LabelsActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(labelsActivity, v0Var, new C2887OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.LabelsActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            LabelsActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.LabelsActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                C2062y4.OooO00o oooO00o = (C2062y4.OooO00o) item;
                LabelsActivity labelsActivity = LabelsActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("LabelId", oooO00o.OooO0O0()), C1976vs.OooO00o("Name", oooO00o.OooO0OO())};
                Intent intent = new Intent(labelsActivity, LabelByIdVideosActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                labelsActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.LabelsEntity.HighlightLabel");
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.LabelsActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                C2062y4.OooO0O0 oooO0O0 = (C2062y4.OooO0O0) item;
                LabelsActivity labelsActivity = LabelsActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("LabelId", oooO0O0.OooO00o()), C1976vs.OooO00o("Name", oooO0O0.OooO0O0())};
                Intent intent = new Intent(labelsActivity, LabelByIdVideosActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                labelsActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.LabelsEntity.Label");
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.LabelsActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<LabelsAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final LabelsAdapter invoke() {
            return new LabelsAdapter(0, 1, null);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooOoo0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        OooOOO().OooooOo(new OooO0OO());
        OooOOO0().OooooOo(new OooO0o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        M91ActivityLabelsBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "topicRv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 3), OooOOO(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_m91.ui.activity.LabelsActivity$initView$$inlined$with$lambda$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                int childAdapterPosition = recyclerView2.getChildAdapterPosition(view) % 3;
                if (childAdapterPosition == 0) {
                    rect.left = C1448h.OooO00o(LabelsActivity.this, 2);
                } else if (childAdapterPosition == 2) {
                    rect.right = C1448h.OooO00o(LabelsActivity.this, 2);
                } else if (childAdapterPosition == 1) {
                    rect.left = C1448h.OooO00o(LabelsActivity.this, 2);
                    rect.right = C1448h.OooO00o(LabelsActivity.this, 2);
                }
                rect.top = C1448h.OooO00o(LabelsActivity.this, 2);
            }
        });
        RecyclerView recyclerView2 = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView2, "labelRv");
        FlexboxLayoutManager labelsActivity$initView$$inlined$with$lambda$2 = new FlexboxLayoutManager(this) { // from class: com.cxw.hv_m91.ui.activity.LabelsActivity$initView$$inlined$with$lambda$2
            @Override // com.google.android.flexbox.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        labelsActivity$initView$$inlined$with$lambda$2.setFlexDirection(0);
        labelsActivity$initView$$inlined$with$lambda$2.setFlexWrap(1);
        labelsActivity$initView$$inlined$with$lambda$2.setJustifyContent(0);
        C2122zs zsVar = C2122zs.OooO00o;
        CustomViewExtKt.OooO0Oo(recyclerView2, labelsActivity$initView$$inlined$with$lambda$2, OooOOO0(), false, 4, null);
    }

    public final LabelsAdapter OooOOO() {
        return (LabelsAdapter) this.OooO0oO.getValue();
    }

    public final FlexBoxAdapter OooOOO0() {
        return (FlexBoxAdapter) this.OooO0oo.getValue();
    }
}
