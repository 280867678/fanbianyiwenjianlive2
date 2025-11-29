package com.cxw.hv_m91.p016ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.versionedparcelable.ParcelUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_m91.adapter.VideosAdapter;
import com.cxw.hv_m91.databinding.M91ActivityAvSortBinding;
import com.cxw.hv_m91.net.M91ViewModel;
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
import com.google.android.exoplayer2.util.C1311d5;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1808r4;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2099z4;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.material.tabs.TabLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity */
/* loaded from: classes4.dex */
public final class AvSortActivity extends BaseActivity<M91ViewModel, M91ActivityAvSortBinding> {
    public C2099z4 OooO0oo;
    public final LinkedHashMap<String, Object> OooO0oO = new LinkedHashMap<>();
    public String OooO = "";
    public String OooOO0 = "";
    public String OooOO0O = "";
    public String OooOO0o = "";
    public String OooOOO0 = "";
    public final AbstractC1615ls OooOOO = C1687ns.OooO0O0(OooOo.OooO0Oo);

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ M91ActivityAvSortBinding OooO0Oo;
        public final /* synthetic */ AvSortActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(M91ActivityAvSortBinding m91ActivityAvSortBinding, AvSortActivity avSortActivity) {
            super(1);
            this.OooO0Oo = m91ActivityAvSortBinding;
            this.OooO0o0 = avSortActivity;
        }

        public final void OooO0O0(int i) {
            AvSortActivity avSortActivity = this.OooO0o0;
            avSortActivity.OooOO0o = AvSortActivity.OooOO0o(avSortActivity).OooO0OO().get(i).OooO0O0();
            this.OooO0Oo.OooO.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends C2099z4>> {

        /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2884OooO00o extends AbstractC1943uw implements AbstractC2015wv<C2099z4, C2122zs> {
            public C2884OooO00o() {
                super(1);
            }

            public final void OooO0O0(C2099z4 z4Var) {
                C1907tw.OooO0o0(z4Var, "l");
                AvSortActivity.this.OooO0oo = z4Var;
                AvSortActivity.this.OooOO0 = z4Var.OooO0Oo().get(0).OooO0O0();
                AvSortActivity.this.OooOO0O = z4Var.OooO0O0().get(0).OooO0O0();
                AvSortActivity.this.OooOO0o = z4Var.OooO0OO().get(0).OooO0O0();
                AvSortActivity.this.OooOOO0 = z4Var.OooO0Oo().get(0).OooO0O0();
                M91ActivityAvSortBinding OooOO0O = AvSortActivity.OooOO0O(AvSortActivity.this);
                for (C2099z4.OooO0o oooO0o : z4Var.OooO0Oo()) {
                    TabLayout tabLayout = OooOO0O.OooO0oo;
                    tabLayout.addTab(tabLayout.newTab().setText(oooO0o.OooO00o()));
                }
                for (C2099z4.OooO0OO oooO0OO : z4Var.OooO0OO()) {
                    TabLayout tabLayout2 = OooOO0O.OooO0o;
                    tabLayout2.addTab(tabLayout2.newTab().setText(oooO0OO.OooO00o()));
                }
                for (C2099z4.OooO0O0 oooO0O0 : z4Var.OooO0O0()) {
                    TabLayout tabLayout3 = OooOO0O.OooO0o0;
                    tabLayout3.addTab(tabLayout3.newTab().setText(oooO0O0.OooO00o()));
                }
                for (C2099z4.OooO00o oooO00o : z4Var.OooO00o()) {
                    TabLayout tabLayout4 = OooOO0O.OooO0Oo;
                    tabLayout4.addTab(tabLayout4.newTab().setText(oooO00o.OooO00o()));
                }
                OooOO0O.OooO.OooOO0();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C2099z4 z4Var) {
                OooO0O0(z4Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<C2099z4> v0Var) {
            AvSortActivity avSortActivity = AvSortActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(avSortActivity, v0Var, new C2884OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends C1808r4>> {

        /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<C1808r4, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(C1808r4 r4Var) {
                C1907tw.OooO0o0(r4Var, ParcelUtils.INNER_BUNDLE_KEY);
                AvSortActivity.this.OooO = r4Var.OooO00o();
                SmartRefreshLayout smartRefreshLayout = AvSortActivity.OooOO0O(AvSortActivity.this).OooO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideosAdapter OooOo0 = AvSortActivity.this.OooOo0();
                    List<C1311d5> OooO0O0 = r4Var.OooO0O0();
                    ArrayList arrayList = new ArrayList();
                    for (T t : OooO0O0) {
                        String OooO0O02 = ((C1311d5) t).OooO0O0();
                        if (!(OooO0O02 == null || OooO0O02.length() == 0)) {
                            arrayList.add(t);
                        }
                    }
                    OooOo0.OoooOoo(arrayList);
                } else if (r4Var.OooO0O0().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VideosAdapter OooOo02 = AvSortActivity.this.OooOo0();
                    List<C1311d5> OooO0O03 = r4Var.OooO0O0();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : OooO0O03) {
                        String OooO0O04 = ((C1311d5) t2).OooO0O0();
                        if (!(OooO0O04 == null || OooO0O04.length() == 0)) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOo02.OooO0Oo(arrayList2);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C1808r4 r4Var) {
                OooO0O0(r4Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2885OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2885OooO0O0 OooO0Oo = new C2885OooO0O0();

            public C2885OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<C1808r4> v0Var) {
            AvSortActivity avSortActivity = AvSortActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(avSortActivity, v0Var, new OooO00o(), C2885OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            AvSortActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ M91ActivityAvSortBinding OooO0Oo;
        public final /* synthetic */ AvSortActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(M91ActivityAvSortBinding m91ActivityAvSortBinding, AvSortActivity avSortActivity) {
            super(1);
            this.OooO0Oo = m91ActivityAvSortBinding;
            this.OooO0o0 = avSortActivity;
        }

        public final void OooO0O0(int i) {
            AvSortActivity avSortActivity = this.OooO0o0;
            avSortActivity.OooOOO0 = AvSortActivity.OooOO0o(avSortActivity).OooO0Oo().get(i).OooO0O0();
            this.OooO0Oo.OooO.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ M91ActivityAvSortBinding OooO0Oo;
        public final /* synthetic */ AvSortActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0(M91ActivityAvSortBinding m91ActivityAvSortBinding, AvSortActivity avSortActivity) {
            super(1);
            this.OooO0Oo = m91ActivityAvSortBinding;
            this.OooO0o0 = avSortActivity;
        }

        public final void OooO0O0(int i) {
            AvSortActivity avSortActivity = this.OooO0o0;
            avSortActivity.OooOO0O = AvSortActivity.OooOO0o(avSortActivity).OooO0O0().get(i).OooO0O0();
            this.OooO0Oo.OooO.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ M91ActivityAvSortBinding OooO0Oo;
        public final /* synthetic */ AvSortActivity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0O(M91ActivityAvSortBinding m91ActivityAvSortBinding, AvSortActivity avSortActivity) {
            super(1);
            this.OooO0Oo = m91ActivityAvSortBinding;
            this.OooO0o0 = avSortActivity;
        }

        public final void OooO0O0(int i) {
            AvSortActivity avSortActivity = this.OooO0o0;
            avSortActivity.OooOO0 = AvSortActivity.OooOO0o(avSortActivity).OooO00o().get(i).OooO0O0();
            this.OooO0Oo.OooO.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOO implements oOO {
        public OooOOO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                AvSortActivity avSortActivity = AvSortActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("SnsId", ((C1311d5) item).OooO0O0())};
                Intent intent = new Intent(avSortActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                avSortActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.VideosEntity");
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooOOO0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            AvSortActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooOOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOOO implements AbstractC1404fr {
        public OooOOOO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AvSortActivity.this.OooO = "";
            AvSortActivity.this.OooOo0O();
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooOo */
    /* loaded from: classes4.dex */
    public static final class OooOo extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooOo OooO0Oo = new OooOo();

        public OooOo() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.activity.AvSortActivity$OooOo00 */
    /* loaded from: classes4.dex */
    public static final class OooOo00 implements AbstractC1332dr {
        public OooOo00() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AvSortActivity.this.OooOo0O();
        }
    }

    public static final /* synthetic */ M91ActivityAvSortBinding OooOO0O(AvSortActivity avSortActivity) {
        return avSortActivity.OooO0Oo();
    }

    public static final /* synthetic */ C2099z4 OooOO0o(AvSortActivity avSortActivity) {
        C2099z4 z4Var = avSortActivity.OooO0oo;
        if (z4Var != null) {
            return z4Var;
        }
        C1907tw.OooOo00("labelsSort");
        throw null;
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOO0().observe(this, new OooO00o());
        OooO0o0().OooO0OO().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooOoo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooOOO0(), 1, null);
        OooOo0().OooooOo(new OooOOO());
        if (this.OooO0oo == null) {
            M91ActivityAvSortBinding OooO0Oo = OooO0Oo();
            ImageView imageView2 = OooO0Oo.OooO0O0;
            C1907tw.OooO0Oo(imageView2, "back");
            C1768q.OooO0O0(imageView2, 0L, new OooO0OO(), 1, null);
            TabLayout tabLayout = OooO0Oo.OooO0oo;
            C1907tw.OooO0Oo(tabLayout, "sort");
            CustomViewExtKt.OooO00o(tabLayout, new OooO0o(OooO0Oo, this));
            TabLayout tabLayout2 = OooO0Oo.OooO0o;
            C1907tw.OooO0Oo(tabLayout2, "coded");
            CustomViewExtKt.OooO00o(tabLayout2, new OooO(OooO0Oo, this));
            TabLayout tabLayout3 = OooO0Oo.OooO0o0;
            C1907tw.OooO0Oo(tabLayout3, "chinese");
            CustomViewExtKt.OooO00o(tabLayout3, new OooOO0(OooO0Oo, this));
            TabLayout tabLayout4 = OooO0Oo.OooO0Oo;
            C1907tw.OooO0Oo(tabLayout4, "category");
            CustomViewExtKt.OooO00o(tabLayout4, new OooOO0O(OooO0Oo, this));
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        M91ActivityAvSortBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOo0(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_m91.ui.activity.AvSortActivity$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) % 2 != 0) {
                    rect.left = C1257bp.OooO0O0(3);
                } else {
                    rect.right = C1257bp.OooO0O0(3);
                }
            }
        });
        OooO0Oo.OooO.Oooo0(new OooOOOO());
        OooO0Oo.OooO.Oooo00o(new OooOo00());
    }

    public final VideosAdapter OooOo0() {
        return (VideosAdapter) this.OooOOO.getValue();
    }

    public final void OooOo0O() {
        this.OooO0oO.clear();
        this.OooO0oO.put("category_type", this.OooOO0);
        this.OooO0oO.put("chinese_type", this.OooOO0O);
        this.OooO0oO.put("coded_type", this.OooOO0o);
        if (this.OooO.length() > 0) {
            this.OooO0oO.put("cursor", this.OooO);
        }
        this.OooO0oO.put("is_home_flow", Boolean.FALSE);
        this.OooO0oO.put("sort_type", this.OooOOO0);
        OooO0o0().OooOOO(this.OooO0oO);
    }
}
