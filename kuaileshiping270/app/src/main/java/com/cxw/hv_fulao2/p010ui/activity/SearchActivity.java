package com.cxw.hv_fulao2.p010ui.activity;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_fulao2.adapter.VideosAdapter;
import com.cxw.hv_fulao2.bean.Video;
import com.cxw.hv_fulao2.bean.VideosEntity;
import com.cxw.hv_fulao2.databinding.Fl2ActivitySearchBinding;
import com.cxw.hv_fulao2.net.Fl2ViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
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
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1519j1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2024x3;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.gson.internal.bind.TypeAdapters;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity */
/* loaded from: classes4.dex */
public final class SearchActivity extends BaseActivity<Fl2ViewModel, Fl2ActivitySearchBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public int OooO0oo = 1;
    public String OooO = "";
    public String OooOO0 = "uncensored";
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooOOO.OooO0Oo);

    /* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ Fl2ActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(Fl2ActivitySearchBinding fl2ActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = fl2ActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0Oo.OooO0o0.setTextColor(Color.parseColor("#F3656E"));
            this.OooO0Oo.OooOO0O.setTextColor(Color.parseColor("#707070"));
            if (!(this.OooO0o0.OooO.length() == 0)) {
                this.OooO0o0.OooOO0 = "censored";
                SearchActivity.OooOO0O(this.OooO0o0).OooO.OooOO0();
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2814OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public C2814OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, "s");
                LinearLayout linearLayout = SearchActivity.OooOO0O(SearchActivity.this).OooOO0;
                C1907tw.OooO0Oo(linearLayout, "binding.tab");
                C1768q.OooO0oo(linearLayout);
                SmartRefreshLayout smartRefreshLayout = SearchActivity.OooOO0O(SearchActivity.this).OooO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    SearchActivity.this.OooOOoo().OoooOoo(videosEntity.getVideos());
                } else if (videosEntity.getVideos().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    SearchActivity.this.OooOOoo().OooO0Oo(videosEntity.getVideos());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideosEntity videosEntity) {
                OooO0O0(videosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<VideosEntity> v0Var) {
            SearchActivity searchActivity = SearchActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(searchActivity, v0Var, new C2814OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ Fl2ActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(Fl2ActivitySearchBinding fl2ActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = fl2ActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            SearchActivity searchActivity = this.OooO0o0;
            EditText editText = this.OooO0Oo.OooO0o;
            C1907tw.OooO0Oo(editText, "keyWord");
            searchActivity.OooO = editText.getText().toString();
            SearchActivity.OooOO0O(this.OooO0o0).OooO.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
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

    /* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ Fl2ActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(Fl2ActivitySearchBinding fl2ActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = fl2ActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0Oo.OooOO0O.setTextColor(Color.parseColor("#F3656E"));
            this.OooO0Oo.OooO0o0.setTextColor(Color.parseColor("#707070"));
            if (!(this.OooO0o0.OooO.length() == 0)) {
                this.OooO0o0.OooOO0 = "uncensored";
                SearchActivity.OooOO0O(this.OooO0o0).OooO.OooOO0();
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity$OooOO0 */
    /* loaded from: classes4.dex */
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
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", ((Video) item).getVideo_id())};
                Intent intent = new Intent(searchActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                searchActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_fulao2.bean.Video");
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O implements AbstractC1404fr {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO0oo = 1;
            SearchActivity.this.OooOo00();
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity$OooOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOO extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooOOO OooO0Oo = new OooOOO();

        public OooOOO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.activity.SearchActivity$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 implements AbstractC1332dr {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO0oo++;
            SearchActivity.this.OooOo00();
        }
    }

    public static final /* synthetic */ Fl2ActivitySearchBinding OooOO0O(SearchActivity searchActivity) {
        return searchActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().Oooo00O().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOoo().OooooOo(new OooOO0());
        Fl2ActivitySearchBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0oo;
        C1907tw.OooO0Oo(textView, "search");
        C1768q.OooO0O0(textView, 0L, new OooO0O0(OooO0Oo, this), 1, null);
        ImageView imageView = OooO0Oo.OooO0OO;
        C1907tw.OooO0Oo(imageView, "back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
        TextView textView2 = OooO0Oo.OooOO0O;
        C1907tw.OooO0Oo(textView2, "video");
        C1768q.OooO00o(textView2, 0L, new OooO0o(OooO0Oo, this));
        TextView textView3 = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(textView3, "column");
        C1768q.OooO00o(textView3, 0L, new OooO(OooO0Oo, this));
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        Fl2ActivitySearchBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0Oo);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        OooO0Oo.OooOO0O.setTextColor(Color.parseColor("#F3656E"));
        OooO0Oo.OooO0o0.setTextColor(Color.parseColor("#707070"));
        RecyclerView recyclerView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOoo(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_fulao2.ui.activity.SearchActivity$initView$1$1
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
        OooO0Oo.OooO.Oooo0(new OooOO0O());
        OooO0Oo.OooO.Oooo00o(new OooOOO0());
    }

    public final VideosAdapter OooOOoo() {
        return (VideosAdapter) this.OooOO0O.getValue();
    }

    public final void OooOo00() {
        this.OooO0oO.clear();
        this.OooO0oO.put("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
        Map<String, Object> map = this.OooO0oO;
        map.put("path", "v2/search/" + this.OooOO0 + WebvttCueParser.CHAR_SLASH + URLEncoder.encode(this.OooO, "utf-8"));
        this.OooO0oO.put("page", Integer.valueOf(this.OooO0oo));
        this.OooO0oO.put("category", 0);
        this.OooO0oO.put(TypeAdapters.C244827.MINUTE, 0);
        this.OooO0oO.put("type", 0);
        this.OooO0oO.put("cup", 0);
        this.OooO0oO.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO0o0().OooOOo(this.OooOO0, this.OooO, C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooO0oO)));
    }
}
