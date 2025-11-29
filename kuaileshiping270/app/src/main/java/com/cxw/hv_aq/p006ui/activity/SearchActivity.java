package com.cxw.hv_aq.p006ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BaseSearchLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_aq.adapter.MovesAdapter;
import com.cxw.hv_aq.bean.MovieListEntity;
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

/* renamed from: com.cxw.hv_aq.ui.activity.SearchActivity */
/* loaded from: classes3.dex */
public final class SearchActivity extends BaseActivity<AqViewModel, BaseSearchLayoutBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public int OooO0oo = 1;
    public String OooO = "";
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooOO0O.OooO0Oo);

    /* renamed from: com.cxw.hv_aq.ui.activity.SearchActivity$OooO */
    /* loaded from: classes3.dex */
    public static final class OooO implements AbstractC1404fr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO0oo = 1;
            SearchActivity.this.OooOOo();
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.SearchActivity$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends MovieListEntity>> {

        /* renamed from: com.cxw.hv_aq.ui.activity.SearchActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2789OooO00o extends AbstractC1943uw implements AbstractC2015wv<MovieListEntity, C2122zs> {
            public C2789OooO00o() {
                super(1);
            }

            public final void OooO0O0(MovieListEntity movieListEntity) {
                C1907tw.OooO0o0(movieListEntity, "d");
                SmartRefreshLayout smartRefreshLayout = SearchActivity.OooOO0O(SearchActivity.this).OooO0oO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    SearchActivity.this.OooOOo0().OoooOoo(movieListEntity);
                } else if (movieListEntity.isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    SearchActivity.this.OooOOo0().OooO0Oo(movieListEntity);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(MovieListEntity movieListEntity) {
                OooO0O0(movieListEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_aq.ui.activity.SearchActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<MovieListEntity> v0Var) {
            SearchActivity searchActivity = SearchActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(searchActivity, v0Var, new C2789OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.SearchActivity$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            SearchActivity searchActivity = SearchActivity.this;
            EditText editText = SearchActivity.OooOO0O(searchActivity).OooO0Oo;
            C1907tw.OooO0Oo(editText, "binding.keyWord");
            searchActivity.OooO = editText.getText().toString();
            SearchActivity.OooOO0O(SearchActivity.this).OooO0oO.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.SearchActivity$OooO0OO */
    /* loaded from: classes3.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                MovieListEntity.Data data = (MovieListEntity.Data) item;
                SearchActivity searchActivity = SearchActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoUrl", data.getVideo_url()), C1976vs.OooO00o("VideoPic", data.getCover())};
                Intent intent = new Intent(searchActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                searchActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_aq.bean.MovieListEntity.Data");
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.SearchActivity$OooO0o */
    /* loaded from: classes3.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0o() {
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

    /* renamed from: com.cxw.hv_aq.ui.activity.SearchActivity$OooOO0 */
    /* loaded from: classes3.dex */
    public static final class OooOO0 implements AbstractC1332dr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO0oo++;
            SearchActivity.this.OooOOo();
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.activity.SearchActivity$OooOO0O */
    /* loaded from: classes3.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<MovesAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final MovesAdapter invoke() {
            return new MovesAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseSearchLayoutBinding OooOO0O(SearchActivity searchActivity) {
        return searchActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOO0o().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        TextView textView = OooO0Oo().OooO0o;
        C1907tw.OooO0Oo(textView, "binding.search");
        C1768q.OooO0O0(textView, 0L, new OooO0O0(), 1, null);
        OooOOo0().OooooOo(new OooO0OO());
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0o(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseSearchLayoutBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOo0(), false, 4, null);
        OooO0Oo.OooO0oO.Oooo0(new OooO());
        OooO0Oo.OooO0oO.Oooo00o(new OooOO0());
    }

    public final void OooOOo() {
        this.OooO0oO.clear();
        this.OooO0oO.put("tagId", "");
        this.OooO0oO.put("keywords", this.OooO);
        this.OooO0oO.put("pageNo", Integer.valueOf(this.OooO0oo));
        this.OooO0oO.put("pageSize", 20);
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooO0oO));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO0o0().OooO0Oo(OooO0OO2);
    }

    public final MovesAdapter OooOOo0() {
        return (MovesAdapter) this.OooOO0.getValue();
    }
}
