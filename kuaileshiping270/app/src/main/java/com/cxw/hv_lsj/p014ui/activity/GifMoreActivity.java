package com.cxw.hv_lsj.p014ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lsj.adapter.StationMoreAdapter;
import com.cxw.hv_lsj.bean.C1005T;
import com.cxw.hv_lsj.bean.VodListBean;
import com.cxw.hv_lsj.databinding.LsjActivityStationMoreBinding;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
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
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.u50;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_lsj.ui.activity.GifMoreActivity */
/* loaded from: classes4.dex */
public final class GifMoreActivity extends BaseActivity<LsjViewModel, LsjActivityStationMoreBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOO0O.OooO0Oo);
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooOO0());
    public ArrayList<Integer> OooO = new ArrayList<>();
    public final Map<String, Object> OooOO0 = new LinkedHashMap();

    /* renamed from: com.cxw.hv_lsj.ui.activity.GifMoreActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            GifMoreActivity.this.OooOOo0();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.GifMoreActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VodListBean>> {

        /* renamed from: com.cxw.hv_lsj.ui.activity.GifMoreActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2853OooO00o extends AbstractC1943uw implements AbstractC2015wv<VodListBean, C2122zs> {
            public C2853OooO00o() {
                super(1);
            }

            public final void OooO0O0(VodListBean vodListBean) {
                C1907tw.OooO0o0(vodListBean, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                SmartRefreshLayout smartRefreshLayout = GifMoreActivity.OooOO0O(GifMoreActivity.this).OooO0o0;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    GifMoreActivity.this.OooOOOo().OoooOoo(vodListBean.getList());
                } else if (vodListBean.getList().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    GifMoreActivity.this.OooOOOo().OooO0Oo(vodListBean.getList());
                }
                for (C1005T t : vodListBean.getList()) {
                    GifMoreActivity.this.OooO.add(Integer.valueOf(t.getVideoId()));
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VodListBean vodListBean) {
                OooO0O0(vodListBean);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.activity.GifMoreActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<VodListBean> v0Var) {
            GifMoreActivity gifMoreActivity = GifMoreActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(gifMoreActivity, v0Var, new C2853OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.GifMoreActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            GifMoreActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.GifMoreActivity$OooO0OO */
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
                GifMoreActivity gifMoreActivity = GifMoreActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VodId", Integer.valueOf(((C1005T) item).getVideoId()))};
                Intent intent = new Intent(gifMoreActivity, PlayVideoLongActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                gifMoreActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.T");
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.GifMoreActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            GifMoreActivity.this.OooO.clear();
            GifMoreActivity.this.OooOOo0();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.GifMoreActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOO0() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(GifMoreActivity.this.getIntent(), "choiceId", null, 2, null);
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

    /* renamed from: com.cxw.hv_lsj.ui.activity.GifMoreActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<StationMoreAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final StationMoreAdapter invoke() {
            return new StationMoreAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ LsjActivityStationMoreBinding OooOO0O(GifMoreActivity gifMoreActivity) {
        return gifMoreActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0O0().observe(this, new OooO00o());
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
        OooOOOo().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        LsjActivityStationMoreBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "title", null, 2, null));
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOOo(), false, 4, null);
        OooO0Oo.OooO0o0.Oooo0(new OooO0o());
        OooO0Oo.OooO0o0.Oooo00o(new OooO());
    }

    public final int OooOOOO() {
        return ((Number) this.OooO0oo.getValue()).intValue();
    }

    public final StationMoreAdapter OooOOOo() {
        return (StationMoreAdapter) this.OooO0oO.getValue();
    }

    public final void OooOOo0() {
        this.OooOO0.clear();
        this.OooOO0.put("choiceId", Integer.valueOf(OooOOOO()));
        this.OooOO0.put("choiceSort", 1);
        this.OooOO0.put("hotspotId", 0);
        this.OooOO0.put("hotspotSort", 0);
        this.OooOO0.put("pageSize", 30);
        this.OooOO0.put("videoIds", this.OooO);
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json; charset=utf-8"), C1623m.OooO00o(this.OooOO0));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO0o0().OooOo0o(OooO0OO2);
    }
}
