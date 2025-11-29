package com.cxw.hv_zy.p028ui;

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
import com.cxw.comment.databinding.BaseTitleRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_zy.adapter.VideosAdapter;
import com.cxw.hv_zy.bean.Video;
import com.cxw.hv_zy.bean.VideosEntity;
import com.cxw.hv_zy.net.ZYViewModel;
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
import com.google.android.exoplayer2.util.C1623m;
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
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.u50;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity */
/* loaded from: classes6.dex */
public final class BelongToVideoActivity extends BaseActivity<ZYViewModel, BaseTitleRvLayoutBinding> {
    public int OooO;
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOOO0.OooO0Oo);
    public final Map<String, Object> OooO0oo = new LinkedHashMap();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooOOO());
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooOO0O());
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(new OooO00o());

    /* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO implements AbstractC1404fr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            BelongToVideoActivity.this.OooO = 0;
            BelongToVideoActivity.this.OooOOoo();
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO00o() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(BelongToVideoActivity.this.getIntent(), "choiceId", null, 2, null);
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

    /* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, "h");
                BelongToVideoActivity.this.OooO = ((Video) C1832rt.OooOOo0(videosEntity.getList())).getVideoId();
                SmartRefreshLayout smartRefreshLayout = BelongToVideoActivity.OooOO0O(BelongToVideoActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    BelongToVideoActivity.this.OooOOo0().OoooOoo(videosEntity.getList());
                } else if (videosEntity.getList().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    BelongToVideoActivity.this.OooOOo0().OooO0Oo(videosEntity.getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideosEntity videosEntity) {
                OooO0O0(videosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2997OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2997OooO0O0 OooO0Oo = new C2997OooO0O0();

            public C2997OooO0O0() {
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

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<VideosEntity> v0Var) {
            BelongToVideoActivity belongToVideoActivity = BelongToVideoActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(belongToVideoActivity, v0Var, new OooO00o(), C2997OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            BelongToVideoActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                BelongToVideoActivity belongToVideoActivity = BelongToVideoActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", Integer.valueOf(((Video) item).getVideoId()))};
                Intent intent = new Intent(belongToVideoActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                belongToVideoActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zy.bean.Video");
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 implements AbstractC1332dr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            BelongToVideoActivity.this.OooOOoo();
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity$OooOO0O */
    /* loaded from: classes6.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOO0O() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(BelongToVideoActivity.this.getIntent(), "keyId", null, 2, null);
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

    /* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity$OooOOO */
    /* loaded from: classes6.dex */
    public static final class OooOOO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOOO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(BelongToVideoActivity.this.getIntent(), "Key", null, 2, null);
            return str != null ? str : "queryVideoMore";
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.BelongToVideoActivity$OooOOO0 */
    /* loaded from: classes6.dex */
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

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(BelongToVideoActivity belongToVideoActivity) {
        return belongToVideoActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
        OooOOo0().OooooOo(new OooO0o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "Title", null, 2, null));
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        OooO0Oo.OooO0o0.setPadding(C1257bp.OooO0O0(12), 0, C1257bp.OooO0O0(12), 0);
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOo0(), false, 4, null);
        OooO0Oo.OooO0o.Oooo0(new OooO());
        OooO0Oo.OooO0o.Oooo00o(new OooOO0());
    }

    public final int OooOOOO() {
        return ((Number) this.OooOO0o.getValue()).intValue();
    }

    public final int OooOOOo() {
        return ((Number) this.OooOO0O.getValue()).intValue();
    }

    public final String OooOOo() {
        return (String) this.OooOO0.getValue();
    }

    public final VideosAdapter OooOOo0() {
        return (VideosAdapter) this.OooO0oO.getValue();
    }

    public final void OooOOoo() {
        this.OooO0oo.clear();
        if (OooOOOO() == 0) {
            this.OooO0oo.put("pageSize", 30);
            this.OooO0oo.put("lastId", 0);
            this.OooO0oo.put(C1907tw.OooO00o(OooOOo(), "queryVideoMore") ? "stationId" : "contentId", Integer.valueOf(OooOOOo()));
            OooO0o0().OooOOoo(OooOOo(), this.OooO0oo);
            return;
        }
        this.OooO0oo.put("choiceId", Integer.valueOf(OooOOOO()));
        this.OooO0oo.put("lastId", Integer.valueOf(this.OooO));
        this.OooO0oo.put("pageSize", 15);
        this.OooO0oo.put("page", 1);
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooO0oo));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    ….toJson()\n              )");
        OooO0o0().OooOOo(OooO0OO2);
    }
}
