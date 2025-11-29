package com.cxw.hv_mhsp.p017ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mhsp.adapter.ColumnActorVodAdapter;
import com.cxw.hv_mhsp.bean.ColumnActorVodBean;
import com.cxw.hv_mhsp.bean.Video;
import com.cxw.hv_mhsp.databinding.MhspActivityNavClassifyBinding;
import com.cxw.hv_mhsp.net.MhSpViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1660n0;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.u50;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_mhsp.ui.activity.NavClassifyActivity */
/* loaded from: classes5.dex */
public final class NavClassifyActivity extends BaseActivity<MhSpViewModel, MhspActivityNavClassifyBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public int OooO = 1;

    /* renamed from: com.cxw.hv_mhsp.ui.activity.NavClassifyActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            NavClassifyActivity.this.OooO++;
            NavClassifyActivity.this.OooOOo0();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.activity.NavClassifyActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ColumnActorVodBean>> {

        /* renamed from: com.cxw.hv_mhsp.ui.activity.NavClassifyActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2907OooO00o extends AbstractC1943uw implements AbstractC2015wv<ColumnActorVodBean, C2122zs> {
            public C2907OooO00o() {
                super(1);
            }

            public final void OooO0O0(ColumnActorVodBean columnActorVodBean) {
                C1907tw.OooO0o0(columnActorVodBean, "d");
                SmartRefreshLayout smartRefreshLayout = NavClassifyActivity.OooOO0O(NavClassifyActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    NavClassifyActivity.this.OooOOOo().OoooOoo(columnActorVodBean);
                } else if (columnActorVodBean.isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    NavClassifyActivity.this.OooOOOo().OooO0Oo(columnActorVodBean);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ColumnActorVodBean columnActorVodBean) {
                OooO0O0(columnActorVodBean);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mhsp.ui.activity.NavClassifyActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<ColumnActorVodBean> v0Var) {
            NavClassifyActivity navClassifyActivity = NavClassifyActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(navClassifyActivity, v0Var, new C2907OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.activity.NavClassifyActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            NavClassifyActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.activity.NavClassifyActivity$OooO0OO */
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
                NavClassifyActivity navClassifyActivity = NavClassifyActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("vodId", Integer.valueOf(((Video) item).getVod_id()))};
                Intent intent = new Intent(navClassifyActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                navClassifyActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mhsp.bean.Video");
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.activity.NavClassifyActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            NavClassifyActivity.this.OooO = 1;
            NavClassifyActivity.this.OooOOo0();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.activity.NavClassifyActivity$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<ColumnActorVodAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ColumnActorVodAdapter invoke() {
            return new ColumnActorVodAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ MhspActivityNavClassifyBinding OooOO0O(NavClassifyActivity navClassifyActivity) {
        return navClassifyActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0Oo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        OooOOOo().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        MhspActivityNavClassifyBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(textView, "navName");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "NavName", null, 2, null));
        final RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOOo(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mhsp.ui.activity.NavClassifyActivity$initView$1$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                rect.top = C1448h.OooO0O0(RecyclerView.this, 8);
                if (childAdapterPosition % 2 == 0) {
                    rect.right = C1448h.OooO0O0(RecyclerView.this, 4);
                } else {
                    rect.left = C1448h.OooO0O0(RecyclerView.this, 4);
                }
            }
        });
        OooO0Oo.OooO0o.Oooo0(new OooO0o());
        OooO0Oo.OooO0o.Oooo00o(new OooO());
    }

    public final ColumnActorVodAdapter OooOOOo() {
        return (ColumnActorVodAdapter) this.OooO0oo.getValue();
    }

    public final void OooOOo0() {
        this.OooO0oO.clear();
        Map<String, Object> map = this.OooO0oO;
        int OooO0O02 = C2048xr.OooO0O0(getIntent(), "vodCid", null, 2, null);
        if (OooO0O02 == null) {
            OooO0O02 = 0;
        }
        map.put("vod_cid", OooO0O02);
        this.OooO0oO.put("pageNum", Integer.valueOf(this.OooO));
        this.OooO0oO.put("pageSize", 20);
        this.OooO0oO.put("sort", "vod_addtime");
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1660n0.OooO0O0(C1623m.OooO00o(this.OooO0oO)));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …m.toJson())\n            )");
        OooO0o0().OooOO0o(OooO0OO2);
    }
}
