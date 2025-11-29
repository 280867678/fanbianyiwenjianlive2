package com.limit.cache.p342ui.fragment;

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
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.ProductAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductData;
import com.limit.cache.bean.SubscribeEvent;
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5382l;
import com.limit.cache.p336d.C5396r;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.main.ProductDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.UMConfigure;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.AbstractC7130e;
import p421f.C7132g;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.ProductListFragment */
/* loaded from: classes.dex */
public final class ProductListFragment extends LazyFragment implements AbstractC6204h, BaseQuickAdapter.OnItemChildClickListener, BaseQuickAdapter.OnItemClickListener, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5584a f23329f = new C5584a(null);

    /* renamed from: g */
    private View f23330g;

    /* renamed from: h */
    private int f23331h;

    /* renamed from: i */
    private ProductAdapter f23332i;

    /* renamed from: j */
    private SmartRefreshLayout f23333j;

    /* renamed from: k */
    private int f23334k = 1;

    /* renamed from: l */
    private LoadService<?> f23335l;

    /* renamed from: m */
    private final AbstractC7130e f23336m;

    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$a */
    /* loaded from: classes.dex */
    public static final class C5584a {
        private C5584a() {
        }

        public /* synthetic */ C5584a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final ProductListFragment m6757a(int i) {
            ProductListFragment productListFragment = new ProductListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("tab", i);
            productListFragment.setArguments(bundle);
            return productListFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$b */
    /* loaded from: classes.dex */
    public static final class C5585b extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ ProductData f23337d;

        /* renamed from: e */
        final /* synthetic */ ProductListFragment f23338e;

        /* renamed from: f */
        final /* synthetic */ int f23339f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5585b(ProductData productData, ProductListFragment productListFragment, int i, Activity activity) {
            super(activity, true);
            this.f23337d = productData;
            this.f23338e = productListFragment;
            this.f23339f = i;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            Context requireContext;
            ProductListFragment productListFragment;
            int i;
            int subscribs = this.f23337d.getSubscribs();
            if (this.f23337d.getIs_subscrib() == 0) {
                this.f23337d.setIs_subscrib(1);
                this.f23337d.setSubscribs(subscribs + 1);
                requireContext = this.f23338e.requireContext();
                productListFragment = this.f23338e;
                i = R.string.product_subscribe;
            } else {
                this.f23337d.setIs_subscrib(0);
                this.f23337d.setSubscribs(subscribs - 1);
                requireContext = this.f23338e.requireContext();
                productListFragment = this.f23338e;
                i = R.string.cancel_product_subscribe;
            }
            C1483z.m20581e(requireContext, productListFragment.getString(i));
            C7786c.m177c().m168l(new SubscribeEvent(this.f23337d));
            ProductAdapter productAdapter = this.f23338e.f23332i;
            C7261l.m1865c(productAdapter);
            productAdapter.notifyItemChanged(this.f23339f);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$c */
    /* loaded from: classes.dex */
    public static final class C5586c extends AbstractC5471c<ListEntity<ProductData>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5586c(Activity activity) {
            super(activity, false);
            ProductListFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            SmartRefreshLayout smartRefreshLayout = ProductListFragment.this.f23333j;
            C7261l.m1865c(smartRefreshLayout);
            smartRefreshLayout.m5115w();
            SmartRefreshLayout smartRefreshLayout2 = ProductListFragment.this.f23333j;
            C7261l.m1865c(smartRefreshLayout2);
            smartRefreshLayout2.m5120r();
            if (ProductListFragment.this.f23334k == 1) {
                ProductAdapter productAdapter = ProductListFragment.this.f23332i;
                C7261l.m1865c(productAdapter);
                if (!productAdapter.getData().isEmpty()) {
                    return;
                }
                LoadService loadService = ProductListFragment.this.f23335l;
                C7261l.m1865c(loadService);
                loadService.showCallback(C5354b.class);
            }
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<ProductData> listEntity) {
            SmartRefreshLayout smartRefreshLayout = ProductListFragment.this.f23333j;
            C7261l.m1865c(smartRefreshLayout);
            smartRefreshLayout.m5115w();
            SmartRefreshLayout smartRefreshLayout2 = ProductListFragment.this.f23333j;
            C7261l.m1865c(smartRefreshLayout2);
            smartRefreshLayout2.m5120r();
            LoadService loadService = ProductListFragment.this.f23335l;
            C7261l.m1865c(loadService);
            loadService.showSuccess();
            C7261l.m1865c(listEntity);
            List<ProductData> list = listEntity.getList();
            SmartRefreshLayout smartRefreshLayout3 = ProductListFragment.this.f23333j;
            C7261l.m1865c(smartRefreshLayout3);
            smartRefreshLayout3.m5142I(true);
            if (ProductListFragment.this.f23334k == 1) {
                ProductAdapter productAdapter = ProductListFragment.this.f23332i;
                C7261l.m1865c(productAdapter);
                productAdapter.setNewData(list);
            } else {
                ProductAdapter productAdapter2 = ProductListFragment.this.f23332i;
                C7261l.m1865c(productAdapter2);
                productAdapter2.addData((Collection) list);
            }
            if (list.size() < 10) {
                SmartRefreshLayout smartRefreshLayout4 = ProductListFragment.this.f23333j;
                C7261l.m1865c(smartRefreshLayout4);
                smartRefreshLayout4.m5142I(false);
            }
            ProductAdapter productAdapter3 = ProductListFragment.this.f23332i;
            C7261l.m1865c(productAdapter3);
            if (productAdapter3.getData().isEmpty()) {
                LoadService loadService2 = ProductListFragment.this.f23335l;
                C7261l.m1865c(loadService2);
                loadService2.showCallback(C5353a.class);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$d */
    /* loaded from: classes.dex */
    public static final class C5587d extends AbstractC7263m implements AbstractC7225a<Integer> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5587d() {
            super(0);
            ProductListFragment.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Integer mo803b() {
            return Integer.valueOf(m6755d());
        }

        /* renamed from: d */
        public final int m6755d() {
            return ProductListFragment.this.requireArguments().getInt("tab");
        }
    }

    public ProductListFragment() {
        AbstractC7130e m2081a;
        m2081a = C7132g.m2081a(new C5587d());
        this.f23336m = m2081a;
    }

    /* renamed from: Q */
    private final void m6761Q(ProductData productData, int i) {
        AbstractC5470b m7101b = C5482i.m7101b();
        C7261l.m1865c(productData);
        m7101b.m7164b0(productData.getId()).m2454k(C1477v.m20620g(this)).mo2376d(new C5585b(productData, this, i, this.f13549b));
    }

    /* renamed from: R */
    private final int m6760R() {
        return ((Number) this.f23336m.getValue()).intValue();
    }

    /* renamed from: S */
    public static final ProductListFragment m6759S(int i) {
        return f23329f.m6757a(i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        View view = this.f23330g;
        C7261l.m1865c(view);
        this.f23333j = (SmartRefreshLayout) view.findViewById(R.id.mRefresh);
        View view2 = this.f23330g;
        C7261l.m1865c(view2);
        View findViewById = view2.findViewById(R.id.recyclerView);
        C7261l.m1864d(findViewById, "mView!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f13549b, 1, false));
        recyclerView.m23733h(new C5396r.C5398b(this.f13549b).m7394c(R.color.colorDiver).m7393d(1.0f).m7392e(true).m7396a());
        ProductAdapter productAdapter = new ProductAdapter(R.layout.item_product_list);
        this.f23332i = productAdapter;
        C7261l.m1865c(productAdapter);
        productAdapter.bindToRecyclerView(recyclerView);
        SmartRefreshLayout smartRefreshLayout = this.f23333j;
        C7261l.m1865c(smartRefreshLayout);
        smartRefreshLayout.m5141J(false);
        SmartRefreshLayout smartRefreshLayout2 = this.f23333j;
        C7261l.m1865c(smartRefreshLayout2);
        smartRefreshLayout2.m5136O(this);
        ProductAdapter productAdapter2 = this.f23332i;
        C7261l.m1865c(productAdapter2);
        productAdapter2.setOnItemChildClickListener(this);
        ProductAdapter productAdapter3 = this.f23332i;
        C7261l.m1865c(productAdapter3);
        productAdapter3.setOnItemClickListener(this);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6758T();
        boolean z = UMConfigure.isInit;
    }

    /* renamed from: T */
    public final void m6758T() {
        C5482i.m7101b().m7203F(this.f23334k, m6760R(), this.f23331h).m2454k(C1477v.m20620g(this)).mo2376d(new C5586c(this.f13549b));
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23334k = 1;
        m6758T();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7786c.m177c().m164p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        this.f23330g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f23330g, this);
        this.f23335l = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        C7261l.m1863e(view, "view");
        ProductAdapter productAdapter = this.f23332i;
        C7261l.m1865c(productAdapter);
        ProductData item = productAdapter.getItem(i);
        if (view.getId() == R.id.tv_follow) {
            if (ApplicationC5344b.f22811h.m14597l()) {
                C5377i.m7491w(this.f13549b);
            } else {
                m6761Q(item, i);
            }
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        C7261l.m1863e(view, "view");
        ProductAdapter productAdapter = this.f23332i;
        C7261l.m1865c(productAdapter);
        ProductData item = productAdapter.getItem(i);
        Bundle bundle = new Bundle();
        C7261l.m1865c(item);
        bundle.putString("id", item.getId());
        bundle.putString("title", item.getTitle());
        bundle.putString("icon", item.getIcon());
        bundle.putString("image", item.getImage());
        bundle.putString("subscribes", item.getSubscribs() + "");
        bundle.putString("hots", item.getPlays());
        bundle.putString("videos", item.getVideos());
        bundle.putString("nation", item.getNation());
        bundle.putInt("isSub", item.getIs_subscrib());
        C5377i.m7523O(this.f13549b, ProductDetailActivity.class, bundle);
    }

    @AbstractC7802m
    public final void onProductFollowEvent(SubscribeEvent subscribeEvent) {
        C7261l.m1863e(subscribeEvent, "event");
        ProductAdapter productAdapter = this.f23332i;
        C7261l.m1865c(productAdapter);
        List<ProductData> data = productAdapter.getData();
        C7261l.m1864d(data, "productAdapter!!.data");
        ProductData item = subscribeEvent.getItem();
        if (m6760R() == 0 && item.getIs_subscrib() == 1) {
            LoadService<?> loadService = this.f23335l;
            if (loadService != null) {
                loadService.showSuccess();
            }
            ProductAdapter productAdapter2 = this.f23332i;
            if (productAdapter2 == null) {
                return;
            }
            productAdapter2.addData((ProductAdapter) item);
            return;
        }
        for (ProductData productData : data) {
            if (C7261l.m1867a(item.getId(), productData.getId())) {
                if (item.getIs_subscrib() == 1) {
                    productData.setIs_subscrib(1);
                } else {
                    productData.setIs_subscrib(0);
                    if (m6760R() == 0) {
                        data.remove(productData);
                        if (data.isEmpty()) {
                            LoadService<?> loadService2 = this.f23335l;
                            C7261l.m1865c(loadService2);
                            loadService2.showCallback(C5353a.class);
                        }
                    }
                }
                ProductAdapter productAdapter3 = this.f23332i;
                C7261l.m1865c(productAdapter3);
                productAdapter3.notifyDataSetChanged();
            }
        }
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        m6758T();
    }

    @AbstractC7802m
    public final void onSelectEvent(C5382l c5382l) {
        C7261l.m1863e(c5382l, "event");
        if (!this.f13552e.booleanValue()) {
            return;
        }
        this.f23331h = c5382l.m7443a();
        this.f23334k = 1;
        SmartRefreshLayout smartRefreshLayout = this.f23333j;
        C7261l.m1865c(smartRefreshLayout);
        smartRefreshLayout.m5122p();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23334k++;
        m6758T();
    }
}
