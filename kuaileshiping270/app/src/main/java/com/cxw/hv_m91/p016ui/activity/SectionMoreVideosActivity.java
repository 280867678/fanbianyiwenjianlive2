package com.cxw.hv_m91.p016ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.versionedparcelable.ParcelUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BaseTitleRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_m91.adapter.VideosAdapter;
import com.cxw.hv_m91.net.M91ViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1311d5;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1808r4;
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
import java.util.List;

/* renamed from: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity */
/* loaded from: classes4.dex */
public final class SectionMoreVideosActivity extends BaseActivity<M91ViewModel, BaseTitleRvLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOOO0.OooO0Oo);
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO0OO());
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooO0O0());
    public String OooOO0 = "";

    /* renamed from: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements oOO {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                C1311d5 d5Var = (C1311d5) item;
                if (SectionMoreVideosActivity.this.OooOOo0()) {
                    SectionMoreVideosActivity sectionMoreVideosActivity = SectionMoreVideosActivity.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("SnsId", d5Var.OooO0O0())};
                    Intent intent = new Intent(sectionMoreVideosActivity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    sectionMoreVideosActivity.startActivity(intent);
                    return;
                }
                SectionMoreVideosActivity sectionMoreVideosActivity2 = SectionMoreVideosActivity.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("SnsId", d5Var.OooO0O0()), C1976vs.OooO00o("SnsPic", d5Var.OooO00o())};
                Intent intent2 = new Intent(sectionMoreVideosActivity2, PlayShortVideoActivity.class);
                C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 2));
                sectionMoreVideosActivity2.startActivity(intent2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.VideosEntity");
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends C1808r4>> {

        /* renamed from: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2893OooO00o extends AbstractC1943uw implements AbstractC2015wv<C1808r4, C2122zs> {
            public C2893OooO00o() {
                super(1);
            }

            public final void OooO0O0(C1808r4 r4Var) {
                C1907tw.OooO0o0(r4Var, ParcelUtils.INNER_BUNDLE_KEY);
                SectionMoreVideosActivity.this.OooOO0 = r4Var.OooO00o();
                SmartRefreshLayout smartRefreshLayout = SectionMoreVideosActivity.OooOO0O(SectionMoreVideosActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideosAdapter OooOOoo = SectionMoreVideosActivity.this.OooOOoo();
                    List<C1311d5> OooO0O0 = r4Var.OooO0O0();
                    ArrayList arrayList = new ArrayList();
                    for (T t : OooO0O0) {
                        String OooO0O02 = ((C1311d5) t).OooO0O0();
                        if (!(OooO0O02 == null || OooO0O02.length() == 0)) {
                            arrayList.add(t);
                        }
                    }
                    OooOOoo.OoooOoo(arrayList);
                } else if (r4Var.OooO0O0().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VideosAdapter OooOOoo2 = SectionMoreVideosActivity.this.OooOOoo();
                    List<C1311d5> OooO0O03 = r4Var.OooO0O0();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : OooO0O03) {
                        String OooO0O04 = ((C1311d5) t2).OooO0O0();
                        if (!(OooO0O04 == null || OooO0O04.length() == 0)) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOOoo2.OooO0Oo(arrayList2);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C1808r4 r4Var) {
                OooO0O0(r4Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<C1808r4> v0Var) {
            SectionMoreVideosActivity sectionMoreVideosActivity = SectionMoreVideosActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(sectionMoreVideosActivity, v0Var, new C2893OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<Boolean> {
        public OooO0O0() {
            super(0);
        }

        public final boolean OooO0O0() {
            Boolean bool = (Boolean) C2048xr.OooO0O0(SectionMoreVideosActivity.this.getIntent(), "Film", null, 2, null);
            if (bool != null) {
                return bool.booleanValue();
            }
            return true;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(OooO0O0());
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(SectionMoreVideosActivity.this.getIntent(), "Cursor", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            SectionMoreVideosActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements AbstractC1404fr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            M91ViewModel.Oooo0(SectionMoreVideosActivity.this.OooO0o0(), SectionMoreVideosActivity.this.OooOOo().length() > 0 ? SectionMoreVideosActivity.this.OooOOo() : null, null, SectionMoreVideosActivity.this.OooOOo0(), 2, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O implements AbstractC1332dr {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SectionMoreVideosActivity.this.OooO0o0().Oooo00o(SectionMoreVideosActivity.this.OooOOo().length() > 0 ? SectionMoreVideosActivity.this.OooOOo() : null, SectionMoreVideosActivity.this.OooOO0, SectionMoreVideosActivity.this.OooOOo0());
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooOOO0 OooO0Oo = new OooOOO0();

        public OooOOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(SectionMoreVideosActivity sectionMoreVideosActivity) {
        return sectionMoreVideosActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0OO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o.OooOO0();
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0o(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOoo().OooooOo(new OooO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "Name", null, 2, null));
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOoo(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_m91.ui.activity.SectionMoreVideosActivity$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) % 2 != 0) {
                    rect.left = C1257bp.OooO0O0(2);
                } else {
                    rect.right = C1257bp.OooO0O0(2);
                }
            }
        });
        OooO0Oo.OooO0o.Oooo0(new OooOO0());
        OooO0Oo.OooO0o.Oooo00o(new OooOO0O());
    }

    public final String OooOOo() {
        return (String) this.OooO0oo.getValue();
    }

    public final boolean OooOOo0() {
        return ((Boolean) this.OooO.getValue()).booleanValue();
    }

    public final VideosAdapter OooOOoo() {
        return (VideosAdapter) this.OooO0oO.getValue();
    }
}
