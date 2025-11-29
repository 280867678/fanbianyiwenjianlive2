package com.cxw.hv_lusir.p015ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lusir.adapter.AvSortDetailAdapter;
import com.cxw.hv_lusir.bean.BaseEntity;
import com.cxw.hv_lusir.databinding.LusirActivityAuthorDetailBinding;
import com.cxw.hv_lusir.net.LuSirViewModel;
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
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity */
/* loaded from: classes4.dex */
public final class AuthorDetailActivity extends BaseActivity<LuSirViewModel, LusirActivityAuthorDetailBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooOOO0.OooO0Oo);
    public int OooO = 1;
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooOO0O());
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooOO0());

    /* renamed from: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AuthorDetailActivity.this.OooO++;
            AuthorDetailActivity.this.OooOOoo();
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends BaseEntity>> {

        /* renamed from: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2873OooO00o extends AbstractC1943uw implements AbstractC2015wv<BaseEntity, C2122zs> {
            public C2873OooO00o() {
                super(1);
            }

            public final void OooO0O0(BaseEntity baseEntity) {
                C1907tw.OooO0o0(baseEntity, "T");
                SmartRefreshLayout smartRefreshLayout = AuthorDetailActivity.OooOO0O(AuthorDetailActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    AvSortDetailAdapter OooOOo = AuthorDetailActivity.this.OooOOo();
                    List<BaseEntity.C1010T> data = baseEntity.getData();
                    ArrayList arrayList = new ArrayList();
                    for (T t : data) {
                        if (!C1907tw.OooO00o(((BaseEntity.C1010T) t).getV_ext(), "ads")) {
                            arrayList.add(t);
                        }
                    }
                    OooOOo.OoooOoo(arrayList);
                } else if (AuthorDetailActivity.this.OooO == baseEntity.getPage().getPagesize()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    AvSortDetailAdapter OooOOo2 = AuthorDetailActivity.this.OooOOo();
                    List<BaseEntity.C1010T> data2 = baseEntity.getData();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : data2) {
                        if (!C1907tw.OooO00o(((BaseEntity.C1010T) t2).getV_ext(), "ads")) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOOo2.OoooOoo(arrayList2);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(BaseEntity baseEntity) {
                OooO0O0(baseEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<BaseEntity> v0Var) {
            AuthorDetailActivity authorDetailActivity = AuthorDetailActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(authorDetailActivity, v0Var, new C2873OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements oOO {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                BaseEntity.C1010T t = (BaseEntity.C1010T) item;
                AuthorDetailActivity authorDetailActivity = AuthorDetailActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("id", Integer.valueOf(t.getId())), C1976vs.OooO00o("VideoType", "av"), C1976vs.OooO00o("thumb", t.getCover_full())};
                Intent intent = new Intent(authorDetailActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                authorDetailActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lusir.bean.BaseEntity.T");
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            AuthorDetailActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AuthorDetailActivity.this.OooO = 1;
            AuthorDetailActivity.this.OooOOoo();
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooOO0() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(AuthorDetailActivity.this.getIntent(), "AuthorId", null, 2, null);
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

    /* renamed from: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(AuthorDetailActivity.this.getIntent(), "AuthorName", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC1618lv<AvSortDetailAdapter> {
        public static final OooOOO0 OooO0Oo = new OooOOO0();

        public OooOOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final AvSortDetailAdapter invoke() {
            return new AvSortDetailAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ LusirActivityAuthorDetailBinding OooOO0O(AuthorDetailActivity authorDetailActivity) {
        return authorDetailActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0o().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOo().OooooOo(new OooO0O0());
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        LusirActivityAuthorDetailBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo().OooO0Oo;
        C1907tw.OooO0Oo(textView, "binding.name");
        textView.setText(OooOOo0());
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Oooooo(true);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOo(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_lusir.ui.activity.AuthorDetailActivity$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                rect.top = C1257bp.OooO0O0(8);
                if (recyclerView2.getChildAdapterPosition(view) % 2 == 0) {
                    rect.right = C1257bp.OooO0O0(2);
                } else {
                    rect.left = C1257bp.OooO0O0(2);
                }
            }
        });
        OooO0Oo.OooO0o.Oooo0(new OooO0o());
        OooO0Oo.OooO0o.Oooo00o(new OooO());
    }

    public final int OooOOOo() {
        return ((Number) this.OooOO0O.getValue()).intValue();
    }

    public final AvSortDetailAdapter OooOOo() {
        return (AvSortDetailAdapter) this.OooO0oo.getValue();
    }

    public final String OooOOo0() {
        return (String) this.OooOO0.getValue();
    }

    public final void OooOOoo() {
        this.OooO0oO.clear();
        this.OooO0oO.put("mod", "actor");
        this.OooO0oO.put("code", "eq");
        this.OooO0oO.put("id", Integer.valueOf(OooOOOo()));
        this.OooO0oO.put("actor", OooOOo0());
        this.OooO0oO.put("page", Integer.valueOf(this.OooO));
        OooO0o0().OooO0o0(this.OooO0oO, 0);
    }
}
