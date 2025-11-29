package com.cxw.hv_m91.p016ui.activity;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.versionedparcelable.ParcelUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_m91.adapter.VideosAdapter;
import com.cxw.hv_m91.databinding.M91ActivitySearchBinding;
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

/* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity */
/* loaded from: classes4.dex */
public final class SearchActivity extends BaseActivity<M91ViewModel, M91ActivitySearchBinding> {
    public boolean OooO;
    public String OooO0oO = "";
    public String OooO0oo = "";
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooOOO.OooO0Oo);

    /* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ M91ActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(M91ActivitySearchBinding m91ActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = m91ActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            boolean z = true;
            this.OooO0o0.OooO = true;
            this.OooO0Oo.OooO0O0.setTextColor(Color.parseColor("#FABBCB"));
            this.OooO0Oo.OooO.setTextColor(Color.parseColor("#707070"));
            if (this.OooO0o0.OooO0oo.length() != 0) {
                z = false;
            }
            if (!z) {
                SearchActivity.OooOO0O(this.OooO0o0).OooO0oo.OooOO0();
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends C1808r4>> {

        /* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2892OooO00o extends AbstractC1943uw implements AbstractC2015wv<C1808r4, C2122zs> {
            public C2892OooO00o() {
                super(1);
            }

            public final void OooO0O0(C1808r4 r4Var) {
                C1907tw.OooO0o0(r4Var, ParcelUtils.INNER_BUNDLE_KEY);
                LinearLayout linearLayout = SearchActivity.OooOO0O(SearchActivity.this).OooOO0;
                C1907tw.OooO0Oo(linearLayout, "binding.tab");
                C1768q.OooO0oo(linearLayout);
                SmartRefreshLayout smartRefreshLayout = SearchActivity.OooOO0O(SearchActivity.this).OooO0oo;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideosAdapter OooOOo = SearchActivity.this.OooOOo();
                    List<C1311d5> OooO0O0 = r4Var.OooO0O0();
                    ArrayList arrayList = new ArrayList();
                    for (T t : OooO0O0) {
                        String OooO0O02 = ((C1311d5) t).OooO0O0();
                        if (!(OooO0O02 == null || OooO0O02.length() == 0)) {
                            arrayList.add(t);
                        }
                    }
                    OooOOo.OoooOoo(arrayList);
                } else if (r4Var.OooO0O0().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VideosAdapter OooOOo2 = SearchActivity.this.OooOOo();
                    List<C1311d5> OooO0O03 = r4Var.OooO0O0();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : OooO0O03) {
                        String OooO0O04 = ((C1311d5) t2).OooO0O0();
                        if (!(OooO0O04 == null || OooO0O04.length() == 0)) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOOo2.OooO0Oo(arrayList2);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C1808r4 r4Var) {
                OooO0O0(r4Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity$OooO00o$OooO0O0 */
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
            SearchActivity searchActivity = SearchActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(searchActivity, v0Var, new C2892OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ M91ActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(M91ActivitySearchBinding m91ActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = m91ActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            SearchActivity searchActivity = this.OooO0o0;
            EditText editText = this.OooO0Oo.OooO0o0;
            C1907tw.OooO0Oo(editText, "keyWord");
            searchActivity.OooO0oo = editText.getText().toString();
            SearchActivity.OooOO0O(this.OooO0o0).OooO0oo.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            SearchActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ M91ActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(M91ActivitySearchBinding m91ActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = m91ActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            boolean z = false;
            this.OooO0o0.OooO = false;
            this.OooO0Oo.OooO.setTextColor(Color.parseColor("#FABBCB"));
            this.OooO0Oo.OooO0O0.setTextColor(Color.parseColor("#707070"));
            if (this.OooO0o0.OooO0oo.length() == 0) {
                z = true;
            }
            if (!z) {
                SearchActivity.OooOO0O(this.OooO0o0).OooO0oo.OooOO0();
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                C1311d5 d5Var = (C1311d5) item;
                if (SearchActivity.this.OooO) {
                    SearchActivity searchActivity = SearchActivity.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("SnsId", d5Var.OooO0O0())};
                    Intent intent = new Intent(searchActivity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    searchActivity.startActivity(intent);
                    return;
                }
                SearchActivity searchActivity2 = SearchActivity.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("SnsId", d5Var.OooO0O0()), C1976vs.OooO00o("SnsPic", d5Var.OooO00o())};
                Intent intent2 = new Intent(searchActivity2, PlayShortVideoActivity.class);
                C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 2));
                searchActivity2.startActivity(intent2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.VideosEntity");
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O implements AbstractC1404fr {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            M91ViewModel.Oooo00O(SearchActivity.this.OooO0o0(), SearchActivity.this.OooO0oo, null, SearchActivity.this.OooO, 2, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity$OooOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOO extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooOOO OooO0Oo = new OooOOO();

        public OooOOO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.SearchActivity$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 implements AbstractC1332dr {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO0o0().Oooo000(SearchActivity.this.OooO0oo, SearchActivity.this.OooO0oO, SearchActivity.this.OooO);
        }
    }

    public static final /* synthetic */ M91ActivitySearchBinding OooOO0O(SearchActivity searchActivity) {
        return searchActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0OO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOo().OooooOo(new OooOO0());
        M91ActivitySearchBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "search");
        C1768q.OooO0O0(textView, 0L, new OooO0O0(OooO0Oo, this), 1, null);
        ImageView imageView = OooO0Oo.OooO0OO;
        C1907tw.OooO0Oo(imageView, "back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
        TextView textView2 = OooO0Oo.OooO;
        C1907tw.OooO0Oo(textView2, "sv");
        C1768q.OooO00o(textView2, 0L, new OooO0o(OooO0Oo, this));
        TextView textView3 = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(textView3, "av");
        C1768q.OooO00o(textView3, 0L, new OooO(OooO0Oo, this));
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        M91ActivitySearchBinding OooO0Oo = OooO0Oo();
        Boolean bool = (Boolean) C2048xr.OooO0O0(getIntent(), "Film", null, 2, null);
        this.OooO = bool != null ? bool.booleanValue() : false;
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0Oo);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        OooO0Oo.OooO0O0.setTextColor(Color.parseColor("#FABBCB"));
        OooO0Oo.OooO.setTextColor(Color.parseColor("#707070"));
        RecyclerView recyclerView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOo(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_m91.ui.activity.SearchActivity$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) % 2 == 0) {
                    rect.right = C1257bp.OooO0O0(2);
                } else {
                    rect.left = C1257bp.OooO0O0(2);
                }
            }
        });
        OooO0Oo.OooO0oo.Oooo0(new OooOO0O());
        OooO0Oo.OooO0oo.Oooo00o(new OooOOO0());
    }

    public final VideosAdapter OooOOo() {
        return (VideosAdapter) this.OooOO0.getValue();
    }
}
