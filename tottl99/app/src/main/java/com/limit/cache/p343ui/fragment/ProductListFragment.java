package com.limit.cache.p343ui.fragment;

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
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.ProductAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductData;
import com.limit.cache.bean.SubscribeEvent;
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5357l;
import com.limit.cache.p337d.C5371r;
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.main.ProductDetailActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.UMConfigure;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.AbstractC7103e;
import p423f.C7105g;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.ProductListFragment */
/* loaded from: classes.dex */
public final class ProductListFragment extends LazyFragment implements AbstractC6177h, BaseQuickAdapter.OnItemChildClickListener, BaseQuickAdapter.OnItemClickListener, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5558a f21177f = new C5558a(null);

    /* renamed from: g */
    private View f21178g;

    /* renamed from: h */
    private int f21179h;

    /* renamed from: i */
    private ProductAdapter f21180i;

    /* renamed from: j */
    private SmartRefreshLayout f21181j;

    /* renamed from: k */
    private int f21182k = 1;

    /* renamed from: l */
    private LoadService<?> f21183l;

    /* renamed from: m */
    private final AbstractC7103e f21184m;

    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$a */
    /* loaded from: classes.dex */
    public static final class C5558a {
        private C5558a() {
        }

        public /* synthetic */ C5558a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final ProductListFragment mo21247a(int i) {
            ProductListFragment productListFragment = new ProductListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("tab", i);
            productListFragment.setArguments(bundle);
            return productListFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$b */
    /* loaded from: classes.dex */
    public static final class C5559b extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ ProductData f21185d;

        /* renamed from: e */
        final /* synthetic */ ProductListFragment f21186e;

        /* renamed from: f */
        final /* synthetic */ int f21187f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5559b(ProductData productData, ProductListFragment productListFragment, int i, Activity activity) {
            super(activity, true);
            this.f21185d = productData;
            this.f21186e = productListFragment;
            this.f21187f = i;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            Context requireContext;
            ProductListFragment productListFragment;
            int i;
            int subscribs = this.f21185d.getSubscribs();
            if (this.f21185d.getIs_subscrib() == 0) {
                this.f21185d.setIs_subscrib(1);
                this.f21185d.setSubscribs(subscribs + 1);
                requireContext = this.f21186e.requireContext();
                productListFragment = this.f21186e;
                i = R.string.product_subscribe;
            } else {
                this.f21185d.setIs_subscrib(0);
                this.f21185d.setSubscribs(subscribs - 1);
                requireContext = this.f21186e.requireContext();
                productListFragment = this.f21186e;
                i = R.string.cancel_product_subscribe;
            }
            C1465z.m7463e(requireContext, productListFragment.getString(i));
            C7759c.m32683c().mo26425l(new SubscribeEvent(this.f21185d));
            ProductAdapter productAdapter = this.f21186e.f21180i;
            C7234l.m30615c(productAdapter);
            productAdapter.notifyItemChanged(this.f21187f);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$c */
    /* loaded from: classes.dex */
    public static final class C5560c extends AbstractC5445c<ListEntity<ProductData>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5560c(Activity activity) {
            super(activity, false);
            ProductListFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            SmartRefreshLayout smartRefreshLayout = ProductListFragment.this.f21181j;
            C7234l.m30615c(smartRefreshLayout);
            smartRefreshLayout.mo22393w();
            SmartRefreshLayout smartRefreshLayout2 = ProductListFragment.this.f21181j;
            C7234l.m30615c(smartRefreshLayout2);
            smartRefreshLayout2.mo22382r();
            if (ProductListFragment.this.f21182k == 1) {
                ProductAdapter productAdapter = ProductListFragment.this.f21180i;
                C7234l.m30615c(productAdapter);
                if (!productAdapter.getData().isEmpty()) {
                    return;
                }
                LoadService loadService = ProductListFragment.this.f21183l;
                C7234l.m30615c(loadService);
                loadService.showCallback(C5329b.class);
            }
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<ProductData> listEntity) {
            SmartRefreshLayout smartRefreshLayout = ProductListFragment.this.f21181j;
            C7234l.m30615c(smartRefreshLayout);
            smartRefreshLayout.mo22393w();
            SmartRefreshLayout smartRefreshLayout2 = ProductListFragment.this.f21181j;
            C7234l.m30615c(smartRefreshLayout2);
            smartRefreshLayout2.mo22382r();
            LoadService loadService = ProductListFragment.this.f21183l;
            C7234l.m30615c(loadService);
            loadService.showSuccess();
            C7234l.m30615c(listEntity);
            List<ProductData> list = listEntity.getList();
            SmartRefreshLayout smartRefreshLayout3 = ProductListFragment.this.f21181j;
            C7234l.m30615c(smartRefreshLayout3);
            smartRefreshLayout3.mo22350I(true);
            if (ProductListFragment.this.f21182k == 1) {
                ProductAdapter productAdapter = ProductListFragment.this.f21180i;
                C7234l.m30615c(productAdapter);
                productAdapter.setNewData(list);
            } else {
                ProductAdapter productAdapter2 = ProductListFragment.this.f21180i;
                C7234l.m30615c(productAdapter2);
                productAdapter2.addData((Collection) list);
            }
            if (list.size() < 10) {
                SmartRefreshLayout smartRefreshLayout4 = ProductListFragment.this.f21181j;
                C7234l.m30615c(smartRefreshLayout4);
                smartRefreshLayout4.mo22350I(false);
            }
            ProductAdapter productAdapter3 = ProductListFragment.this.f21180i;
            C7234l.m30615c(productAdapter3);
            if (productAdapter3.getData().isEmpty()) {
                LoadService loadService2 = ProductListFragment.this.f21183l;
                C7234l.m30615c(loadService2);
                loadService2.showCallback(C5328a.class);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.ProductListFragment$d */
    /* loaded from: classes.dex */
    public static final class C5561d extends AbstractC7236m implements AbstractC7198a<Integer> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5561d() {
            super(0);
            ProductListFragment.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Integer mo21221b() {
            return Integer.valueOf(mo21249d());
        }

        /* renamed from: d */
        public final int mo21249d() {
            return ProductListFragment.this.requireArguments().getInt("tab");
        }
    }

    public ProductListFragment() {
        AbstractC7103e m30382a;
        m30382a = C7105g.m30382a(new C5561d());
        this.f21184m = m30382a;
    }

    /* renamed from: Q */
    private final void m24758Q(ProductData productData, int i) {
        AbstractC5444b m24297b = C5456i.m24297b();
        C7234l.m30615c(productData);
        m24297b.mo21027b0(productData.getId()).mo24599k(C1459v.m7425g(this)).mo24598d(new C5559b(productData, this, i, this.f13543b));
    }

    /* renamed from: R */
    private final int m24759R() {
        return ((Number) this.f21184m.getValue()).intValue();
    }

    /* renamed from: S */
    public static final ProductListFragment m24760S(int i) {
        return f21177f.mo21247a(i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        View view = this.f21178g;
        C7234l.m30615c(view);
        this.f21181j = (SmartRefreshLayout) view.findViewById(R.id.mRefresh);
        View view2 = this.f21178g;
        C7234l.m30615c(view2);
        View findViewById = view2.findViewById(R.id.recyclerView);
        C7234l.m30616d(findViewById, "mView!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f13543b, 1, false));
        recyclerView.mo3835h(new C5371r.C5373b(this.f13543b).mo20849c(R.color.colorDiver).mo20850d(1.0f).mo20851e(true).mo20847a());
        ProductAdapter productAdapter = new ProductAdapter(R.layout.item_product_list);
        this.f21180i = productAdapter;
        C7234l.m30615c(productAdapter);
        productAdapter.bindToRecyclerView(recyclerView);
        SmartRefreshLayout smartRefreshLayout = this.f21181j;
        C7234l.m30615c(smartRefreshLayout);
        smartRefreshLayout.mo22351J(false);
        SmartRefreshLayout smartRefreshLayout2 = this.f21181j;
        C7234l.m30615c(smartRefreshLayout2);
        smartRefreshLayout2.mo22356O(this);
        ProductAdapter productAdapter2 = this.f21180i;
        C7234l.m30615c(productAdapter2);
        productAdapter2.setOnItemChildClickListener(this);
        ProductAdapter productAdapter3 = this.f21180i;
        C7234l.m30615c(productAdapter3);
        productAdapter3.setOnItemClickListener(this);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        mo21244T();
        boolean z = UMConfigure.isInit;
    }

    /* renamed from: T */
    public final void mo21244T() {
        C5456i.m24297b().mo20988F(this.f21182k, m24759R(), this.f21179h).mo24599k(C1459v.m7425g(this)).mo24598d(new C5560c(this.f13543b));
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21182k = 1;
        mo21244T();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7759c.m32683c().mo26426p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        this.f21178g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f21178g, this);
        this.f21183l = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        C7234l.m30617e(view, "view");
        ProductAdapter productAdapter = this.f21180i;
        C7234l.m30615c(productAdapter);
        ProductData item = productAdapter.getItem(i);
        if (view.getId() == R.id.tv_follow) {
            if (ApplicationC5319b.f20658h.mo12209l()) {
                C5352i.m23845w(this.f13543b);
            } else {
                m24758Q(item, i);
            }
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        C7234l.m30617e(view, "view");
        ProductAdapter productAdapter = this.f21180i;
        C7234l.m30615c(productAdapter);
        ProductData item = productAdapter.getItem(i);
        Bundle bundle = new Bundle();
        C7234l.m30615c(item);
        bundle.putString("id", item.getId());
        bundle.putString("title", item.getTitle());
        bundle.putString("icon", item.getIcon());
        bundle.putString("image", item.getImage());
        bundle.putString("subscribes", item.getSubscribs() + "");
        bundle.putString("hots", item.getPlays());
        bundle.putString("videos", item.getVideos());
        bundle.putString("nation", item.getNation());
        bundle.putInt("isSub", item.getIs_subscrib());
        C5352i.m23813O(this.f13543b, ProductDetailActivity.class, bundle);
    }

    @AbstractC7775m
    public final void onProductFollowEvent(SubscribeEvent subscribeEvent) {
        C7234l.m30617e(subscribeEvent, "event");
        ProductAdapter productAdapter = this.f21180i;
        C7234l.m30615c(productAdapter);
        List<ProductData> data = productAdapter.getData();
        C7234l.m30616d(data, "productAdapter!!.data");
        ProductData item = subscribeEvent.getItem();
        if (m24759R() == 0 && item.getIs_subscrib() == 1) {
            LoadService<?> loadService = this.f21183l;
            if (loadService != null) {
                loadService.showSuccess();
            }
            ProductAdapter productAdapter2 = this.f21180i;
            if (productAdapter2 == null) {
                return;
            }
            productAdapter2.addData((ProductAdapter) item);
            return;
        }
        for (ProductData productData : data) {
            if (C7234l.m30613a(item.getId(), productData.getId())) {
                if (item.getIs_subscrib() == 1) {
                    productData.setIs_subscrib(1);
                } else {
                    productData.setIs_subscrib(0);
                    if (m24759R() == 0) {
                        data.remove(productData);
                        if (data.isEmpty()) {
                            LoadService<?> loadService2 = this.f21183l;
                            C7234l.m30615c(loadService2);
                            loadService2.showCallback(C5328a.class);
                        }
                    }
                }
                ProductAdapter productAdapter3 = this.f21180i;
                C7234l.m30615c(productAdapter3);
                productAdapter3.notifyDataSetChanged();
            }
        }
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        mo21244T();
    }

    @AbstractC7775m
    public final void onSelectEvent(C5357l c5357l) {
        C7234l.m30617e(c5357l, "event");
        if (!this.f13546e.booleanValue()) {
            return;
        }
        this.f21179h = c5357l.mo20835a();
        this.f21182k = 1;
        SmartRefreshLayout smartRefreshLayout = this.f21181j;
        C7234l.m30615c(smartRefreshLayout);
        smartRefreshLayout.mo22380p();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21182k++;
        mo21244T();
    }
}
