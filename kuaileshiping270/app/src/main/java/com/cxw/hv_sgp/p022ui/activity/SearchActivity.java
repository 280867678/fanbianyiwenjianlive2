package com.cxw.hv_sgp.p022ui.activity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_sgp.adapter.SearchAdapter;
import com.cxw.hv_sgp.bean.SearchEntity;
import com.cxw.hv_sgp.databinding.SgpActivitySearchBinding;
import com.cxw.hv_sgp.net.SgpViewModel;
import com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex;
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

/* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity */
/* loaded from: classes5.dex */
public final class SearchActivity extends BaseActivity<SgpViewModel, SgpActivitySearchBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public int OooO0oo = 1;
    public int OooO = 1;
    public String OooOO0 = "";
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooOOO.OooO0Oo);

    /* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ SgpActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(SgpActivitySearchBinding sgpActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = sgpActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0Oo.OooO0Oo.setTextColor(Color.parseColor("#53A063"));
            this.OooO0Oo.OooO.setTextColor(Color.parseColor("#707070"));
            this.OooO0o0.OooO0oo = 2;
            SearchActivity.OooOO0O(this.OooO0o0).OooO0oo.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends SearchEntity>> {

        /* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2953OooO00o extends AbstractC1943uw implements AbstractC2015wv<SearchEntity, C2122zs> {
            public C2953OooO00o() {
                super(1);
            }

            public final void OooO0O0(SearchEntity searchEntity) {
                C1907tw.OooO0o0(searchEntity, "s");
                SmartRefreshLayout smartRefreshLayout = SearchActivity.OooOO0O(SearchActivity.this).OooO0oo;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    SearchActivity.this.OooOOoo().OoooOoo(searchEntity);
                } else if (searchEntity.isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    SearchActivity.this.OooOOoo().OooO0Oo(searchEntity);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(SearchEntity searchEntity) {
                OooO0O0(searchEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<SearchEntity> v0Var) {
            SearchActivity searchActivity = SearchActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(searchActivity, v0Var, new C2953OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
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

    /* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ SgpActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(SgpActivitySearchBinding sgpActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = sgpActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            SearchActivity searchActivity = this.OooO0o0;
            EditText editText = this.OooO0Oo.OooO0o0;
            C1907tw.OooO0Oo(editText, "keyWord");
            searchActivity.OooOO0 = editText.getText().toString();
            SearchActivity.OooOO0O(this.OooO0o0).OooO0oo.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ SgpActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(SgpActivitySearchBinding sgpActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = sgpActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0Oo.OooO.setTextColor(Color.parseColor("#53A063"));
            this.OooO0Oo.OooO0Oo.setTextColor(Color.parseColor("#707070"));
            this.OooO0o0.OooO0oo = 1;
            SearchActivity.OooOO0O(this.OooO0o0).OooO0oo.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                SearchActivity searchActivity = SearchActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("Id", Integer.valueOf(((SearchEntity.SearchEntityItem) item).getLibrary_id())), C1976vs.OooO00o("LType", Integer.valueOf(SearchActivity.this.OooO0oo))};
                Intent intent = new Intent(searchActivity, ArticleActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                searchActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_sgp.bean.SearchEntity.SearchEntityItem");
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O implements AbstractC1404fr {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO = 1;
            SearchActivity.this.OooOo00();
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity$OooOOO */
    /* loaded from: classes5.dex */
    public static final class OooOOO extends AbstractC1943uw implements AbstractC1618lv<SearchAdapter> {
        public static final OooOOO OooO0Oo = new OooOOO();

        public OooOOO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final SearchAdapter invoke() {
            return new SearchAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.activity.SearchActivity$OooOOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOOO0 implements AbstractC1332dr {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO++;
            SearchActivity.this.OooOo00();
        }
    }

    public static final /* synthetic */ SgpActivitySearchBinding OooOO0O(SearchActivity searchActivity) {
        return searchActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOoo().OooooOo(new OooOO0());
        SgpActivitySearchBinding OooO0Oo = OooO0Oo();
        ImageView imageView = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(imageView, "back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "search");
        C1768q.OooO0O0(textView, 0L, new OooO0OO(OooO0Oo, this), 1, null);
        TextView textView2 = OooO0Oo.OooO;
        C1907tw.OooO0Oo(textView2, "video");
        C1768q.OooO00o(textView2, 0L, new OooO0o(OooO0Oo, this));
        TextView textView3 = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(textView3, "column");
        C1768q.OooO00o(textView3, 0L, new OooO(OooO0Oo, this));
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        SgpActivitySearchBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        OooO0Oo.OooO.setTextColor(Color.parseColor("#53A063"));
        OooO0Oo.OooO0Oo.setTextColor(Color.parseColor("#707070"));
        RecyclerView recyclerView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOoo(), false, 4, null);
        OooO0Oo.OooO0oo.Oooo0(new OooOO0O());
        OooO0Oo.OooO0oo.Oooo00o(new OooOOO0());
    }

    public final SearchAdapter OooOOoo() {
        return (SearchAdapter) this.OooOO0O.getValue();
    }

    public final void OooOo00() {
        this.OooO0oO.clear();
        this.OooO0oO.put("page", Integer.valueOf(this.OooO));
        this.OooO0oO.put(CacheFileMetadataIndex.COLUMN_LENGTH, 10);
        this.OooO0oO.put("sort", 1);
        this.OooO0oO.put(AnimatedVectorDrawableCompat.TARGET, Integer.valueOf(this.OooO0oo));
        this.OooO0oO.put("conditions", this.OooOO0);
        OooO0o0().OooOOO(this.OooO0oO);
    }
}
