package com.cxw.hv_fulao2.p010ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.versionedparcelable.ParcelUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_fulao2.adapter.VideoCategoryAdapter;
import com.cxw.hv_fulao2.bean.VideoCategoryEntity;
import com.cxw.hv_fulao2.net.Fl2ViewModel;
import com.cxw.hv_fulao2.p010ui.activity.VideoCategoryDetailActivity;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1519j1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2024x3;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryFragment */
/* loaded from: classes4.dex */
public final class VideoCategoryFragment extends BaseFragment<Fl2ViewModel, BaseRefreshRvLayoutBinding> {
    public final Map<String, Object> OooO = new LinkedHashMap();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO0OO.OooO0Oo);

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideoCategoryEntity>> {

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2820OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideoCategoryEntity, C2122zs> {
            public C2820OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideoCategoryEntity videoCategoryEntity) {
                C1907tw.OooO0o0(videoCategoryEntity, ParcelUtils.INNER_BUNDLE_KEY);
                SmartRefreshLayout smartRefreshLayout = VideoCategoryFragment.OooOOo0(VideoCategoryFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideoCategoryFragment.this.OooOo00().OoooOoo(videoCategoryEntity.getCategories());
                } else if (videoCategoryEntity.getCategories().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VideoCategoryFragment.this.OooOo00().OooO0Oo(videoCategoryEntity.getCategories());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideoCategoryEntity videoCategoryEntity) {
                OooO0O0(videoCategoryEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<VideoCategoryEntity> v0Var) {
            VideoCategoryFragment videoCategoryFragment = VideoCategoryFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(videoCategoryFragment, v0Var, new C2820OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            VideoCategoryFragment.this.OooOo0();
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<VideoCategoryAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideoCategoryAdapter invoke() {
            return new VideoCategoryAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.VideoCategoryFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                VideoCategoryEntity.Category category = (VideoCategoryEntity.Category) item;
                VideoCategoryFragment videoCategoryFragment = VideoCategoryFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("CategoryName", category.getCategory_name()), C1976vs.OooO00o("CategoryId", Integer.valueOf(category.getCategory_id()))};
                FragmentActivity activity = videoCategoryFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, VideoCategoryDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_fulao2.bean.VideoCategoryEntity.Category");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(VideoCategoryFragment videoCategoryFragment) {
        return videoCategoryFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().Oooo000().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo00(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0O0());
        OooO0oO.OooO0OO.OooOooO(false);
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo00().OooooOo(new OooO0o());
    }

    public final void OooOo0() {
        this.OooO.clear();
        this.OooO.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        this.OooO.put("path", "v1/category/long");
        this.OooO.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooO0o(C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooO)));
    }

    public final VideoCategoryAdapter OooOo00() {
        return (VideoCategoryAdapter) this.OooOO0.getValue();
    }
}
