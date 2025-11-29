package com.cxw.hv_mmsh.p019ui.activity;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mmsh.adapter.VideosAdapter;
import com.cxw.hv_mmsh.bean.Video;
import com.cxw.hv_mmsh.bean.VideosEntity;
import com.cxw.hv_mmsh.databinding.MmspActivitySearchBinding;
import com.cxw.hv_mmsh.net.MmSpViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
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

/* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity */
/* loaded from: classes5.dex */
public final class SearchActivity extends BaseActivity<MmSpViewModel, MmspActivitySearchBinding> {
    public int OooO;
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOOO.OooO0Oo);
    public String OooO0oo = "";
    public int OooOO0 = 1;

    /* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ MmspActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(MmspActivitySearchBinding mmspActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = mmspActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0o0.OooOO0 = 2;
            SearchActivity searchActivity = this.OooO0o0;
            searchActivity.OooOo0(searchActivity.OooOO0);
            SearchActivity searchActivity2 = this.OooO0o0;
            EditText editText = this.OooO0Oo.OooO0Oo;
            C1907tw.OooO0Oo(editText, "keyWord");
            searchActivity2.OooO0oo = editText.getText().toString();
            SearchActivity.OooOO0O(this.OooO0o0).OooO0oo.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideosEntity>> {

        /* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2928OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideosEntity, C2122zs> {
            public C2928OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideosEntity videosEntity) {
                C1907tw.OooO0o0(videosEntity, "h");
                SearchActivity.this.OooO = ((Video) C1832rt.OooOOo0(videosEntity.getVideo())).getVideoId();
                SmartRefreshLayout smartRefreshLayout = SearchActivity.OooOO0O(SearchActivity.this).OooO0oo;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    SearchActivity.this.OooOo00().OoooOoo(videosEntity.getVideo());
                } else if (videosEntity.getVideo().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    SearchActivity.this.OooOo00().OooO0Oo(videosEntity.getVideo());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideosEntity videosEntity) {
                OooO0O0(videosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<VideosEntity> v0Var) {
            SearchActivity searchActivity = SearchActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(searchActivity, v0Var, new C2928OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity$OooO0O0 */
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

    /* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ MmspActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(MmspActivitySearchBinding mmspActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = mmspActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            SearchActivity searchActivity = this.OooO0o0;
            EditText editText = this.OooO0Oo.OooO0Oo;
            C1907tw.OooO0Oo(editText, "keyWord");
            searchActivity.OooO0oo = editText.getText().toString();
            SearchActivity.OooOO0O(this.OooO0o0).OooO0oo.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ MmspActivitySearchBinding OooO0Oo;
        public final /* synthetic */ SearchActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(MmspActivitySearchBinding mmspActivitySearchBinding, SearchActivity searchActivity) {
            super(1);
            this.OooO0Oo = mmspActivitySearchBinding;
            this.OooO0o0 = searchActivity;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0o0.OooOO0 = 1;
            SearchActivity searchActivity = this.OooO0o0;
            searchActivity.OooOo0(searchActivity.OooOO0);
            SearchActivity searchActivity2 = this.OooO0o0;
            EditText editText = this.OooO0Oo.OooO0Oo;
            C1907tw.OooO0Oo(editText, "keyWord");
            searchActivity2.OooO0oo = editText.getText().toString();
            SearchActivity.OooOO0O(this.OooO0o0).OooO0oo.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity$OooOO0 */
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
                Video video = (Video) item;
                if (SearchActivity.this.OooOO0 == 2) {
                    SearchActivity searchActivity = SearchActivity.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", Integer.valueOf(video.getVideoId()))};
                    Intent intent = new Intent(searchActivity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    searchActivity.startActivity(intent);
                    return;
                }
                SearchActivity searchActivity2 = SearchActivity.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("Videos", baseQuickAdapter.OooOOoo()), C1976vs.OooO00o("PageIndex", Integer.valueOf(i))};
                Intent intent2 = new Intent(searchActivity2, TikTokActivity.class);
                C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 2));
                searchActivity2.startActivity(intent2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmsh.bean.Video");
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O implements AbstractC1404fr {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO = 0;
            SearchActivity.this.OooO0o0().OooOO0O(SearchActivity.this.OooO0oo, SearchActivity.this.OooO, SearchActivity.this.OooOO0);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity$OooOOO */
    /* loaded from: classes5.dex */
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

    /* renamed from: com.cxw.hv_mmsh.ui.activity.SearchActivity$OooOOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOOO0 implements AbstractC1332dr {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchActivity.this.OooO0o0().OooOO0O(SearchActivity.this.OooO0oo, SearchActivity.this.OooO, SearchActivity.this.OooOO0);
        }
    }

    public static final /* synthetic */ MmspActivitySearchBinding OooOO0O(SearchActivity searchActivity) {
        return searchActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOOoo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        MmspActivitySearchBinding OooO0Oo = OooO0Oo();
        ImageView imageView = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(imageView, "back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        TextView textView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(textView, "search");
        C1768q.OooO0O0(textView, 0L, new OooO0OO(OooO0Oo, this), 1, null);
        TextView textView2 = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView2, "smallVideo");
        C1768q.OooO0O0(textView2, 0L, new OooO0o(OooO0Oo, this), 1, null);
        TextView textView3 = OooO0Oo.OooO;
        C1907tw.OooO0Oo(textView3, "video");
        C1768q.OooO0O0(textView3, 0L, new OooO(OooO0Oo, this), 1, null);
        OooOo00().OooooOo(new OooOO0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        MmspActivitySearchBinding OooO0Oo = OooO0Oo();
        OooOo0(this.OooOO0);
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOo00(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mmsh.ui.activity.SearchActivity$initView$1$1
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
        OooO0Oo.OooO0oo.Oooo0(new OooOO0O());
        OooO0Oo.OooO0oo.Oooo00o(new OooOOO0());
    }

    public final void OooOo0(int i) {
        MmspActivitySearchBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "smallVideo");
        textView.setText("小视频");
        TextView textView2 = OooO0Oo.OooO;
        C1907tw.OooO0Oo(textView2, "video");
        textView2.setText("视频");
        if (i == 1) {
            OooO0Oo.OooO0oO.setTextColor(Color.parseColor("#FABBCB"));
            OooO0Oo.OooO.setTextColor(Color.parseColor("#333333"));
            return;
        }
        OooO0Oo.OooO0oO.setTextColor(Color.parseColor("#333333"));
        OooO0Oo.OooO.setTextColor(Color.parseColor("#FABBCB"));
    }

    public final VideosAdapter OooOo00() {
        return (VideosAdapter) this.OooO0oO.getValue();
    }
}
