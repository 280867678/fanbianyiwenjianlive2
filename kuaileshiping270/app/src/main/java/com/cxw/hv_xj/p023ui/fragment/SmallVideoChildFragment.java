package com.cxw.hv_xj.p023ui.fragment;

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
import com.cxw.hv_xj.adapter.HotSpotAdapter;
import com.cxw.hv_xj.bean.HotSpotEntity;
import com.cxw.hv_xj.bean.Vod;
import com.cxw.hv_xj.net.XjViewModel;
import com.cxw.hv_xj.p023ui.activity.PlayVideoActivity;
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
import java.util.Arrays;

/* renamed from: com.cxw.hv_xj.ui.fragment.SmallVideoChildFragment */
/* loaded from: classes5.dex */
public final class SmallVideoChildFragment extends BaseFragment<XjViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public int OooO;
    public int OooOO0 = 1;
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooO.OooO0Oo);
    public final String[] OooOO0o = {"topzan-0-0-0-0-0-0-0-0-0-0-", "topcomment-0-0-0-0-0-0-0-0-0-0-", "topplay-0-0-0-0-0-0-0-0-0-0-", "topnew-0-0-0-0-0-0-0-0-0-0-", "topcoin-0-0-0-0-0-0-0-0-0-0-"};

    /* renamed from: com.cxw.hv_xj.ui.fragment.SmallVideoChildFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<HotSpotAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HotSpotAdapter invoke() {
            return new HotSpotAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.SmallVideoChildFragment$OooO00o */
    /* loaded from: classes5.dex */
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

    /* renamed from: com.cxw.hv_xj.ui.fragment.SmallVideoChildFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends HotSpotEntity>> {

        /* renamed from: com.cxw.hv_xj.ui.fragment.SmallVideoChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<HotSpotEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(HotSpotEntity hotSpotEntity) {
                C1907tw.OooO0o0(hotSpotEntity, "h");
                SmartRefreshLayout smartRefreshLayout = SmallVideoChildFragment.OooOOo0(SmallVideoChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    SmallVideoChildFragment.this.OooOo0o().OoooOoo(hotSpotEntity.getVodrows());
                } else if (hotSpotEntity.getVodrows().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    SmallVideoChildFragment.this.OooOo0o().OooO0Oo(hotSpotEntity.getVodrows());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(HotSpotEntity hotSpotEntity) {
                OooO0O0(hotSpotEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_xj.ui.fragment.SmallVideoChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2965OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public C2965OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                SmallVideoChildFragment.OooOOo0(SmallVideoChildFragment.this).OooO0OO.OooOOo0();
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
        public final void onChanged(AbstractC1948v0<HotSpotEntity> v0Var) {
            SmallVideoChildFragment smallVideoChildFragment = SmallVideoChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(smallVideoChildFragment, v0Var, new OooO00o(), new C2965OooO0O0(), null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.SmallVideoChildFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SmallVideoChildFragment.this.OooOO0 = 1;
            String str = SmallVideoChildFragment.this.OooOO0o[SmallVideoChildFragment.this.OooO];
            SmallVideoChildFragment.this.OooO().OooOOO(str + SmallVideoChildFragment.this.OooOO0);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.SmallVideoChildFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SmallVideoChildFragment.this.OooOO0++;
            SmallVideoChildFragment.this.OooO().OooOOO(SmallVideoChildFragment.this.OooOO0o[SmallVideoChildFragment.this.OooO] + SmallVideoChildFragment.this.OooOO0);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.fragment.SmallVideoChildFragment$OooOO0 */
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
                Vod vod = (Vod) item;
                SmallVideoChildFragment smallVideoChildFragment = SmallVideoChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VodId", vod.getVodid()), C1976vs.OooO00o("Pic", vod.getCoverpic()), C1976vs.OooO00o("Path", "minivod")};
                FragmentActivity activity = smallVideoChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_xj.bean.Vod");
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
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo0o(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_xj.ui.fragment.SmallVideoChildFragment$initView$1$1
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
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0o().OooooOo(new OooOO0());
    }

    public final HotSpotAdapter OooOo0o() {
        return (HotSpotAdapter) this.OooOO0O.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooO = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
