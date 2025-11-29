package com.cxw.hv_xj.p023ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_xj.adapter.HotSpotAdapter;
import com.cxw.hv_xj.bean.HotSpotEntity;
import com.cxw.hv_xj.bean.Vod;
import com.cxw.hv_xj.databinding.XjActivitySearchBinding;
import com.cxw.hv_xj.net.XjViewModel;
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
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;

/* renamed from: com.cxw.hv_xj.ui.activity.SearchActivity */
/* loaded from: classes5.dex */
public final class SearchActivity extends BaseActivity<XjViewModel, XjActivitySearchBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public int OooO0oo = 1;
    public String OooO = "";

    /* renamed from: com.cxw.hv_xj.ui.activity.SearchActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO0oo++;
            SearchActivity.this.OooO0o0().OooOOO0(SearchActivity.this.OooO0oo, SearchActivity.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.SearchActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends HotSpotEntity>> {

        /* renamed from: com.cxw.hv_xj.ui.activity.SearchActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2961OooO00o extends AbstractC1943uw implements AbstractC2015wv<HotSpotEntity, C2122zs> {
            public C2961OooO00o() {
                super(1);
            }

            public final void OooO0O0(HotSpotEntity hotSpotEntity) {
                C1907tw.OooO0o0(hotSpotEntity, "h");
                SmartRefreshLayout smartRefreshLayout = SearchActivity.OooOO0O(SearchActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    SearchActivity.this.OooOOo0().OoooOoo(hotSpotEntity.getVodrows());
                } else if (hotSpotEntity.getVodrows().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    SearchActivity.this.OooOOo0().OooO0Oo(hotSpotEntity.getVodrows());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(HotSpotEntity hotSpotEntity) {
                OooO0O0(hotSpotEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_xj.ui.activity.SearchActivity$OooO00o$OooO0O0 */
        /* loaded from: classes5.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                SearchActivity.OooOO0O(SearchActivity.this).OooO0o.OooOOo0();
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
        public final void onChanged(AbstractC1948v0<HotSpotEntity> v0Var) {
            SearchActivity searchActivity = SearchActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(searchActivity, v0Var, new C2961OooO00o(), new OooO0O0(), null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.SearchActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ XjActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(XjActivitySearchBinding xjActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = xjActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            SearchActivity searchActivity = this.OooO0o0;
            EditText editText = this.OooO0Oo.OooO0oO;
            C1907tw.OooO0Oo(editText, "wd");
            searchActivity.OooO = editText.getText().toString();
            this.OooO0Oo.OooO0o.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.SearchActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                Vod vod = (Vod) item;
                SearchActivity searchActivity = SearchActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VodId", vod.getVodid()), C1976vs.OooO00o("Pic", vod.getCoverpic())};
                Intent intent = new Intent(searchActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                searchActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_xj.bean.Vod");
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.SearchActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO0oo = 1;
            SearchActivity.this.OooO0o0().OooOOO0(SearchActivity.this.OooO0oo, SearchActivity.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.SearchActivity$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<HotSpotAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HotSpotAdapter invoke() {
            return new HotSpotAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ XjActivitySearchBinding OooOO0O(SearchActivity searchActivity) {
        return searchActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0o().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        XjActivitySearchBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(textView, "search");
        C1768q.OooO0O0(textView, 0L, new OooO0O0(OooO0Oo, this), 1, null);
        OooOOo0().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        XjActivitySearchBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOo0(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_xj.ui.activity.SearchActivity$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) % 2 != 0) {
                    rect.left = C1257bp.OooO0O0(3);
                } else {
                    rect.right = C1257bp.OooO0O0(3);
                }
            }
        });
        OooO0Oo.OooO0o.Oooo0(new OooO0o());
        OooO0Oo.OooO0o.Oooo00o(new OooO());
    }

    public final HotSpotAdapter OooOOo0() {
        return (HotSpotAdapter) this.OooO0oO.getValue();
    }
}
