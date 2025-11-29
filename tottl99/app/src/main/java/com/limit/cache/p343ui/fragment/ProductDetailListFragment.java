package com.limit.cache.p343ui.fragment;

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
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import java.util.Collection;
import p063c.p089d.p090a.p093l.C1459v;

/* renamed from: com.limit.cache.ui.fragment.ProductDetailListFragment */
/* loaded from: classes.dex */
public class ProductDetailListFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    private View f21168f;

    /* renamed from: g */
    private MovieAdapter f21169g;

    /* renamed from: h */
    private SmartRefreshLayout f21170h;

    /* renamed from: i */
    private String f21171i = "";

    /* renamed from: j */
    private int f21172j = 1;

    /* renamed from: k */
    private int f21173k;

    /* renamed from: l */
    private LoadService f21174l;

    /* renamed from: com.limit.cache.ui.fragment.ProductDetailListFragment$a */
    /* loaded from: classes.dex */
    public class C5556a implements AbstractC6177h {
        C5556a() {
            ProductDetailListFragment.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
        /* renamed from: g */
        public void mo20900g(AbstractC6163f abstractC6163f) {
            ProductDetailListFragment.this.f21172j = 1;
            ProductDetailListFragment.this.f21169g.removeAllFooterView();
            ProductDetailListFragment.this.m24742T();
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
        /* renamed from: p */
        public void mo20881p(AbstractC6163f abstractC6163f) {
            ProductDetailListFragment.m24737O(ProductDetailListFragment.this);
            ProductDetailListFragment.this.m24742T();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.ProductDetailListFragment$b */
    /* loaded from: classes.dex */
    public class C5557b extends AbstractC5445c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5557b(Activity activity, boolean z) {
            super(activity, z);
            ProductDetailListFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            super.mo10572a(th);
            ProductDetailListFragment.this.f21170h.mo22393w();
            ProductDetailListFragment.this.f21170h.mo22382r();
            if (ProductDetailListFragment.this.f21169g.getData().isEmpty()) {
                ProductDetailListFragment.this.f21174l.showCallback(C5329b.class);
            }
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            if (listEntity != null && listEntity.getList() != null) {
                ProductDetailListFragment.this.f21174l.showSuccess();
                ProductDetailListFragment.this.f21170h.mo22393w();
                ProductDetailListFragment.this.f21170h.mo22382r();
                if (ProductDetailListFragment.this.f21172j == 1) {
                    ProductDetailListFragment.this.f21169g.setNewData(listEntity.getList());
                } else {
                    ProductDetailListFragment.this.f21169g.addData((Collection) listEntity.getList());
                }
                if (listEntity.getList().size() < 20) {
                    ProductDetailListFragment.this.f21170h.mo22392v();
                } else {
                    ProductDetailListFragment.this.f21170h.mo22350I(true);
                }
                if (!ProductDetailListFragment.this.f21169g.getData().isEmpty()) {
                    return;
                }
            }
            ProductDetailListFragment.this.f21174l.showCallback(C5328a.class);
        }
    }

    /* renamed from: O */
    static /* synthetic */ int m24737O(ProductDetailListFragment productDetailListFragment) {
        int i = productDetailListFragment.f21172j;
        productDetailListFragment.f21172j = i + 1;
        return i;
    }

    /* renamed from: T */
    public void m24742T() {
        AbstractC5444b m24297b = C5456i.m24297b();
        m24297b.mo21053o0("", "", this.f21173k + "", this.f21171i, this.f21172j, 20).mo24599k(C1459v.m7425g(this)).mo24598d(new C5557b(getActivity(), false));
    }

    /* renamed from: U */
    private void m24743U() {
        RecyclerView recyclerView = (RecyclerView) this.f21168f.findViewById(R.id.recyclerView);
        this.f21170h = (SmartRefreshLayout) this.f21168f.findViewById(R.id.mRefresh);
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        MovieAdapter movieAdapter = new MovieAdapter();
        this.f21169g = movieAdapter;
        movieAdapter.openLoadAnimation();
        recyclerView.setAdapter(this.f21169g);
        this.f21170h.mo22351J(true);
        this.f21169g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.v
            {
                ProductDetailListFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ProductDetailListFragment.this.mo21242X(baseQuickAdapter, view, i);
            }
        });
        this.f21170h.mo22356O(new C5556a());
    }

    /* renamed from: V */
    public static ProductDetailListFragment m24744V(String str, int i) {
        ProductDetailListFragment productDetailListFragment = new ProductDetailListFragment();
        productDetailListFragment.f21171i = str;
        productDetailListFragment.f21173k = i;
        return productDetailListFragment;
    }

    /* renamed from: W */
    public /* synthetic */ void mo21242X(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MoviesDetailActivity.m25474N1(getActivity(), this.f21169g.getItem(i).getId());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        m24743U();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m24742T();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21168f = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        LoadService register = LoadSir.getDefault().register(this.f21168f, this);
        this.f21174l = register;
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m24742T();
    }
}
