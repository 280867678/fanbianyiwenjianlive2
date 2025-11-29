package com.cxw.hv_khsp.p012ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_khsp.adapter.ClassifyAdapter;
import com.cxw.hv_khsp.adapter.LabelAdapter;
import com.cxw.hv_khsp.bean.PageEntity;
import com.cxw.hv_khsp.databinding.KhspActivityClassifyBinding;
import com.cxw.hv_khsp.net.KhSpViewModel;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.AbstractC1439gr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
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
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_khsp.ui.activity.ZoneActivity */
/* loaded from: classes4.dex */
public final class ZoneActivity extends BaseActivity<KhSpViewModel, KhspActivityClassifyBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public int OooO0oo = 1;
    public String OooO = "";
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooOO0O.OooO0Oo);
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooOO0.OooO0Oo);

    /* renamed from: com.cxw.hv_khsp.ui.activity.ZoneActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements AbstractC1439gr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            ZoneActivity.this.OooO0oo = 1;
            ZoneActivity.this.OooO0o();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            ZoneActivity.this.OooO0oo++;
            ZoneActivity.this.OooO0o();
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ZoneActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends PageEntity>> {

        /* renamed from: com.cxw.hv_khsp.ui.activity.ZoneActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2837OooO00o extends AbstractC1943uw implements AbstractC2015wv<PageEntity, C2122zs> {
            public C2837OooO00o() {
                super(1);
            }

            public final void OooO0O0(PageEntity pageEntity) {
                C1907tw.OooO0o0(pageEntity, TtmlNode.TAG_P);
                if (ZoneActivity.this.OooO.length() == 0) {
                    ZoneActivity.this.OooOOoo().OoooOoo(pageEntity.getRecords());
                    ZoneActivity.this.OooO = pageEntity.getRecords().get(0).getLabelClassifyId();
                    ZoneActivity.OooOO0O(ZoneActivity.this).OooO0o.OooOO0();
                    return;
                }
                SmartRefreshLayout smartRefreshLayout = ZoneActivity.OooOO0O(ZoneActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ZoneActivity.this.OooOOo().OoooOoo(pageEntity.getRecords());
                } else if (pageEntity.getRecords().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ZoneActivity.this.OooOOo().OooO0Oo(pageEntity.getRecords());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PageEntity pageEntity) {
                OooO0O0(pageEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_khsp.ui.activity.ZoneActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<PageEntity> v0Var) {
            ZoneActivity zoneActivity = ZoneActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(zoneActivity, v0Var, new C2837OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ZoneActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ZoneActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ZoneActivity$OooO0OO */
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
                ZoneActivity.this.OooO = ((PageEntity.Record) item).getLabelClassifyId();
                ZoneActivity.OooOO0O(ZoneActivity.this).OooO0o.OooOO0();
                ZoneActivity.this.OooOOoo().Ooooooo(i);
                ZoneActivity.this.OooOOoo().notifyDataSetChanged();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_khsp.bean.PageEntity.Record");
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ZoneActivity$OooO0o */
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
                PageEntity.Record record = (PageEntity.Record) item;
                ZoneActivity zoneActivity = ZoneActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("LabelId", record.getLableId()), C1976vs.OooO00o("Title", record.getLableName())};
                Intent intent = new Intent(zoneActivity, InfoFlowActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                zoneActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_khsp.bean.PageEntity.Record");
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ZoneActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<ClassifyAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ClassifyAdapter invoke() {
            return new ClassifyAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ZoneActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<LabelAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final LabelAdapter invoke() {
            return new LabelAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ KhspActivityClassifyBinding OooOO0O(ZoneActivity zoneActivity) {
        return zoneActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOo0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        this.OooO0oO.clear();
        this.OooO0oO.put("pageIndex", Integer.valueOf(this.OooO0oo));
        this.OooO0oO.put("pageSize", 20);
        if (this.OooO.length() > 0) {
            this.OooO0oO.put("labelClassifyId", this.OooO);
            OooO0o0().OooOO0o(this.OooO0oO);
            return;
        }
        OooO0o0().OooOO0O(this.OooO0oO);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        OooOOoo().OooooOo(new OooO0OO());
        OooOOo().OooooOo(new OooO0o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        KhspActivityClassifyBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "labelRv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOoo(), false, 4, null);
        RecyclerView recyclerView2 = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView2, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView2, new GridLayoutManager(this, 3), OooOOo(), false, 4, null);
        OooO0Oo.OooO0o.Oooo0O0(new OooO());
    }

    public final ClassifyAdapter OooOOo() {
        return (ClassifyAdapter) this.OooOO0O.getValue();
    }

    public final LabelAdapter OooOOoo() {
        return (LabelAdapter) this.OooOO0.getValue();
    }
}
