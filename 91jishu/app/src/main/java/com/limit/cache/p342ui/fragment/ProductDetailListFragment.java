package com.limit.cache.p342ui.fragment;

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
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import java.util.Collection;
import p063c.p089d.p090a.p093l.C1477v;

/* renamed from: com.limit.cache.ui.fragment.ProductDetailListFragment */
/* loaded from: classes.dex */
public class ProductDetailListFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    private View f23320f;

    /* renamed from: g */
    private MovieAdapter f23321g;

    /* renamed from: h */
    private SmartRefreshLayout f23322h;

    /* renamed from: i */
    private String f23323i = "";

    /* renamed from: j */
    private int f23324j = 1;

    /* renamed from: k */
    private int f23325k;

    /* renamed from: l */
    private LoadService f23326l;

    /* renamed from: com.limit.cache.ui.fragment.ProductDetailListFragment$a */
    /* loaded from: classes.dex */
    public class C5582a implements AbstractC6204h {
        C5582a() {
            ProductDetailListFragment.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
        /* renamed from: g */
        public void mo5089g(AbstractC6190f abstractC6190f) {
            ProductDetailListFragment.this.f23324j = 1;
            ProductDetailListFragment.this.f23321g.removeAllFooterView();
            ProductDetailListFragment.this.m6771T();
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
        /* renamed from: p */
        public void mo5098p(AbstractC6190f abstractC6190f) {
            ProductDetailListFragment.m6776O(ProductDetailListFragment.this);
            ProductDetailListFragment.this.m6771T();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.ProductDetailListFragment$b */
    /* loaded from: classes.dex */
    public class C5583b extends AbstractC5471c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5583b(Activity activity, boolean z) {
            super(activity, z);
            ProductDetailListFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            super.mo216a(th);
            ProductDetailListFragment.this.f23322h.m5115w();
            ProductDetailListFragment.this.f23322h.m5120r();
            if (ProductDetailListFragment.this.f23321g.getData().isEmpty()) {
                ProductDetailListFragment.this.f23326l.showCallback(C5354b.class);
            }
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            if (listEntity != null && listEntity.getList() != null) {
                ProductDetailListFragment.this.f23326l.showSuccess();
                ProductDetailListFragment.this.f23322h.m5115w();
                ProductDetailListFragment.this.f23322h.m5120r();
                if (ProductDetailListFragment.this.f23324j == 1) {
                    ProductDetailListFragment.this.f23321g.setNewData(listEntity.getList());
                } else {
                    ProductDetailListFragment.this.f23321g.addData((Collection) listEntity.getList());
                }
                if (listEntity.getList().size() < 20) {
                    ProductDetailListFragment.this.f23322h.m5116v();
                } else {
                    ProductDetailListFragment.this.f23322h.m5142I(true);
                }
                if (!ProductDetailListFragment.this.f23321g.getData().isEmpty()) {
                    return;
                }
            }
            ProductDetailListFragment.this.f23326l.showCallback(C5353a.class);
        }
    }

    /* renamed from: O */
    static /* synthetic */ int m6776O(ProductDetailListFragment productDetailListFragment) {
        int i = productDetailListFragment.f23324j;
        productDetailListFragment.f23324j = i + 1;
        return i;
    }

    /* renamed from: T */
    public void m6771T() {
        AbstractC5470b m7101b = C5482i.m7101b();
        m7101b.m7138o0("", "", this.f23325k + "", this.f23323i, this.f23324j, 20).m2454k(C1477v.m20620g(this)).mo2376d(new C5583b(getActivity(), false));
    }

    /* renamed from: U */
    private void m6770U() {
        RecyclerView recyclerView = (RecyclerView) this.f23320f.findViewById(R.id.recyclerView);
        this.f23322h = (SmartRefreshLayout) this.f23320f.findViewById(R.id.mRefresh);
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        MovieAdapter movieAdapter = new MovieAdapter();
        this.f23321g = movieAdapter;
        movieAdapter.openLoadAnimation();
        recyclerView.setAdapter(this.f23321g);
        this.f23322h.m5141J(true);
        this.f23321g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.v
            {
                ProductDetailListFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ProductDetailListFragment.this.m6767X(baseQuickAdapter, view, i);
            }
        });
        this.f23322h.m5136O(new C5582a());
    }

    /* renamed from: V */
    public static ProductDetailListFragment m6769V(String str, int i) {
        ProductDetailListFragment productDetailListFragment = new ProductDetailListFragment();
        productDetailListFragment.f23323i = str;
        productDetailListFragment.f23325k = i;
        return productDetailListFragment;
    }

    /* renamed from: W */
    public /* synthetic */ void m6767X(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MoviesDetailActivity.m6221N1(getActivity(), this.f23321g.getItem(i).getId());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        m6770U();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6771T();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f23320f = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        LoadService register = LoadSir.getDefault().register(this.f23320f, this);
        this.f23326l = register;
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m6771T();
    }
}
