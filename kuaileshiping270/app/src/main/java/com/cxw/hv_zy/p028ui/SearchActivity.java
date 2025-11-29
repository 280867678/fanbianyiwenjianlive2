package com.cxw.hv_zy.p028ui;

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
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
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

/* renamed from: com.cxw.hv_zy.ui.SearchActivity */
/* loaded from: classes6.dex */
public final class SearchActivity extends BaseActivity<ZYViewModel, BaseSearchLayoutBinding> {
    public int OooO;
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOO0O.OooO0Oo);
    public String OooO0oo = "";

    /* renamed from: com.cxw.hv_zy.ui.SearchActivity$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO implements AbstractC1404fr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO = 0;
            SearchActivity.this.OooO0o0().OooOOOo(SearchActivity.this.OooO0oo, SearchActivity.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.SearchActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_zy.ui.SearchActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C3003OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public C3003OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, "h");
                SearchActivity.this.OooO = ((Video) C1832rt.OooOOo0(videosEntity.getList())).getVideoId();
                SmartRefreshLayout smartRefreshLayout = SearchActivity.OooOO0O(SearchActivity.this).OooO0oO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    SearchActivity.this.OooOOo0().OoooOoo(videosEntity.getList());
                } else if (videosEntity.getList().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    SearchActivity.this.OooOOo0().OooO0Oo(videosEntity.getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideosEntity videosEntity) {
                OooO0O0(videosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zy.ui.SearchActivity$OooO00o$OooO0O0 */
        /* loaded from: classes6.dex */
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
        public final void onChanged(AbstractC1948v0<VideosEntity> v0Var) {
            SearchActivity searchActivity = SearchActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(searchActivity, v0Var, new C3003OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.SearchActivity$OooO0O0 */
    /* loaded from: classes6.dex */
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

    /* renamed from: com.cxw.hv_zy.ui.SearchActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ BaseSearchLayoutBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(BaseSearchLayoutBinding baseSearchLayoutBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = baseSearchLayoutBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            SearchActivity searchActivity = this.OooO0o0;
            EditText editText = this.OooO0Oo.OooO0Oo;
            C1907tw.OooO0Oo(editText, "keyWord");
            searchActivity.OooO0oo = editText.getText().toString();
            SearchActivity.OooOO0O(this.OooO0o0).OooO0oO.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.SearchActivity$OooO0o */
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
                SearchActivity searchActivity = SearchActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", Integer.valueOf(((Video) item).getVideoId()))};
                Intent intent = new Intent(searchActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                searchActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zy.bean.Video");
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.SearchActivity$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 implements AbstractC1332dr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO0o0().OooOOOo(SearchActivity.this.OooO0oo, SearchActivity.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.SearchActivity$OooOO0O */
    /* loaded from: classes6.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseSearchLayoutBinding OooOO0O(SearchActivity searchActivity) {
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
        BaseSearchLayoutBinding OooO0Oo = OooO0Oo();
        ImageView imageView = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(imageView, "back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        TextView textView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(textView, "search");
        C1768q.OooO0O0(textView, 0L, new OooO0OO(OooO0Oo, this), 1, null);
        OooOOo0().OooooOo(new OooO0o());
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

    public final VideosAdapter OooOOo0() {
        return (VideosAdapter) this.OooO0oO.getValue();
    }
}
