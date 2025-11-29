package com.limit.cache.p348ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.ProductAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductData;
import com.limit.cache.bean.SubscribeEvent;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5483m;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.ProductDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.UMConfigure;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.AbstractC7472e;
import p426f.C7474g;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.ProductListFragment */
/* loaded from: classes.dex */
public final class ProductListFragment extends LazyFragment implements AbstractC6546h, BaseQuickAdapter.OnItemChildClickListener, BaseQuickAdapter.OnItemClickListener, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5746a f23722f = new C5746a(null);

    /* renamed from: g */
    private View f23723g;

    /* renamed from: h */
    private int f23724h;

    /* renamed from: i */
    private ProductAdapter f23725i;

    /* renamed from: j */
    private SmartRefreshLayout f23726j;

    /* renamed from: k */
    private int f23727k = 1;

    /* renamed from: l */
    private LoadService<?> f23728l;

    /* renamed from: m */
    private final AbstractC7472e f23729m;

    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$a */
    /* loaded from: classes.dex */
    public static final class C5746a {
        private C5746a() {
        }

        public /* synthetic */ C5746a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final ProductListFragment m7355a(int i) {
            ProductListFragment productListFragment = new ProductListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("tab", i);
            productListFragment.setArguments(bundle);
            return productListFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$b */
    /* loaded from: classes.dex */
    public static final class C5747b extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ ProductData f23730d;

        /* renamed from: e */
        final /* synthetic */ ProductListFragment f23731e;

        /* renamed from: f */
        final /* synthetic */ int f23732f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5747b(ProductData productData, ProductListFragment productListFragment, int i, Activity activity) {
            super(activity, true);
            this.f23730d = productData;
            this.f23731e = productListFragment;
            this.f23732f = i;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            Context requireContext;
            ProductListFragment productListFragment;
            int i;
            int subscribs = this.f23730d.getSubscribs();
            if (this.f23730d.getIs_subscrib() == 0) {
                this.f23730d.setIs_subscrib(1);
                this.f23730d.setSubscribs(subscribs + 1);
                requireContext = this.f23731e.requireContext();
                productListFragment = this.f23731e;
                i = R.string.product_subscribe;
            } else {
                this.f23730d.setIs_subscrib(0);
                this.f23730d.setSubscribs(subscribs - 1);
                requireContext = this.f23731e.requireContext();
                productListFragment = this.f23731e;
                i = R.string.cancel_product_subscribe;
            }
            C1467b0.m21713e(requireContext, productListFragment.getString(i));
            C8162c.m177c().m168l(new SubscribeEvent(this.f23730d));
            ProductAdapter productAdapter = this.f23731e.f23725i;
            C7603l.m1982c(productAdapter);
            productAdapter.notifyItemChanged(this.f23732f);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$c */
    /* loaded from: classes.dex */
    public static final class C5748c extends AbstractC5583c<ListEntity<ProductData>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5748c(Activity activity) {
            super(activity, false);
            ProductListFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            SmartRefreshLayout smartRefreshLayout = ProductListFragment.this.f23726j;
            C7603l.m1982c(smartRefreshLayout);
            smartRefreshLayout.m5242w();
            SmartRefreshLayout smartRefreshLayout2 = ProductListFragment.this.f23726j;
            C7603l.m1982c(smartRefreshLayout2);
            smartRefreshLayout2.m5247r();
            if (ProductListFragment.this.f23727k == 1) {
                ProductAdapter productAdapter = ProductListFragment.this.f23725i;
                C7603l.m1982c(productAdapter);
                if (!productAdapter.getData().isEmpty()) {
                    return;
                }
                LoadService loadService = ProductListFragment.this.f23728l;
                C7603l.m1982c(loadService);
                loadService.showCallback(C5447b.class);
            }
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<ProductData> listEntity) {
            SmartRefreshLayout smartRefreshLayout = ProductListFragment.this.f23726j;
            C7603l.m1982c(smartRefreshLayout);
            smartRefreshLayout.m5242w();
            SmartRefreshLayout smartRefreshLayout2 = ProductListFragment.this.f23726j;
            C7603l.m1982c(smartRefreshLayout2);
            smartRefreshLayout2.m5247r();
            LoadService loadService = ProductListFragment.this.f23728l;
            C7603l.m1982c(loadService);
            loadService.showSuccess();
            C7603l.m1982c(listEntity);
            List<ProductData> list = listEntity.getList();
            SmartRefreshLayout smartRefreshLayout3 = ProductListFragment.this.f23726j;
            C7603l.m1982c(smartRefreshLayout3);
            smartRefreshLayout3.m5269I(true);
            if (ProductListFragment.this.f23727k == 1) {
                ProductAdapter productAdapter = ProductListFragment.this.f23725i;
                C7603l.m1982c(productAdapter);
                productAdapter.setNewData(list);
            } else {
                ProductAdapter productAdapter2 = ProductListFragment.this.f23725i;
                C7603l.m1982c(productAdapter2);
                productAdapter2.addData((Collection) list);
            }
            if (list.size() < 10) {
                SmartRefreshLayout smartRefreshLayout4 = ProductListFragment.this.f23726j;
                C7603l.m1982c(smartRefreshLayout4);
                smartRefreshLayout4.m5269I(false);
            }
            ProductAdapter productAdapter3 = ProductListFragment.this.f23725i;
            C7603l.m1982c(productAdapter3);
            if (productAdapter3.getData().isEmpty()) {
                LoadService loadService2 = ProductListFragment.this.f23728l;
                C7603l.m1982c(loadService2);
                loadService2.showCallback(C5446a.class);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$d */
    /* loaded from: classes.dex */
    public static final class C5749d extends AbstractC7605m implements AbstractC7567a<Integer> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5749d() {
            super(0);
            ProductListFragment.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Integer mo851b() {
            return Integer.valueOf(m7353d());
        }

        /* renamed from: d */
        public final int m7353d() {
            return ProductListFragment.this.requireArguments().getInt("tab");
        }
    }

    public ProductListFragment() {
        AbstractC7472e m2205a;
        m2205a = C7474g.m2205a(new C5749d());
        this.f23729m = m2205a;
    }

    /* renamed from: V */
    private final void m7359V(ProductData productData, int i) {
        AbstractC5582b m7839b = C5594i.m7839b();
        C7603l.m1982c(productData);
        m7839b.m7873q0(productData.getId()).m2583k(C1493w.m21633g(this)).mo2505d(new C5747b(productData, this, i, this.f13691b));
    }

    /* renamed from: W */
    private final int m7358W() {
        return ((Number) this.f23729m.getValue()).intValue();
    }

    /* renamed from: X */
    public static final ProductListFragment m7357X(int i) {
        return f23722f.m7355a(i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        View view = this.f23723g;
        C7603l.m1982c(view);
        this.f23726j = (SmartRefreshLayout) view.findViewById(R.id.mRefresh);
        View view2 = this.f23723g;
        C7603l.m1982c(view2);
        View findViewById = view2.findViewById(R.id.recyclerView);
        C7603l.m1981d(findViewById, "mView!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f13691b, 1, false));
        ProductAdapter productAdapter = new ProductAdapter(R.layout.item_product_list);
        this.f23725i = productAdapter;
        C7603l.m1982c(productAdapter);
        productAdapter.bindToRecyclerView(recyclerView);
        SmartRefreshLayout smartRefreshLayout = this.f23726j;
        C7603l.m1982c(smartRefreshLayout);
        smartRefreshLayout.m5268J(false);
        SmartRefreshLayout smartRefreshLayout2 = this.f23726j;
        C7603l.m1982c(smartRefreshLayout2);
        smartRefreshLayout2.m5263O(this);
        ProductAdapter productAdapter2 = this.f23725i;
        C7603l.m1982c(productAdapter2);
        productAdapter2.setOnItemChildClickListener(this);
        ProductAdapter productAdapter3 = this.f23725i;
        C7603l.m1982c(productAdapter3);
        productAdapter3.setOnItemClickListener(this);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7356Y();
        boolean z = UMConfigure.isInit;
    }

    /* renamed from: Y */
    public final void m7356Y() {
        C5594i.m7839b().m7950M(this.f23727k, m7358W(), this.f23724h).m2583k(C1493w.m21633g(this)).mo2505d(new C5748c(this.f13691b));
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23727k++;
        m7356Y();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C8162c.m177c().m164p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        this.f23723g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f23723g, this);
        this.f23728l = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        C7603l.m1980e(view, "view");
        ProductAdapter productAdapter = this.f23725i;
        C7603l.m1982c(productAdapter);
        ProductData item = productAdapter.getItem(i);
        if (view.getId() == R.id.tv_follow) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                C5477j.m8341B(this.f13691b);
            } else {
                m7359V(item, i);
            }
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        C7603l.m1980e(view, "view");
        ProductAdapter productAdapter = this.f23725i;
        C7603l.m1982c(productAdapter);
        ProductData item = productAdapter.getItem(i);
        Bundle bundle = new Bundle();
        C7603l.m1982c(item);
        bundle.putString("id", item.getId());
        bundle.putString("title", item.getTitle());
        bundle.putString("icon", item.getIcon());
        bundle.putString("image", item.getImage());
        bundle.putString("subscribes", item.getSubscribs() + "");
        bundle.putString("hots", item.getPlays());
        bundle.putString("videos", item.getVideos());
        bundle.putString("nation", item.getNation());
        bundle.putInt("isSub", item.getIs_subscrib());
        C5477j.m8321V(this.f13691b, ProductDetailActivity.class, bundle);
    }

    @AbstractC8178m
    public final void onProductFollowEvent(SubscribeEvent subscribeEvent) {
        C7603l.m1980e(subscribeEvent, "event");
        ProductAdapter productAdapter = this.f23725i;
        C7603l.m1982c(productAdapter);
        List<ProductData> data = productAdapter.getData();
        C7603l.m1981d(data, "productAdapter!!.data");
        ProductData item = subscribeEvent.getItem();
        for (ProductData productData : data) {
            if (C7603l.m1984a(item.getId(), productData.getId())) {
                productData.setIs_subscrib(1);
                ProductAdapter productAdapter2 = this.f23725i;
                C7603l.m1982c(productAdapter2);
                productAdapter2.notifyDataSetChanged();
            }
        }
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        m7356Y();
    }

    @AbstractC8178m
    public final void onSelectEvent(C5483m c5483m) {
        C7603l.m1980e(c5483m, "event");
        if (!this.f13694e.booleanValue()) {
            return;
        }
        this.f23724h = c5483m.m8235a();
        this.f23727k = 1;
        SmartRefreshLayout smartRefreshLayout = this.f23726j;
        C7603l.m1982c(smartRefreshLayout);
        smartRefreshLayout.m5249p();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23727k = 1;
        m7356Y();
    }
}
