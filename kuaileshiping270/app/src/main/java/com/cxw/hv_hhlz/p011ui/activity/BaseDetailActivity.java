package com.cxw.hv_hhlz.p011ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_hhlz.adapter.ComicChapterAdapter;
import com.cxw.hv_hhlz.adapter.NovelChapterAdapter;
import com.cxw.hv_hhlz.bean.ComicChapterEntity;
import com.cxw.hv_hhlz.bean.NovelChapterEntity;
import com.cxw.hv_hhlz.databinding.HhlzActivityBaseDetailBinding;
import com.cxw.hv_hhlz.net.HhLzViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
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
import com.google.android.exoplayer2.util.C1440gs;
import com.google.android.exoplayer2.util.C1448h;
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

/* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity */
/* loaded from: classes4.dex */
public final class BaseDetailActivity extends BaseActivity<HhLzViewModel, HhlzActivityBaseDetailBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public int OooO0oo = 1;
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooOo.OooO0Oo);
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooOOO.OooO0Oo);
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooOOO0());
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(new OooOOOO());
    public final AbstractC1615ls OooOOO0 = C1687ns.OooO0O0(new OooOo00());

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            BaseDetailActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends NovelChapterEntity>> {

        /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2821OooO00o extends AbstractC1943uw implements AbstractC2015wv<NovelChapterEntity, C2122zs> {
            public C2821OooO00o() {
                super(1);
            }

            public final void OooO0O0(NovelChapterEntity novelChapterEntity) {
                C1907tw.OooO0o0(novelChapterEntity, "chapter");
                SmartRefreshLayout smartRefreshLayout = BaseDetailActivity.OooOO0O(BaseDetailActivity.this).OooO0oO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    BaseDetailActivity.this.OooOo0o().OoooOoo(novelChapterEntity.getChapter_list());
                } else if (novelChapterEntity.getChapter_list().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    BaseDetailActivity.this.OooOo0o().OooO0Oo(novelChapterEntity.getChapter_list());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(NovelChapterEntity novelChapterEntity) {
                OooO0O0(novelChapterEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<NovelChapterEntity> v0Var) {
            BaseDetailActivity baseDetailActivity = BaseDetailActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(baseDetailActivity, v0Var, new C2821OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends ComicChapterEntity>> {

        /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ComicChapterEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ComicChapterEntity comicChapterEntity) {
                C1907tw.OooO0o0(comicChapterEntity, "chapter");
                SmartRefreshLayout smartRefreshLayout = BaseDetailActivity.OooOO0O(BaseDetailActivity.this).OooO0oO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    BaseDetailActivity.this.OooOo00().OoooOoo(comicChapterEntity.getChapter_list());
                } else if (comicChapterEntity.getChapter_list().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    BaseDetailActivity.this.OooOo00().OooO0Oo(comicChapterEntity.getChapter_list());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ComicChapterEntity comicChapterEntity) {
                OooO0O0(comicChapterEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2822OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2822OooO0O0 OooO0Oo = new C2822OooO0O0();

            public C2822OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<ComicChapterEntity> v0Var) {
            BaseDetailActivity baseDetailActivity = BaseDetailActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(baseDetailActivity, v0Var, new OooO00o(), C2822OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooO0OO */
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
                BaseDetailActivity baseDetailActivity = BaseDetailActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("chapterId", ((NovelChapterEntity.Chapter) item).getChapter_id()), C1976vs.OooO00o("BookId", Integer.valueOf(BaseDetailActivity.this.OooOOoo()))};
                Intent intent = new Intent(baseDetailActivity, ReadNovelActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                baseDetailActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_hhlz.bean.NovelChapterEntity.Chapter");
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooO0o */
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
                BaseDetailActivity baseDetailActivity = BaseDetailActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ComicId", Integer.valueOf(baseDetailActivity.OooOo0())), C1976vs.OooO00o("chapterId", ((ComicChapterEntity.Chapter) item).getChapter_id())};
                Intent intent = new Intent(baseDetailActivity, ReadComicActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                baseDetailActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_hhlz.bean.ComicChapterEntity.Chapter");
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements AbstractC1404fr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            BaseDetailActivity.this.OooO0oo = 1;
            BaseDetailActivity.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O implements AbstractC1332dr {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            BaseDetailActivity.this.OooO0oo++;
            BaseDetailActivity.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOO extends AbstractC1943uw implements AbstractC1618lv<ComicChapterAdapter> {
        public static final OooOOO OooO0Oo = new OooOOO();

        public OooOOO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ComicChapterAdapter invoke() {
            return new ComicChapterAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOOO0() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(BaseDetailActivity.this.getIntent(), "BookId", null, 2, null);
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

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooOOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOOO extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOOOO() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(BaseDetailActivity.this.getIntent(), "ComicId", null, 2, null);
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

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooOo */
    /* loaded from: classes4.dex */
    public static final class OooOo extends AbstractC1943uw implements AbstractC1618lv<NovelChapterAdapter> {
        public static final OooOo OooO0Oo = new OooOo();

        public OooOo() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final NovelChapterAdapter invoke() {
            return new NovelChapterAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$OooOo00 */
    /* loaded from: classes4.dex */
    public static final class OooOo00 extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOo00() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(BaseDetailActivity.this.getIntent(), "cover", null, 2, null);
            return str != null ? str : "";
        }
    }

    public static final /* synthetic */ HhlzActivityBaseDetailBinding OooOO0O(BaseDetailActivity baseDetailActivity) {
        return baseDetailActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOOOO().observe(this, new OooO00o());
        OooO0o0().OooO0Oo().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0oO.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOo0o().OooooOo(new OooO0OO());
        OooOo00().OooooOo(new OooO0o());
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        HhlzActivityBaseDetailBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo().OooO0OO);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooOO0;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "title", null, 2, null));
        TextView textView2 = OooO0Oo.OooO0oo;
        C1907tw.OooO0Oo(textView2, DefaultDownloadIndex.COLUMN_STATE);
        textView2.setText((CharSequence) C2048xr.OooO0O0(getIntent(), NotificationCompat.CATEGORY_STATUS, null, 2, null));
        TextView textView3 = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(textView3, "description");
        textView3.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "description", null, 2, null));
        RequestManager with = Glide.with((FragmentActivity) this);
        with.load("HhLz" + OooOo0O()).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new C1440gs(20, 60))).into(OooO0Oo.OooO0Oo);
        RequestManager with2 = Glide.with((FragmentActivity) this);
        with2.load("HhLz" + OooOo0O()).into(OooO0Oo.OooO);
        RecyclerView recyclerView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, OooOo0() == 0 ? new LinearLayoutManager(this) : new GridLayoutManager(this, 3), OooOo0() == 0 ? OooOo0o() : OooOo00(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_hhlz.ui.activity.BaseDetailActivity$initView$$inlined$with$lambda$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                rect.top = C1448h.OooO00o(BaseDetailActivity.this, 8);
                if (BaseDetailActivity.this.OooOo0() != 0 && childAdapterPosition % 3 == 1) {
                    rect.left = C1448h.OooO00o(BaseDetailActivity.this, 2);
                    rect.right = C1448h.OooO00o(BaseDetailActivity.this, 2);
                }
            }
        });
        OooO0Oo.OooO0oO.Oooo0(new OooOO0());
        OooO0Oo.OooO0oO.Oooo00o(new OooOO0O());
    }

    public final int OooOOoo() {
        return ((Number) this.OooOO0O.getValue()).intValue();
    }

    public final void OooOo() {
        this.OooO0oO.clear();
        this.OooO0oO.put("page", Integer.valueOf(this.OooO0oo));
        if (OooOo0() == 0) {
            this.OooO0oO.put("book_id", Integer.valueOf(OooOOoo()));
            OooO0o0().OooOO0o(this.OooO0oO);
            return;
        }
        this.OooO0oO.put("comic_id", Integer.valueOf(OooOo0()));
        OooO0o0().OooO(this.OooO0oO);
    }

    public final int OooOo0() {
        return ((Number) this.OooOO0o.getValue()).intValue();
    }

    public final ComicChapterAdapter OooOo00() {
        return (ComicChapterAdapter) this.OooOO0.getValue();
    }

    public final String OooOo0O() {
        return (String) this.OooOOO0.getValue();
    }

    public final NovelChapterAdapter OooOo0o() {
        return (NovelChapterAdapter) this.OooO.getValue();
    }
}
