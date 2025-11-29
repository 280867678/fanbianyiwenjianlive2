package com.limit.cache.p348ui.page.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5416v;
import com.limit.cache.adapter.ProductMatchKeywordsAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductData;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.page.main.ProductDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.search.SearchProductFragment */
/* loaded from: classes.dex */
public final class SearchProductFragment extends LazyFragment implements AbstractC6546h {

    /* renamed from: f */
    public static final C6327a f24915f = new C6327a(null);

    /* renamed from: g */
    private ProductMatchKeywordsAdapter f24916g;

    /* renamed from: h */
    private int f24917h = 1;

    /* renamed from: i */
    private String f24918i = "";

    /* renamed from: com.limit.cache.ui.page.search.SearchProductFragment$a */
    /* loaded from: classes.dex */
    public static final class C6327a {
        private C6327a() {
        }

        public /* synthetic */ C6327a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final SearchProductFragment m5835a(String str, Integer num) {
            C7603l.m1980e(str, "mKeyWords");
            SearchProductFragment searchProductFragment = new SearchProductFragment();
            Bundle bundle = new Bundle();
            bundle.putString("keywords", str);
            bundle.putInt("itemCount", num == null ? 0 : num.intValue());
            searchProductFragment.setArguments(bundle);
            return searchProductFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchProductFragment$b */
    /* loaded from: classes.dex */
    public static final class C6328b extends AbstractC5583c<ListEntity<ProductData>> {
        C6328b(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            View view = SearchProductFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
            View view3 = SearchProductFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5247r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<ProductData> listEntity) {
            List<ProductData> list;
            View view = SearchProductFragment.this.getView();
            Object obj = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
            View view2 = SearchProductFragment.this.getView();
            ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.mRefresh))).m5247r();
            boolean z = true;
            if (SearchProductFragment.this.f24917h != 1) {
                if ((listEntity == null ? null : listEntity.getList()) != null) {
                    List<ProductData> list2 = listEntity.getList();
                    C7603l.m1981d(list2, "t.list");
                    if (!list2.isEmpty()) {
                        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = SearchProductFragment.this.f24916g;
                        if (productMatchKeywordsAdapter == null) {
                            return;
                        }
                        productMatchKeywordsAdapter.addData((Collection) listEntity.getList());
                        return;
                    }
                }
                View view3 = SearchProductFragment.this.getView();
                if (view3 != null) {
                    obj = view3.findViewById(R$id.mRefresh);
                }
                ((SmartRefreshLayout) obj).m5269I(false);
                return;
            }
            if (listEntity == null || (list = listEntity.getList()) == null || !list.isEmpty()) {
                z = false;
            }
            if (!z) {
                ProductMatchKeywordsAdapter productMatchKeywordsAdapter2 = SearchProductFragment.this.f24916g;
                if (productMatchKeywordsAdapter2 == null) {
                    return;
                }
                if (listEntity != null) {
                    obj = listEntity.getList();
                }
                productMatchKeywordsAdapter2.setNewData(obj);
                return;
            }
            ProductMatchKeywordsAdapter productMatchKeywordsAdapter3 = SearchProductFragment.this.f24916g;
            if (productMatchKeywordsAdapter3 == null) {
                return;
            }
            LayoutInflater from = LayoutInflater.from(SearchProductFragment.this.getContext());
            View view4 = SearchProductFragment.this.getView();
            if (view4 != null) {
                obj = view4.findViewById(R$id.rvSearchResult);
            }
            productMatchKeywordsAdapter3.setEmptyView(from.inflate(R.layout.empty_activity_two, (ViewGroup) obj, false));
        }
    }

    /* renamed from: com.limit.cache.ui.page.search.SearchProductFragment$c */
    /* loaded from: classes.dex */
    public static final class C6329c extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ ProductData f24920d;

        /* renamed from: e */
        final /* synthetic */ SearchProductFragment f24921e;

        /* renamed from: f */
        final /* synthetic */ int f24922f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6329c(ProductData productData, SearchProductFragment searchProductFragment, int i, Activity activity) {
            super(activity, true);
            this.f24920d = productData;
            this.f24921e = searchProductFragment;
            this.f24922f = i;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            SearchProductFragment searchProductFragment;
            Activity activity;
            int i;
            ProductData productData = this.f24920d;
            int i2 = 0;
            if (productData != null && productData.getIs_subscrib() == 0) {
                this.f24920d.setIs_subscrib(1);
                ProductData productData2 = this.f24920d;
                productData2.setSubscribs(productData2.getSubscribs() + 1);
                searchProductFragment = this.f24921e;
                activity = searchProductFragment.f13691b;
                i = R.string.product_subscribe;
            } else {
                ProductData productData3 = this.f24920d;
                if (productData3 != null) {
                    productData3.setIs_subscrib(0);
                }
                ProductData productData4 = this.f24920d;
                if (productData4 != null) {
                    if (productData4 != null) {
                        i2 = productData4.getSubscribs() - 1;
                    }
                    productData4.setSubscribs(i2);
                }
                searchProductFragment = this.f24921e;
                activity = searchProductFragment.f13691b;
                i = R.string.cancel_product_subscribe;
            }
            C1467b0.m21713e(activity, searchProductFragment.getString(i));
            ProductMatchKeywordsAdapter productMatchKeywordsAdapter = this.f24921e.f24916g;
            if (productMatchKeywordsAdapter == null) {
                return;
            }
            productMatchKeywordsAdapter.notifyItemChanged(this.f24922f);
        }
    }

    /* renamed from: T */
    private final void m5841T() {
        C5594i.m7839b().m7946O(this.f24918i, this.f24917h).m2583k(C1493w.m21633g(this)).mo2505d(new C6328b(this.f13691b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static final void m5840U(SearchProductFragment searchProductFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(searchProductFragment, "this$0");
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = searchProductFragment.f24916g;
        String str = null;
        ProductData item = productMatchKeywordsAdapter == null ? null : productMatchKeywordsAdapter.getItem(i);
        Bundle bundle = new Bundle();
        bundle.putString("id", item == null ? null : item.getId());
        bundle.putString("title", item == null ? null : item.getTitle());
        bundle.putString("icon", item == null ? null : item.getIcon());
        bundle.putString("image", item == null ? null : item.getImage());
        StringBuilder sb = new StringBuilder();
        sb.append(item == null ? null : Integer.valueOf(item.getSubscribs()));
        sb.append("");
        bundle.putString("subscribes", sb.toString());
        bundle.putString("hots", item == null ? null : item.getPlays());
        bundle.putString("videos", item == null ? null : item.getVideos());
        if (item != null) {
            str = item.getNation();
        }
        bundle.putString("nation", str);
        bundle.putInt("isSub", item == null ? 0 : item.getIs_subscrib());
        C5477j.m8321V(searchProductFragment.f13691b, ProductDetailActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public static final void m5839V(SearchProductFragment searchProductFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(searchProductFragment, "this$0");
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = searchProductFragment.f24916g;
        String str = null;
        ProductData item = productMatchKeywordsAdapter == null ? null : productMatchKeywordsAdapter.getItem(i);
        if (view.getId() == R.id.tv_follow) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                C5477j.m8341B(searchProductFragment.f13691b);
                return;
            }
            AbstractC5582b m7839b = C5594i.m7839b();
            if (item != null) {
                str = item.getId();
            }
            m7839b.m7873q0(str).m2583k(C1493w.m21633g(searchProductFragment)).mo2505d(new C6329c(item, searchProductFragment, i, searchProductFragment.f13691b));
        }
    }

    /* renamed from: Y */
    private final void m5836Y(Integer num) {
        String str = "关键词:" + this.f24918i + ",搜到" + num + "个出品方";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C5677p.m7640f(getContext(), R.color.colorPrimary)), str.length() - (String.valueOf(num).length() + 4), str.length() - 4, 33);
        View view = getView();
        View view2 = null;
        ((TextView) (view == null ? null : view.findViewById(R$id.tv_search_hint))).setText(spannableStringBuilder);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.tv_search_hint);
        }
        ((TextView) view2).setVisibility(0);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        String string;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("keywords")) != null) {
            str = string;
        }
        this.f24918i = str;
        Bundle arguments2 = getArguments();
        m5836Y(Integer.valueOf(arguments2 == null ? 0 : arguments2.getInt("itemCount")));
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.rvSearchResult))).setNestedScrollingEnabled(false);
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5263O(this);
        this.f24916g = new ProductMatchKeywordsAdapter(this.f24918i, R.layout.item_product_list);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5269I(true);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).m5268J(false);
        View view6 = getView();
        ((RecyclerView) (view6 == null ? null : view6.findViewById(R$id.rvSearchResult))).setLayoutManager(new LinearLayoutManager(this.f13691b));
        View view7 = getView();
        ((RecyclerView) (view7 == null ? null : view7.findViewById(R$id.rvSearchResult))).setAdapter(this.f24916g);
        View view8 = getView();
        if (view8 != null) {
            view2 = view8.findViewById(R$id.rvSearchResult);
        }
        ((RecyclerView) view2).m24767h(new C5416v(2, 16, true));
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = this.f24916g;
        if (productMatchKeywordsAdapter != null) {
            productMatchKeywordsAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.f
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view9, int i) {
                    SearchProductFragment.m5840U(SearchProductFragment.this, baseQuickAdapter, view9, i);
                }
            });
        }
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter2 = this.f24916g;
        if (productMatchKeywordsAdapter2 == null) {
            return;
        }
        productMatchKeywordsAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.search.e
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view9, int i) {
                SearchProductFragment.m5839V(SearchProductFragment.this, baseQuickAdapter, view9, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m5841T();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24917h++;
        m5841T();
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_sub_search, (ViewGroup) null);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        View view = getView();
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5269I(true);
        this.f24917h = 1;
        m5841T();
    }
}
