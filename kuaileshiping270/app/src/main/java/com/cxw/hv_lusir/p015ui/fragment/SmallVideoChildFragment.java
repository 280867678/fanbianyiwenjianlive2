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
import com.cxw.hv_lusir.adapter.SmallVideoAdapter;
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

/* renamed from: com.cxw.hv_lusir.ui.fragment.SmallVideoChildFragment */
/* loaded from: classes4.dex */
public final class SmallVideoChildFragment extends BaseFragment<LuSirViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO = new OooO00o(null);
    public int OooOO0;
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO.OooO0Oo);
    public int OooOO0O = 1;
    public final Map<String, Object> OooOO0o = new LinkedHashMap();
    public final String[] OooOOO0 = {"new", "vip", "国语,国产", "美女,极品"};

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SmallVideoChildFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<SmallVideoAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final SmallVideoAdapter invoke() {
            return new SmallVideoAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SmallVideoChildFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final SmallVideoChildFragment OooO00o(int i) {
            SmallVideoChildFragment smallVideoChildFragment = new SmallVideoChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            smallVideoChildFragment.setArguments(bundle);
            return smallVideoChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SmallVideoChildFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends BaseEntity>> {

        /* renamed from: com.cxw.hv_lusir.ui.fragment.SmallVideoChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<BaseEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(BaseEntity baseEntity) {
                C1907tw.OooO0o0(baseEntity, "T");
                SmartRefreshLayout smartRefreshLayout = SmallVideoChildFragment.OooOOo0(SmallVideoChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    SmallVideoAdapter OooOo0O = SmallVideoChildFragment.this.OooOo0O();
                    List<BaseEntity.C1010T> data = baseEntity.getData();
                    ArrayList arrayList = new ArrayList();
                    for (T t : data) {
                        if (!C1907tw.OooO00o(((BaseEntity.C1010T) t).getV_ext(), "ads")) {
                            arrayList.add(t);
                        }
                    }
                    OooOo0O.OoooOoo(arrayList);
                } else if (SmallVideoChildFragment.this.OooOO0O == baseEntity.getPage().getPagesize()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    SmallVideoAdapter OooOo0O2 = SmallVideoChildFragment.this.OooOo0O();
                    List<BaseEntity.C1010T> data2 = baseEntity.getData();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : data2) {
                        if (!C1907tw.OooO00o(((BaseEntity.C1010T) t2).getV_ext(), "ads")) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOo0O2.OooO0Oo(arrayList2);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(BaseEntity baseEntity) {
                OooO0O0(baseEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lusir.ui.fragment.SmallVideoChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2880OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2880OooO0O0 OooO0Oo = new C2880OooO0O0();

            public C2880OooO0O0() {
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
            SmallVideoChildFragment smallVideoChildFragment = SmallVideoChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(smallVideoChildFragment, v0Var, new OooO00o(), C2880OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SmallVideoChildFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SmallVideoChildFragment.this.OooOO0O = 1;
            SmallVideoChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SmallVideoChildFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SmallVideoChildFragment.this.OooOO0O++;
            SmallVideoChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SmallVideoChildFragment$OooOO0 */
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
                SmallVideoChildFragment smallVideoChildFragment = SmallVideoChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("id", Integer.valueOf(t.getId())), C1976vs.OooO00o("VideoType", "xiao"), C1976vs.OooO00o("thumb", t.getCover_full())};
                FragmentActivity activity = smallVideoChildFragment.getActivity();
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

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(SmallVideoChildFragment smallVideoChildFragment) {
        return smallVideoChildFragment.OooO0oO();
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
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_lusir.ui.fragment.SmallVideoChildFragment$initView$1$1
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
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOO0());
    }

    public final SmallVideoAdapter OooOo0O() {
        return (SmallVideoAdapter) this.OooO.getValue();
    }

    public final void OooOo0o() {
        this.OooOO0o.clear();
        this.OooOO0o.put("page", Integer.valueOf(this.OooOO0O));
        this.OooOO0o.put("mod", "xiao");
        this.OooOO0o.put("code", "search");
        this.OooOO0o.put("tag", this.OooOOO0[this.OooOO0]);
        OooO().OooO0o0(this.OooOO0o, 0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooOO0 = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
