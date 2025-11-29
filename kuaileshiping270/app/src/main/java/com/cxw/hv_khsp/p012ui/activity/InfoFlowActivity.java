package com.cxw.hv_khsp.p012ui.activity;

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
import com.cxw.comment.databinding.BaseTitleRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_khsp.adapter.InfoFlowAdapter;
import com.cxw.hv_khsp.bean.PageEntity;
import com.cxw.hv_khsp.net.KhSpViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.AbstractC1439gr;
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
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity */
/* loaded from: classes4.dex */
public final class InfoFlowActivity extends BaseActivity<KhSpViewModel, BaseTitleRvLayoutBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public int OooO0oo = 1;
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooO00o());
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooOO0O());
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooO0O0());
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(new OooOOO());
    public final AbstractC1615ls OooOOO0 = C1687ns.OooO0O0(OooOOO0.OooO0Oo);

    /* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$OooO */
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
                PageEntity.Record record = (PageEntity.Record) item;
                InfoFlowActivity infoFlowActivity = InfoFlowActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ChannelId", record.getChannelId()), C1976vs.OooO00o("VideoId", record.getId())};
                Intent intent = new Intent(infoFlowActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                infoFlowActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_khsp.bean.PageEntity.Record");
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO00o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(InfoFlowActivity.this.getIntent(), "ActorId", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(InfoFlowActivity.this.getIntent(), "ChannelId", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO<T> implements Observer<AbstractC1948v0<? extends PageEntity>> {

        /* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$OooO0OO$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<PageEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(PageEntity pageEntity) {
                C1907tw.OooO0o0(pageEntity, TtmlNode.TAG_P);
                SmartRefreshLayout smartRefreshLayout = InfoFlowActivity.OooOO0O(InfoFlowActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    InfoFlowActivity.this.OooOOoo().OoooOoo(pageEntity.getRecords());
                } else if (pageEntity.getRecords().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    InfoFlowActivity.this.OooOOoo().OooO0Oo(pageEntity.getRecords());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PageEntity pageEntity) {
                OooO0O0(pageEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$OooO0OO$OooO0O0 */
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

        public OooO0OO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<PageEntity> v0Var) {
            InfoFlowActivity infoFlowActivity = InfoFlowActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(infoFlowActivity, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            InfoFlowActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements AbstractC1439gr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            InfoFlowActivity.this.OooO0oo = 1;
            InfoFlowActivity.this.OooOo0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            InfoFlowActivity.this.OooO0oo++;
            InfoFlowActivity.this.OooOo0();
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(InfoFlowActivity.this.getIntent(), "LabelId", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$OooOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOOO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(InfoFlowActivity.this.getIntent(), "ModuleId", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC1618lv<InfoFlowAdapter> {
        public static final OooOOO0 OooO0Oo = new OooOOO0();

        public OooOOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final InfoFlowAdapter invoke() {
            return new InfoFlowAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(InfoFlowActivity infoFlowActivity) {
        return infoFlowActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOo0().observe(this, new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0o(), 1, null);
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
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "Title", null, 2, null));
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOoo(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_khsp.ui.activity.InfoFlowActivity$initView$1$1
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
        OooO0Oo.OooO0o.Oooo0O0(new OooOO0());
    }

    public final String OooOOOo() {
        return (String) this.OooO.getValue();
    }

    public final String OooOOo() {
        return (String) this.OooOO0.getValue();
    }

    public final String OooOOo0() {
        return (String) this.OooOO0O.getValue();
    }

    public final InfoFlowAdapter OooOOoo() {
        return (InfoFlowAdapter) this.OooOOO0.getValue();
    }

    public final void OooOo0() {
        this.OooO0oO.clear();
        boolean z = true;
        this.OooO0oO.put("oprationType", 1);
        this.OooO0oO.put("pageIndex", Integer.valueOf(this.OooO0oo));
        this.OooO0oO.put("pageSize", 20);
        if (OooOOOo().length() > 0) {
            this.OooO0oO.put("actorId", OooOOOo());
            OooO0o0().OooO0o0(this.OooO0oO);
        }
        if (OooOOo0().length() > 0) {
            this.OooO0oO.put("isFlag", 0);
            this.OooO0oO.put("channelId", OooOOo0());
            this.OooO0oO.put("screeningConditions", "[{\"screeningConditionsId\":\"1\"}]");
            OooO0o0().OooOOo0(this.OooO0oO);
        }
        if (OooOo00().length() > 0) {
            this.OooO0oO.put("isFlag", 0);
            this.OooO0oO.put("channelId", 0);
            this.OooO0oO.put("moduleId", OooOo00());
            OooO0o0().OooOOOo(this.OooO0oO);
        }
        if (OooOOo().length() <= 0) {
            z = false;
        }
        if (z) {
            this.OooO0oO.put("isFlag", 0);
            this.OooO0oO.put("lableId", OooOOo());
            this.OooO0oO.put("type", 2);
            OooO0o0().OooOOO0(this.OooO0oO);
        }
    }

    public final String OooOo00() {
        return (String) this.OooOO0o.getValue();
    }
}
