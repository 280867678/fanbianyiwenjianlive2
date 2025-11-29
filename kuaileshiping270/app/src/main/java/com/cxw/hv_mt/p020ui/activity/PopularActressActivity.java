package com.cxw.hv_mt.p020ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BaseTitleRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$layout;
import com.cxw.hv_mt.adapter.ActressAdapter;
import com.cxw.hv_mt.adapter.ActressHeaderAdapter;
import com.cxw.hv_mt.bean.PopularActressEntity;
import com.cxw.hv_mt.net.MtViewModel;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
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
import java.util.Arrays;

/* renamed from: com.cxw.hv_mt.ui.activity.PopularActressActivity */
/* loaded from: classes5.dex */
public final class PopularActressActivity extends BaseActivity<MtViewModel, BaseTitleRvLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooOO0O.OooO0Oo);

    /* renamed from: com.cxw.hv_mt.ui.activity.PopularActressActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements oOO {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                PopularActressEntity.Featured featured = (PopularActressEntity.Featured) item;
                PopularActressActivity popularActressActivity = PopularActressActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("contentId", Integer.valueOf(featured.getContentId())), C1976vs.OooO00o("name", featured.getContentName())};
                Intent intent = new Intent(popularActressActivity, SectionMoreActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                popularActressActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mt.bean.PopularActressEntity.Featured");
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.PopularActressActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends PopularActressEntity>> {

        /* renamed from: com.cxw.hv_mt.ui.activity.PopularActressActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2934OooO00o extends AbstractC1943uw implements AbstractC2015wv<PopularActressEntity, C2122zs> {
            public C2934OooO00o() {
                super(1);
            }

            public final void OooO0O0(PopularActressEntity popularActressEntity) {
                C1907tw.OooO0o0(popularActressEntity, TtmlNode.TAG_P);
                PopularActressActivity.OooOO0O(PopularActressActivity.this).OooO0o.OooOOo0();
                PopularActressActivity.this.OooOOO().OoooOoo(popularActressEntity.getAllContentList());
                PopularActressActivity.this.OooOOOO().OoooOoo(popularActressEntity.getFeaturedList());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PopularActressEntity popularActressEntity) {
                OooO0O0(popularActressEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mt.ui.activity.PopularActressActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<PopularActressEntity> v0Var) {
            PopularActressActivity popularActressActivity = PopularActressActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(popularActressActivity, v0Var, new C2934OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.PopularActressActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            PopularActressActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.PopularActressActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                PopularActressEntity.AllContent allContent = (PopularActressEntity.AllContent) item;
                PopularActressActivity popularActressActivity = PopularActressActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("contentId", Integer.valueOf(allContent.getContentId())), C1976vs.OooO00o("name", allContent.getContentName())};
                Intent intent = new Intent(popularActressActivity, SectionMoreActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                popularActressActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mt.bean.PopularActressEntity.AllContent");
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.PopularActressActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            PopularActressActivity.this.OooO0o0().OooO0Oo();
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.PopularActressActivity$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<ActressAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActressAdapter invoke() {
            return new ActressAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.PopularActressActivity$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<ActressHeaderAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActressHeaderAdapter invoke() {
            return new ActressHeaderAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(PopularActressActivity popularActressActivity) {
        return popularActressActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOo00().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        OooOOO().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText("女优列表");
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 4), OooOOO(), false, 4, null);
        OooO0Oo.OooO0o.OooOooO(false);
        OooO0Oo.OooO0o.Oooo0(new OooO0o());
        if (OooOOO().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.base_rv_layout;
            RecyclerView recyclerView2 = OooO0Oo.OooO0o0;
            C1907tw.OooO0Oo(recyclerView2, "rv");
            ViewParent parent = recyclerView2.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                RecyclerView recyclerView3 = (RecyclerView) inflate.findViewById(R$id.f795rv);
                C1907tw.OooO0Oo(recyclerView3, "headerRv");
                CustomViewExtKt.OooO0Oo(recyclerView3, new LinearLayoutManager(this), OooOOOO(), false, 4, null);
                OooOOOO().OooooOo(new OooO());
                ActressAdapter OooOOO = OooOOO();
                C1907tw.OooO0Oo(inflate, TtmlNode.TAG_HEAD);
                BaseQuickAdapter.OooO0o(OooOOO, inflate, 0, 0, 6, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    public final ActressAdapter OooOOO() {
        return (ActressAdapter) this.OooO0oO.getValue();
    }

    public final ActressHeaderAdapter OooOOOO() {
        return (ActressHeaderAdapter) this.OooO0oo.getValue();
    }
}
