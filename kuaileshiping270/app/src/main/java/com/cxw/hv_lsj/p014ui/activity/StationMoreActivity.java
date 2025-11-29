package com.cxw.hv_lsj.p014ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lsj.adapter.StationMoreAdapter;
import com.cxw.hv_lsj.bean.C1005T;
import com.cxw.hv_lsj.bean.StationMoreBean;
import com.cxw.hv_lsj.databinding.LsjActivityStationMoreBinding;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.source.dash.manifest.UrlTemplate;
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
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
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
import java.util.Arrays;

/* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity */
/* loaded from: classes4.dex */
public final class StationMoreActivity extends BaseActivity<LsjViewModel, LsjActivityStationMoreBinding> {
    public int OooOO0o;
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(new OooOO0O());
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooOOO());
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooOO0());
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooOOO0.OooO0Oo);
    public int OooOO0O = 1;

    /* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            if (StationMoreActivity.this.OooOOo()) {
                StationMoreActivity.this.OooOO0O++;
            }
            StationMoreActivity.this.OooOo0O();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends StationMoreBean>> {

        /* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2860OooO00o extends AbstractC1943uw implements AbstractC2015wv<StationMoreBean, C2122zs> {
            public C2860OooO00o() {
                super(1);
            }

            public final void OooO0O0(StationMoreBean stationMoreBean) {
                C1907tw.OooO0o0(stationMoreBean, "s");
                SmartRefreshLayout smartRefreshLayout = StationMoreActivity.OooOO0O(StationMoreActivity.this).OooO0o0;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    StationMoreActivity.this.OooOo00().OoooOoo(stationMoreBean.getData());
                } else if (stationMoreBean.getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    StationMoreActivity.this.OooOo00().OooO0Oo(stationMoreBean.getData());
                }
                if (!StationMoreActivity.this.OooOOo()) {
                    StationMoreActivity.this.OooOO0o = ((C1005T) C1832rt.OooOOo0(stationMoreBean.getData())).getVideoId();
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(StationMoreBean stationMoreBean) {
                OooO0O0(stationMoreBean);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<StationMoreBean> v0Var) {
            StationMoreActivity stationMoreActivity = StationMoreActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(stationMoreActivity, v0Var, new C2860OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            StationMoreActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity$OooO0OO */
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
                StationMoreActivity stationMoreActivity = StationMoreActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VodId", Integer.valueOf(((C1005T) item).getVideoId()))};
                Intent intent = new Intent(stationMoreActivity, PlayVideoLongActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                stationMoreActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.T");
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            if (StationMoreActivity.this.OooOOo()) {
                StationMoreActivity.this.OooOO0O = 1;
            } else {
                StationMoreActivity.this.OooOO0o = 0;
            }
            StationMoreActivity.this.OooOo0O();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<Boolean> {
        public OooOO0() {
            super(0);
        }

        public final boolean OooO0O0() {
            Boolean bool = (Boolean) C2048xr.OooO0O0(StationMoreActivity.this.getIntent(), "NewVideoMoreRequest", null, 2, null);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(OooO0O0());
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOO0O() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(StationMoreActivity.this.getIntent(), "StationId", null, 2, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(OooO0O0());
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity$OooOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOOO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(StationMoreActivity.this.getIntent(), UrlTemplate.TIME, null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.StationMoreActivity$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC1618lv<StationMoreAdapter> {
        public static final OooOOO0 OooO0Oo = new OooOOO0();

        public OooOOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final StationMoreAdapter invoke() {
            return new StationMoreAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ LsjActivityStationMoreBinding OooOO0O(StationMoreActivity stationMoreActivity) {
        return stationMoreActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().Oooo0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o0.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        OooOo00().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        RecyclerView.LayoutManager layoutManager;
        LsjActivityStationMoreBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "title", null, 2, null));
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        if (OooOOo()) {
            layoutManager = new GridLayoutManager(this, 3);
        } else {
            layoutManager = new LinearLayoutManager(this);
        }
        CustomViewExtKt.OooO0Oo(recyclerView, layoutManager, OooOo00(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_lsj.ui.activity.StationMoreActivity$initView$$inlined$with$lambda$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (StationMoreActivity.this.OooOOo() && recyclerView2.getChildAdapterPosition(view) % 3 == 1) {
                    rect.left = C1448h.OooO00o(StationMoreActivity.this, 2);
                    rect.right = C1448h.OooO00o(StationMoreActivity.this, 2);
                }
            }
        });
        OooO0Oo.OooO0o0.Oooo0(new OooO0o());
        OooO0Oo.OooO0o0.Oooo00o(new OooO());
    }

    public final boolean OooOOo() {
        return ((Boolean) this.OooO.getValue()).booleanValue();
    }

    public final int OooOOoo() {
        return ((Number) this.OooO0oO.getValue()).intValue();
    }

    public final String OooOo0() {
        return (String) this.OooO0oo.getValue();
    }

    public final StationMoreAdapter OooOo00() {
        return (StationMoreAdapter) this.OooOO0.getValue();
    }

    public final void OooOo0O() {
        if (OooOOo()) {
            OooO0o0().OooOo0O(this.OooOO0O, OooOo0());
        } else {
            OooO0o0().OooOooO(OooOOoo(), this.OooOO0o);
        }
    }
}
