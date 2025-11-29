package com.limit.cache.p348ui.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import java.util.Collection;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.ui.fragment.ProductDetailListFragment */
/* loaded from: classes.dex */
public class ProductDetailListFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    private View f23713f;

    /* renamed from: g */
    private MovieAdapter f23714g;

    /* renamed from: h */
    private SmartRefreshLayout f23715h;

    /* renamed from: i */
    private String f23716i = "";

    /* renamed from: j */
    private int f23717j = 1;

    /* renamed from: k */
    private int f23718k;

    /* renamed from: l */
    private LoadService f23719l;

    /* renamed from: com.limit.cache.ui.fragment.ProductDetailListFragment$a */
    /* loaded from: classes.dex */
    public class C5744a implements AbstractC6546h {
        C5744a() {
            ProductDetailListFragment.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            ProductDetailListFragment.m7374T(ProductDetailListFragment.this);
            ProductDetailListFragment.this.m7369Y();
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            ProductDetailListFragment.this.f23717j = 1;
            ProductDetailListFragment.this.f23714g.removeAllFooterView();
            ProductDetailListFragment.this.m7369Y();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.ProductDetailListFragment$b */
    /* loaded from: classes.dex */
    public class C5745b extends AbstractC5583c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5745b(Activity activity, boolean z) {
            super(activity, z);
            ProductDetailListFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            super.mo248a(th);
            ProductDetailListFragment.this.f23715h.m5242w();
            ProductDetailListFragment.this.f23715h.m5247r();
            if (ProductDetailListFragment.this.f23714g.getData().isEmpty()) {
                ProductDetailListFragment.this.f23719l.showCallback(C5447b.class);
            }
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            if (listEntity != null && listEntity.getList() != null) {
                ProductDetailListFragment.this.f23719l.showSuccess();
                ProductDetailListFragment.this.f23715h.m5242w();
                ProductDetailListFragment.this.f23715h.m5247r();
                if (ProductDetailListFragment.this.f23717j == 1) {
                    ProductDetailListFragment.this.f23714g.setNewData(listEntity.getList());
                } else {
                    ProductDetailListFragment.this.f23714g.addData((Collection) listEntity.getList());
                }
                if (listEntity.getList().size() < 20) {
                    ProductDetailListFragment.this.f23715h.m5243v();
                } else {
                    ProductDetailListFragment.this.f23715h.m5269I(true);
                }
                if (!ProductDetailListFragment.this.f23714g.getData().isEmpty()) {
                    return;
                }
            }
            ProductDetailListFragment.this.f23719l.showCallback(C5446a.class);
        }
    }

    /* renamed from: T */
    static /* synthetic */ int m7374T(ProductDetailListFragment productDetailListFragment) {
        int i = productDetailListFragment.f23717j;
        productDetailListFragment.f23717j = i + 1;
        return i;
    }

    /* renamed from: Y */
    public void m7369Y() {
        AbstractC5582b m7839b = C5594i.m7839b();
        m7839b.m7963F0("", "", this.f23718k + "", this.f23716i, this.f23717j, 20).m2583k(C1493w.m21633g(this)).mo2505d(new C5745b(getActivity(), false));
    }

    /* renamed from: Z */
    private void m7368Z() {
        RecyclerView recyclerView = (RecyclerView) this.f23713f.findViewById(R.id.recyclerView);
        this.f23715h = (SmartRefreshLayout) this.f23713f.findViewById(R.id.mRefresh);
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        MovieAdapter movieAdapter = new MovieAdapter();
        this.f23714g = movieAdapter;
        movieAdapter.openLoadAnimation();
        recyclerView.setAdapter(this.f23714g);
        this.f23715h.m5268J(true);
        this.f23714g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.a0
            {
                ProductDetailListFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ProductDetailListFragment.this.m7365c0(baseQuickAdapter, view, i);
            }
        });
        this.f23715h.m5263O(new C5744a());
    }

    /* renamed from: a0 */
    public static ProductDetailListFragment m7367a0(String str, int i) {
        ProductDetailListFragment productDetailListFragment = new ProductDetailListFragment();
        productDetailListFragment.f23716i = str;
        productDetailListFragment.f23718k = i;
        return productDetailListFragment;
    }

    /* renamed from: b0 */
    public /* synthetic */ void m7365c0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MoviesDetailActivity.m6517X1(getActivity(), this.f23714g.getItem(i).getId());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        m7368Z();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7369Y();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f23713f = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        LoadService register = LoadSir.getDefault().register(this.f23713f, this);
        this.f23719l = register;
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m7369Y();
    }
}
