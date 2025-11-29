package com.cxw.hv_mmmh.p018ui.activity;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mmmh.adapter.ComicChapterTitleAdapter;
import com.cxw.hv_mmmh.adapter.ReadComicAdapter;
import com.cxw.hv_mmmh.bean.Comic;
import com.cxw.hv_mmmh.bean.ComicChapterEntity;
import com.cxw.hv_mmmh.bean.ComicUrlsEntity;
import com.cxw.hv_mmmh.databinding.MmmhActivityReadComicBinding;
import com.cxw.hv_mmmh.net.MmMhViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;

/* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity */
/* loaded from: classes5.dex */
public final class ReadComicActivity extends BaseActivity<MmMhViewModel, MmmhActivityReadComicBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(new OooOO0());
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooOO0O.OooO0Oo);
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<ComicChapterTitleAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ComicChapterTitleAdapter invoke() {
            return new ComicChapterTitleAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ComicChapterEntity>> {

        /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2918OooO00o extends AbstractC1943uw implements AbstractC2015wv<ComicChapterEntity, C2122zs> {
            public C2918OooO00o() {
                super(1);
            }

            public final void OooO0O0(ComicChapterEntity comicChapterEntity) {
                C1907tw.OooO0o0(comicChapterEntity, "c");
                ReadComicActivity.this.OooOOOO().OoooOoo(comicChapterEntity.getSuccess().getData());
                ReadComicActivity.this.OooO0o0().OooOOOo(ReadComicActivity.this.OooOOOo(), comicChapterEntity.getSuccess().getData().size());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ComicChapterEntity comicChapterEntity) {
                OooO0O0(comicChapterEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<ComicChapterEntity> v0Var) {
            ReadComicActivity readComicActivity = ReadComicActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(readComicActivity, v0Var, new C2918OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends ComicUrlsEntity>> {

        /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ComicUrlsEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ComicUrlsEntity comicUrlsEntity) {
                C1907tw.OooO0o0(comicUrlsEntity, WebvttCueParser.TAG_UNDERLINE);
                ReadComicActivity.this.OooOOo0().OoooOoo(comicUrlsEntity.getSuccess().getData());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ComicUrlsEntity comicUrlsEntity) {
                OooO0O0(comicUrlsEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2919OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2919OooO0O0 OooO0Oo = new C2919OooO0O0();

            public C2919OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<ComicUrlsEntity> v0Var) {
            ReadComicActivity readComicActivity = ReadComicActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(readComicActivity, v0Var, new OooO00o(), C2919OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "<anonymous parameter 0>");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            RecyclerView recyclerView = ReadComicActivity.OooOO0O(ReadComicActivity.this).OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "binding.chapterRv");
            if (recyclerView.getVisibility() == 0) {
                RecyclerView recyclerView2 = ReadComicActivity.OooOO0O(ReadComicActivity.this).OooO0O0;
                C1907tw.OooO0Oo(recyclerView2, "binding.chapterRv");
                C1768q.OooO0Oo(recyclerView2);
                return;
            }
            RecyclerView recyclerView3 = ReadComicActivity.OooOO0O(ReadComicActivity.this).OooO0O0;
            C1907tw.OooO0Oo(recyclerView3, "binding.chapterRv");
            C1768q.OooO0oo(recyclerView3);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                Comic comic = (Comic) item;
                ReadComicActivity.this.OooO0o0().OooOOOo(comic.getId(), comic.getPages());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmmh.bean.Comic");
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOO0() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(ReadComicActivity.this.getIntent(), "ComicId", null, 2, null);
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

    /* renamed from: com.cxw.hv_mmmh.ui.activity.ReadComicActivity$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<ReadComicAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ReadComicAdapter invoke() {
            return new ReadComicAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ MmmhActivityReadComicBinding OooOO0O(ReadComicActivity readComicActivity) {
        return readComicActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0o0().observe(this, new OooO00o());
        OooO0o0().OooO0oo().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooOOO(OooOOOo());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOo0().OooooOo(new OooO0OO());
        OooOOOO().OooooOo(new OooO0o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1387f8.OooO0o("点击弹出章节目录", new Object[0]);
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
        MmmhActivityReadComicBinding OooO0Oo = OooO0Oo();
        RecyclerView recyclerView = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "chapterRv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOOO(), false, 4, null);
        RecyclerView recyclerView2 = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView2, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView2, new LinearLayoutManager(this), OooOOo0(), false, 4, null);
    }

    public final ComicChapterTitleAdapter OooOOOO() {
        return (ComicChapterTitleAdapter) this.OooO.getValue();
    }

    public final int OooOOOo() {
        return ((Number) this.OooO0oO.getValue()).intValue();
    }

    public final ReadComicAdapter OooOOo0() {
        return (ReadComicAdapter) this.OooO0oo.getValue();
    }
}
