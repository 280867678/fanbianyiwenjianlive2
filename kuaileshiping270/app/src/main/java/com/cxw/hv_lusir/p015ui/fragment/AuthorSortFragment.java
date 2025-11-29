package com.cxw.hv_lusir.p015ui.fragment;

import android.content.Intent;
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
import com.cxw.hv_lusir.adapter.AuthorAdapter;
import com.cxw.hv_lusir.bean.AuthorEntity;
import com.cxw.hv_lusir.net.LuSirViewModel;
import com.cxw.hv_lusir.p015ui.activity.AuthorDetailActivity;
import com.google.android.exoplayer2.util.AbstractC1332dr;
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
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_lusir.ui.fragment.AuthorSortFragment */
/* loaded from: classes4.dex */
public final class AuthorSortFragment extends BaseFragment<LuSirViewModel, BaseRefreshRvLayoutBinding> {
    public final Map<String, Object> OooO = new LinkedHashMap();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO0o.OooO0Oo);
    public int OooOO0O = 1;

    /* renamed from: com.cxw.hv_lusir.ui.fragment.AuthorSortFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements oOO {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                AuthorEntity.Data data = (AuthorEntity.Data) item;
                AuthorSortFragment authorSortFragment = AuthorSortFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("AuthorId", Integer.valueOf(data.getId())), C1976vs.OooO00o("AuthorName", data.getName())};
                FragmentActivity activity = authorSortFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, AuthorDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lusir.bean.AuthorEntity.Data");
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.AuthorSortFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends AuthorEntity>> {

        /* renamed from: com.cxw.hv_lusir.ui.fragment.AuthorSortFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2877OooO00o extends AbstractC1943uw implements AbstractC2015wv<AuthorEntity, C2122zs> {
            public C2877OooO00o() {
                super(1);
            }

            public final void OooO0O0(AuthorEntity authorEntity) {
                C1907tw.OooO0o0(authorEntity, "T");
                SmartRefreshLayout smartRefreshLayout = AuthorSortFragment.OooOOo0(AuthorSortFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    AuthorSortFragment.this.OooOo0O().OoooOoo(authorEntity.getData());
                } else if (AuthorSortFragment.this.OooOO0O == authorEntity.getPage().getPagesize()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    AuthorSortFragment.this.OooOo0O().OooO0Oo(authorEntity.getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(AuthorEntity authorEntity) {
                OooO0O0(authorEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lusir.ui.fragment.AuthorSortFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<AuthorEntity> v0Var) {
            AuthorSortFragment authorSortFragment = AuthorSortFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(authorSortFragment, v0Var, new C2877OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.AuthorSortFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AuthorSortFragment.this.OooOO0O = 1;
            AuthorSortFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.AuthorSortFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1332dr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AuthorSortFragment.this.OooOO0O++;
            AuthorSortFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.AuthorSortFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<AuthorAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final AuthorAdapter invoke() {
            return new AuthorAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(AuthorSortFragment authorSortFragment) {
        return authorSortFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0OO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 4), OooOo0O(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0O0());
        OooO0oO.OooO0OO.Oooo00o(new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooO());
    }

    public final AuthorAdapter OooOo0O() {
        return (AuthorAdapter) this.OooOO0.getValue();
    }

    public final void OooOo0o() {
        this.OooO.clear();
        this.OooO.put("page", Integer.valueOf(this.OooOO0O));
        this.OooO.put("mod", "actor");
        this.OooO.put("filter", "");
        OooO().OooO0o0(this.OooO, 4);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
