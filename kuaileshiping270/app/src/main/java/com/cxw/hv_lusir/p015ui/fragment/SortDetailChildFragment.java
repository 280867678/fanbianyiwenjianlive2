package com.cxw.hv_lusir.p015ui.fragment;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lusir.adapter.AvSortDetailAdapter;
import com.cxw.hv_lusir.bean.BaseEntity;
import com.cxw.hv_lusir.net.LuSirViewModel;
import com.cxw.hv_lusir.p015ui.activity.PlayVideoActivity;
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
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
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

/* renamed from: com.cxw.hv_lusir.ui.fragment.SortDetailChildFragment */
/* loaded from: classes4.dex */
public final class SortDetailChildFragment extends BaseFragment<LuSirViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOOO = new OooO00o(null);
    public int OooOO0O;
    public boolean OooOO0o;
    public final Map<String, Object> OooO = new LinkedHashMap();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO.OooO0Oo);
    public int OooOOO0 = 1;
    public String OooOOO = "";

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SortDetailChildFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<AvSortDetailAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final AvSortDetailAdapter invoke() {
            return new AvSortDetailAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SortDetailChildFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final SortDetailChildFragment OooO00o(int i, String str, boolean z) {
            C1907tw.OooO0o0(str, "tag");
            SortDetailChildFragment sortDetailChildFragment = new SortDetailChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            bundle.putString("Tag", str);
            bundle.putBoolean("Type", z);
            C2122zs zsVar = C2122zs.OooO00o;
            sortDetailChildFragment.setArguments(bundle);
            return sortDetailChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SortDetailChildFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends BaseEntity>> {

        /* renamed from: com.cxw.hv_lusir.ui.fragment.SortDetailChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<BaseEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(BaseEntity baseEntity) {
                C1907tw.OooO0o0(baseEntity, "T");
                SmartRefreshLayout smartRefreshLayout = SortDetailChildFragment.OooOOo0(SortDetailChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    AvSortDetailAdapter OooOo0O = SortDetailChildFragment.this.OooOo0O();
                    List<BaseEntity.C1010T> data = baseEntity.getData();
                    ArrayList arrayList = new ArrayList();
                    for (T t : data) {
                        if (!C1907tw.OooO00o(((BaseEntity.C1010T) t).getV_ext(), "ads")) {
                            arrayList.add(t);
                        }
                    }
                    OooOo0O.OoooOoo(arrayList);
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    AvSortDetailAdapter OooOo0O2 = SortDetailChildFragment.this.OooOo0O();
                    List<BaseEntity.C1010T> data2 = baseEntity.getData();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : data2) {
                        if (!C1907tw.OooO00o(((BaseEntity.C1010T) t2).getV_ext(), "ads")) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOo0O2.OooO0Oo(arrayList2);
                } else if (SortDetailChildFragment.this.OooOOO0 == baseEntity.getPage().getPagesize()) {
                    smartRefreshLayout.OooOOOo();
                } else {
                    AvSortDetailAdapter OooOo0O3 = SortDetailChildFragment.this.OooOo0O();
                    List<BaseEntity.C1010T> data3 = baseEntity.getData();
                    ArrayList arrayList3 = new ArrayList();
                    for (T t3 : data3) {
                        if (!C1907tw.OooO00o(((BaseEntity.C1010T) t3).getV_ext(), "ads")) {
                            arrayList3.add(t3);
                        }
                    }
                    OooOo0O3.OoooOoo(arrayList3);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(BaseEntity baseEntity) {
                OooO0O0(baseEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lusir.ui.fragment.SortDetailChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2881OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2881OooO0O0 OooO0Oo = new C2881OooO0O0();

            public C2881OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<BaseEntity> v0Var) {
            SortDetailChildFragment sortDetailChildFragment = SortDetailChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(sortDetailChildFragment, v0Var, new OooO00o(), C2881OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SortDetailChildFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SortDetailChildFragment.this.OooOOO0 = 1;
            SortDetailChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SortDetailChildFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SortDetailChildFragment.this.OooOOO0++;
            SortDetailChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SortDetailChildFragment$OooOO0 */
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
                BaseEntity.C1010T t = (BaseEntity.C1010T) item;
                SortDetailChildFragment sortDetailChildFragment = SortDetailChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("id", Integer.valueOf(t.getId())), C1976vs.OooO00o("VideoType", "av"), C1976vs.OooO00o("thumb", t.getCover_full())};
                FragmentActivity activity = sortDetailChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lusir.bean.BaseEntity.T");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(SortDetailChildFragment sortDetailChildFragment) {
        return sortDetailChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0o().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo0O(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_lusir.ui.fragment.SortDetailChildFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                rect.top = C1257bp.OooO0O0(8);
                if (recyclerView2.getChildAdapterPosition(view) % 2 == 0) {
                    rect.right = C1257bp.OooO0O0(4);
                } else {
                    rect.left = C1257bp.OooO0O0(4);
                }
            }
        });
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooOo0o();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOO0());
    }

    public final AvSortDetailAdapter OooOo0O() {
        return (AvSortDetailAdapter) this.OooOO0.getValue();
    }

    public final void OooOo0o() {
        this.OooO.clear();
        String str = "av";
        if (this.OooOO0o) {
            this.OooO.put("code", "tag");
            Map<String, Object> map = this.OooO;
            if (this.OooOO0O != 0) {
                str = "xiao";
            }
            map.put("mod", str);
        } else {
            this.OooO.put("type", str);
            this.OooO.put("dis", this.OooOO0O == 0 ? "new" : "hot");
            this.OooO.put("mod", "tag");
            this.OooO.put("code", "find");
        }
        this.OooO.put("tag", this.OooOOO);
        this.OooO.put("page", Integer.valueOf(this.OooOOO0));
        OooO().OooO0o0(this.OooO, 0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        boolean z = false;
        this.OooOO0O = arguments != null ? arguments.getInt("PageIndex") : 0;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str = arguments2.getString("Tag")) == null) {
            str = "";
        }
        this.OooOOO = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z = arguments3.getBoolean("Type");
        }
        this.OooOO0o = z;
    }
}
