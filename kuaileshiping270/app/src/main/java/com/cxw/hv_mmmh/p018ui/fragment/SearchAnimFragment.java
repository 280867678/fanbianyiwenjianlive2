package com.cxw.hv_mmmh.p018ui.fragment;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mmmh.adapter.AnimPageAdapter;
import com.cxw.hv_mmmh.bean.Anim;
import com.cxw.hv_mmmh.bean.AnimPageEntity;
import com.cxw.hv_mmmh.net.MmMhViewModel;
import com.cxw.hv_mmmh.p018ui.activity.PlayAnimActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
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
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2016ww;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment */
/* loaded from: classes5.dex */
public final class SearchAnimFragment extends BaseFragment<MmMhViewModel, BaseRefreshRvLayoutBinding> {
    public final HashMap<String, Object> OooO = new HashMap<>();
    public int OooOO0 = 1;
    public String OooOO0O = "";
    public final AbstractC1615ls OooOO0o = FragmentViewModelLazyKt.createViewModelLazy(this, C2016ww.OooO0O0(MmMhViewModel.class), new OooO00o(this), new OooO0O0(this));
    public final AbstractC1615ls OooOOO0 = C1687ns.OooO0O0(OooOO0O.OooO0Oo);

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchAnimFragment.this.OooOO0++;
            SearchAnimFragment.this.OooOoO0();
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<ViewModelStore> {
        public final /* synthetic */ Fragment OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(Fragment fragment) {
            super(0);
            this.OooO0Oo = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public final ViewModelStore invoke() {
            FragmentActivity requireActivity = this.OooO0Oo.requireActivity();
            C1907tw.OooO0Oo(requireActivity, "requireActivity()");
            ViewModelStore viewModelStore = requireActivity.getViewModelStore();
            C1907tw.OooO0Oo(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(Fragment fragment) {
            super(0);
            this.OooO0Oo = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity requireActivity = this.OooO0Oo.requireActivity();
            C1907tw.OooO0Oo(requireActivity, "requireActivity()");
            return requireActivity.getDefaultViewModelProviderFactory();
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO<T> implements Observer<AbstractC1948v0<? extends AnimPageEntity>> {

        /* renamed from: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment$OooO0OO$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<AnimPageEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(AnimPageEntity animPageEntity) {
                C1907tw.OooO0o0(animPageEntity, WebvttCueParser.TAG_VOICE);
                SmartRefreshLayout smartRefreshLayout = SearchAnimFragment.OooOOo0(SearchAnimFragment.this).OooO0OO;
                if (SearchAnimFragment.this.OooOO0 == 1 && animPageEntity.getSuccess().getData().isEmpty()) {
                    C1387f8.OooO0o("暂无数据...", new Object[0]);
                } else if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    SearchAnimFragment.this.OooOo0o().OoooOoo(animPageEntity.getSuccess().getData());
                } else if (SearchAnimFragment.this.OooOO0 > animPageEntity.getSuccess().getLastPage()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    SearchAnimFragment.this.OooOo0o().OooO0Oo(animPageEntity.getSuccess().getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(AnimPageEntity animPageEntity) {
                OooO0O0(animPageEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment$OooO0OO$OooO0O0 */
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

        public OooO0OO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<AnimPageEntity> v0Var) {
            SearchAnimFragment searchAnimFragment = SearchAnimFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(searchAnimFragment, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            SearchAnimFragment.this.OooOO0 = 1;
            SearchAnimFragment.this.OooOoO0();
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0<T> implements Observer<String> {
        public OooOO0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(String str) {
            SearchAnimFragment searchAnimFragment = SearchAnimFragment.this;
            C1907tw.OooO0Oo(str, "it");
            searchAnimFragment.OooOO0O = str;
            SearchAnimFragment.OooOOo0(SearchAnimFragment.this).OooO0OO.OooOO0();
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<AnimPageAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final AnimPageAdapter invoke() {
            return new AnimPageAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment$OooOOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOOO0 implements oOO {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                SearchAnimFragment searchAnimFragment = SearchAnimFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("avKey", ((Anim) item).getAvkey())};
                FragmentActivity activity = searchAnimFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayAnimActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmmh.bean.Anim");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(SearchAnimFragment searchAnimFragment) {
        return searchAnimFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0Oo().observe(this, new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo0o(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mmmh.ui.fragment.SearchAnimFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                rect.left = C1257bp.OooO0O0(3);
                rect.right = C1257bp.OooO0O0(3);
            }
        });
        OooO0oO.OooO0OO.Oooo0(new OooO0o());
        OooO0oO.OooO0OO.Oooo00o(new OooO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooOo().OooO().observe(this, new OooOO0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0o().OooooOo(new OooOOO0());
    }

    public final MmMhViewModel OooOo() {
        return (MmMhViewModel) this.OooOO0o.getValue();
    }

    public final AnimPageAdapter OooOo0o() {
        return (AnimPageAdapter) this.OooOOO0.getValue();
    }

    public final void OooOoO0() {
        this.OooO.clear();
        this.OooO.put("keywords", this.OooOO0O);
        this.OooO.put("sort", 1);
        this.OooO.put(NotificationCompat.WearableExtender.KEY_PAGES, Integer.valueOf(this.OooOO0));
        this.OooO.put("counts", 15);
        OooO().OooOo00(this.OooO);
    }
}
