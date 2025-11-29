package com.cxw.hv_aq.p006ui.activity;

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
import com.cxw.hv_aq.adapter.PicAndNovelDetailListAdapter;
import com.cxw.hv_aq.bean.PicAndNovelDetailListEntity;
import com.cxw.hv_aq.net.AqViewModel;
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
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_aq.ui.activity.PicAndNovelDetailsActivity */
/* loaded from: classes3.dex */
public final class PicAndNovelDetailsActivity extends BaseActivity<AqViewModel, BaseTitleRvLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOO0O.OooO0Oo);
    public int OooO0oo = 1;
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooOO0());
    public final Map<String, Object> OooOO0 = new LinkedHashMap();

    /* renamed from: com.cxw.hv_aq.ui.activity.PicAndNovelDetailsActivity$OooO */
    /* loaded from: classes3.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            PicAndNovelDetailsActivity.this.OooO0oo++;
            PicAndNovelDetailsActivity.this.OooOOoo();
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.PicAndNovelDetailsActivity$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends PicAndNovelDetailListEntity>> {

        /* renamed from: com.cxw.hv_aq.ui.activity.PicAndNovelDetailsActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2786OooO00o extends AbstractC1943uw implements AbstractC2015wv<PicAndNovelDetailListEntity, C2122zs> {
            public C2786OooO00o() {
                super(1);
            }

            public final void OooO0O0(PicAndNovelDetailListEntity picAndNovelDetailListEntity) {
                C1907tw.OooO0o0(picAndNovelDetailListEntity, "d");
                SmartRefreshLayout smartRefreshLayout = PicAndNovelDetailsActivity.OooOO0O(PicAndNovelDetailsActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    PicAndNovelDetailsActivity.this.OooOOo().OoooOoo(picAndNovelDetailListEntity);
                } else if (picAndNovelDetailListEntity.isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    PicAndNovelDetailsActivity.this.OooOOo().OooO0Oo(picAndNovelDetailListEntity);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PicAndNovelDetailListEntity picAndNovelDetailListEntity) {
                OooO0O0(picAndNovelDetailListEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_aq.ui.activity.PicAndNovelDetailsActivity$OooO00o$OooO0O0 */
        /* loaded from: classes3.dex */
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
        public final void onChanged(AbstractC1948v0<PicAndNovelDetailListEntity> v0Var) {
            PicAndNovelDetailsActivity picAndNovelDetailsActivity = PicAndNovelDetailsActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(picAndNovelDetailsActivity, v0Var, new C2786OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.PicAndNovelDetailsActivity$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0 implements oOO {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                PicAndNovelDetailListEntity.C0983T t = (PicAndNovelDetailListEntity.C0983T) item;
                if (PicAndNovelDetailsActivity.this.OooOOo0() == 2) {
                    PicAndNovelDetailsActivity picAndNovelDetailsActivity = PicAndNovelDetailsActivity.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("id", Integer.valueOf(t.getId()))};
                    Intent intent = new Intent(picAndNovelDetailsActivity, ReadPictureActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    picAndNovelDetailsActivity.startActivity(intent);
                    return;
                }
                PicAndNovelDetailsActivity picAndNovelDetailsActivity2 = PicAndNovelDetailsActivity.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("id", Integer.valueOf(t.getId()))};
                Intent intent2 = new Intent(picAndNovelDetailsActivity2, ReadNovelActivity.class);
                C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                picAndNovelDetailsActivity2.startActivity(intent2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_aq.bean.PicAndNovelDetailListEntity.T");
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.PicAndNovelDetailsActivity$OooO0OO */
    /* loaded from: classes3.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            PicAndNovelDetailsActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.PicAndNovelDetailsActivity$OooO0o */
    /* loaded from: classes3.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            PicAndNovelDetailsActivity.this.OooO0oo = 1;
            PicAndNovelDetailsActivity.this.OooOOoo();
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.PicAndNovelDetailsActivity$OooOO0 */
    /* loaded from: classes3.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOO0() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(PicAndNovelDetailsActivity.this.getIntent(), "ChannelType", null, 2, null);
            if (num != null) {
                return num.intValue();
            }
            return 2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(OooO0O0());
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.PicAndNovelDetailsActivity$OooOO0O */
    /* loaded from: classes3.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<PicAndNovelDetailListAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final PicAndNovelDetailListAdapter invoke() {
            return new PicAndNovelDetailListAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(PicAndNovelDetailsActivity picAndNovelDetailsActivity) {
        return picAndNovelDetailsActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOOOO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOo().OooooOo(new OooO0O0());
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "title", null, 2, null));
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOo(), false, 4, null);
        OooO0Oo.OooO0o.Oooo0(new OooO0o());
        OooO0Oo.OooO0o.Oooo00o(new OooO());
    }

    public final PicAndNovelDetailListAdapter OooOOo() {
        return (PicAndNovelDetailListAdapter) this.OooO0oO.getValue();
    }

    public final int OooOOo0() {
        return ((Number) this.OooO.getValue()).intValue();
    }

    public final void OooOOoo() {
        this.OooOO0.clear();
        Map<String, Object> map = this.OooOO0;
        int OooO0O02 = C2048xr.OooO0O0(getIntent(), "classifyId", null, 2, null);
        if (OooO0O02 == null) {
            OooO0O02 = 0;
        }
        map.put("classifyId", OooO0O02);
        this.OooOO0.put("pageNo", Integer.valueOf(this.OooO0oo));
        this.OooOO0.put("pageSize", 30);
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooOO0));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO0o0().OooO0o(OooO0OO2);
    }
}
