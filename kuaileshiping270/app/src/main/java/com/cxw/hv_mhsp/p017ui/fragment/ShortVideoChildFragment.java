package com.cxw.hv_mhsp.p017ui.fragment;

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
import com.cxw.hv_mhsp.adapter.ShortVideoAdapter;
import com.cxw.hv_mhsp.bean.ShortVideoEntity;
import com.cxw.hv_mhsp.net.MhSpViewModel;
import com.cxw.hv_mhsp.p017ui.activity.PlayVideoActivity;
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
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1660n0;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.u50;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_mhsp.ui.fragment.ShortVideoChildFragment */
/* loaded from: classes5.dex */
public final class ShortVideoChildFragment extends BaseFragment<MhSpViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOO0o = new OooO00o(null);
    public int OooO;
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO.OooO0Oo);
    public final Map<String, Object> OooOO0O = new LinkedHashMap();

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ShortVideoChildFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<ShortVideoAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ShortVideoAdapter invoke() {
            return new ShortVideoAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ShortVideoChildFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final ShortVideoChildFragment OooO00o(int i) {
            ShortVideoChildFragment shortVideoChildFragment = new ShortVideoChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            shortVideoChildFragment.setArguments(bundle);
            return shortVideoChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ShortVideoChildFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends ShortVideoEntity>> {

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.ShortVideoChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ShortVideoEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ShortVideoEntity shortVideoEntity) {
                C1907tw.OooO0o0(shortVideoEntity, "d");
                SmartRefreshLayout smartRefreshLayout = ShortVideoChildFragment.OooOOo0(ShortVideoChildFragment.this).OooO0OO;
                if (shortVideoEntity.isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ShortVideoChildFragment.this.OooOo00().OoooOoo(shortVideoEntity);
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ShortVideoChildFragment.this.OooOo00().OooO0Oo(shortVideoEntity);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ShortVideoEntity shortVideoEntity) {
                OooO0O0(shortVideoEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.ShortVideoChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2916OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2916OooO0O0 OooO0Oo = new C2916OooO0O0();

            public C2916OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<ShortVideoEntity> v0Var) {
            ShortVideoChildFragment shortVideoChildFragment = ShortVideoChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(shortVideoChildFragment, v0Var, new OooO00o(), C2916OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ShortVideoChildFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ShortVideoChildFragment.this.OooOo0();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ShortVideoChildFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ShortVideoChildFragment.this.OooOo0();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ShortVideoChildFragment$OooOO0 */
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
                ShortVideoEntity.C1017T t = (ShortVideoEntity.C1017T) item;
                ShortVideoChildFragment shortVideoChildFragment = ShortVideoChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("url", t.getShort_url()), C1976vs.OooO00o("img", t.getShort_pic()), C1976vs.OooO00o("shortVideo", Boolean.TRUE)};
                FragmentActivity activity = shortVideoChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mhsp.bean.ShortVideoEntity.T");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(ShortVideoChildFragment shortVideoChildFragment) {
        return shortVideoChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOo0O().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo00(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mhsp.ui.fragment.ShortVideoChildFragment$initView$1$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                rect.top = C1257bp.OooO0O0(4);
                if (childAdapterPosition % 2 == 0) {
                    rect.right = C1257bp.OooO0O0(2);
                } else {
                    rect.left = C1257bp.OooO0O0(2);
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
        OooOo00().OooooOo(new OooOO0());
    }

    public final void OooOo0() {
        this.OooOO0O.clear();
        this.OooOO0O.put("short_myid", 10337606);
        MhSpViewModel OooO2 = OooO();
        String str = this.OooO == 0 ? "shortvod" : "selectHotVod";
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1660n0.OooO0O0(C1623m.OooO00o(this.OooOO0O)));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …m.toJson())\n            )");
        OooO2.OooOOOo(str, OooO0OO2);
    }

    public final ShortVideoAdapter OooOo00() {
        return (ShortVideoAdapter) this.OooOO0.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooO = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
