package com.cxw.hv_hhlz.p011ui.activity;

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
import com.cxw.hv_hhlz.adapter.BaseMoreAdapter;
import com.cxw.hv_hhlz.bean.BaseMoreEntity;
import com.cxw.hv_hhlz.databinding.HhlzActivityBaseMoreBinding;
import com.cxw.hv_hhlz.net.HhLzViewModel;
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

/* renamed from: com.cxw.hv_hhlz.ui.activity.BaseMoreActivity */
/* loaded from: classes4.dex */
public final class BaseMoreActivity extends BaseActivity<HhLzViewModel, HhlzActivityBaseMoreBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public int OooO0oo = 1;
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooOO0O());

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseMoreActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            BaseMoreActivity.this.OooO0oo++;
            BaseMoreActivity.this.OooOOoo();
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseMoreActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends BaseMoreEntity>> {

        /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseMoreActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2823OooO00o extends AbstractC1943uw implements AbstractC2015wv<BaseMoreEntity, C2122zs> {
            public C2823OooO00o() {
                super(1);
            }

            public final void OooO0O0(BaseMoreEntity baseMoreEntity) {
                C1907tw.OooO0o0(baseMoreEntity, "more");
                TextView textView = BaseMoreActivity.OooOO0O(BaseMoreActivity.this).OooO0o;
                C1907tw.OooO0Oo(textView, "binding.title");
                textView.setText(baseMoreEntity.getRecommend().getTitle());
                SmartRefreshLayout smartRefreshLayout = BaseMoreActivity.OooOO0O(BaseMoreActivity.this).OooO0o0;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    BaseMoreActivity.this.OooOOo0().OoooOoo(baseMoreEntity.getList().getList());
                } else if (baseMoreEntity.getList().getList().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    BaseMoreActivity.this.OooOOo0().OooO0Oo(baseMoreEntity.getList().getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(BaseMoreEntity baseMoreEntity) {
                OooO0O0(baseMoreEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseMoreActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<BaseMoreEntity> v0Var) {
            BaseMoreActivity baseMoreActivity = BaseMoreActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(baseMoreActivity, v0Var, new C2823OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseMoreActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements oOO {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            Integer num;
            String str;
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                BaseMoreEntity.C0997I.C0998T t = (BaseMoreEntity.C0997I.C0998T) item;
                BaseMoreActivity baseMoreActivity = BaseMoreActivity.this;
                C1795qs[] qsVarArr = new C1795qs[4];
                qsVarArr[0] = C1976vs.OooO00o("title", t.getName());
                qsVarArr[1] = C1976vs.OooO00o("cover", t.getCover());
                qsVarArr[2] = C1976vs.OooO00o("description", t.getDescription());
                if (BaseMoreActivity.this.OooOOo() == 0) {
                    num = Integer.valueOf(t.getBook_id());
                    str = "BookId";
                } else {
                    num = Integer.valueOf(t.getComic_id());
                    str = "ComicId";
                }
                qsVarArr[3] = C1976vs.OooO00o(str, num);
                Intent intent = new Intent(baseMoreActivity, BaseDetailActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 4));
                baseMoreActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_hhlz.bean.BaseMoreEntity.I.T");
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseMoreActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            BaseMoreActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseMoreActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            BaseMoreActivity.this.OooO0oo = 1;
            BaseMoreActivity.this.OooOOoo();
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseMoreActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<BaseMoreAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseMoreAdapter invoke() {
            return new BaseMoreAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseMoreActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOO0O() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(BaseMoreActivity.this.getIntent(), "NovelOrComic", null, 2, null);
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

    public static final /* synthetic */ HhlzActivityBaseMoreBinding OooOO0O(BaseMoreActivity baseMoreActivity) {
        return baseMoreActivity.OooO0Oo();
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
        OooOOo0().OooooOo(new OooO0O0());
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        HhlzActivityBaseMoreBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOo0(), false, 4, null);
        OooO0Oo.OooO0o0.Oooo0(new OooO0o());
        OooO0Oo.OooO0o0.Oooo00o(new OooO());
    }

    public final int OooOOo() {
        return ((Number) this.OooOO0.getValue()).intValue();
    }

    public final BaseMoreAdapter OooOOo0() {
        return (BaseMoreAdapter) this.OooO.getValue();
    }

    public final void OooOOoo() {
        this.OooO0oO.clear();
        this.OooO0oO.put("page_num", Integer.valueOf(this.OooO0oo));
        Map<String, Object> map = this.OooO0oO;
        Object OooO0O02 = C2048xr.OooO0O0(getIntent(), "MoreId", null, 2, null);
        if (OooO0O02 == null) {
            OooO0O02 = "";
        }
        map.put("recommend_id", OooO0O02);
        OooO0o0().OooO0o(OooOOo() == 0 ? "book/recommend" : "comic/recommend", this.OooO0oO);
    }
}
