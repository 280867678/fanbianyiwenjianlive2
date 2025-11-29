package com.cxw.hv_hhlz.p011ui.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_hhlz.adapter.ReadComicAdapter;
import com.cxw.hv_hhlz.bean.ComicContentEntity;
import com.cxw.hv_hhlz.databinding.HhlzActivityReadComicBinding;
import com.cxw.hv_hhlz.net.HhLzViewModel;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.EnumC1682nn;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_hhlz.ui.activity.ReadComicActivity */
/* loaded from: classes4.dex */
public final class ReadComicActivity extends BaseActivity<HhLzViewModel, HhlzActivityReadComicBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooO0O0.OooO0Oo);

    /* renamed from: com.cxw.hv_hhlz.ui.activity.ReadComicActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ComicContentEntity>> {

        /* renamed from: com.cxw.hv_hhlz.ui.activity.ReadComicActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2825OooO00o extends AbstractC1943uw implements AbstractC2015wv<ComicContentEntity, C2122zs> {
            public C2825OooO00o() {
                super(1);
            }

            public final void OooO0O0(ComicContentEntity comicContentEntity) {
                C1907tw.OooO0o0(comicContentEntity, DefaultDataSource.SCHEME_CONTENT);
                ReadComicActivity.this.OooOO0o().OoooOoo(comicContentEntity.getImage_list());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ComicContentEntity comicContentEntity) {
                OooO0O0(comicContentEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_hhlz.ui.activity.ReadComicActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<ComicContentEntity> v0Var) {
            ReadComicActivity readComicActivity = ReadComicActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(readComicActivity, v0Var, new C2825OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.ReadComicActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<ReadComicAdapter> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ReadComicAdapter invoke() {
            return new ReadComicAdapter(0, 1, null);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0o0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooOOO0();
        OooO0Oo().OooO0O0.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.cxw.hv_hhlz.ui.activity.ReadComicActivity$initData$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                C1907tw.OooO0o0(recyclerView, "recyclerView");
                if (i == 0 || i == 1) {
                    ReadComicActivity.this.OooOO0o().Ooooooo(false);
                    RequestManager with = Glide.with((FragmentActivity) ReadComicActivity.this);
                    C1907tw.OooO0Oo(with, "Glide.with(this@ReadComicActivity)");
                    if (with.isPaused()) {
                        Glide.with((FragmentActivity) ReadComicActivity.this).resumeRequests();
                        return;
                    }
                    return;
                }
                ReadComicActivity.this.OooOO0o().Ooooooo(true);
            }
        });
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.OooOooo(EnumC1682nn.FLAG_HIDE_BAR);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "binding.rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOO0o(), false, 4, null);
    }

    public final ReadComicAdapter OooOO0o() {
        return (ReadComicAdapter) this.OooO0oo.getValue();
    }

    public final void OooOOO0() {
        this.OooO0oO.clear();
        Map<String, Object> map = this.OooO0oO;
        Object OooO0O02 = C2048xr.OooO0O0(getIntent(), "chapterId", null, 2, null);
        Object obj = "";
        if (OooO0O02 == null) {
            OooO0O02 = obj;
        }
        map.put("chapter_id", OooO0O02);
        Map<String, Object> map2 = this.OooO0oO;
        Object OooO0O03 = C2048xr.OooO0O0(getIntent(), "ComicId", null, 2, null);
        if (OooO0O03 != null) {
            obj = OooO0O03;
        }
        map2.put("comic_id", obj);
        OooO0o0().OooOO0(this.OooO0oO);
    }
}
