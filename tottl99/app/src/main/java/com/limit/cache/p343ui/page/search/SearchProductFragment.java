package com.limit.cache.p343ui.page.search;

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
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5299r;
import com.limit.cache.adapter.ProductMatchKeywordsAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductData;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p343ui.page.main.ProductDetailActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.search.SearchProductFragment */
/* loaded from: classes.dex */
public final class SearchProductFragment extends LazyFragment implements AbstractC6177h {

    /* renamed from: f */
    public static final C6005a f22110f = new C6005a(null);

    /* renamed from: g */
    private ProductMatchKeywordsAdapter f22111g;

    /* renamed from: h */
    private int f22112h = 1;

    /* renamed from: i */
    private String f22113i = "";

    /* renamed from: com.limit.cache.ui.page.search.SearchProductFragment$a */
    /* loaded from: classes.dex */
    public static final class C6005a {
        private C6005a() {
        }

        public /* synthetic */ C6005a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final SearchProductFragment mo21701a(String str, Integer num) {
            C7234l.m30617e(str, "mKeyWords");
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
    public static final class C6006b extends AbstractC5445c<ListEntity<ProductData>> {
        C6006b(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            View view = SearchProductFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22393w();
            View view3 = SearchProductFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).mo22382r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<ProductData> listEntity) {
            List<ProductData> list;
            View view = SearchProductFragment.this.getView();
            Object obj = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22393w();
            View view2 = SearchProductFragment.this.getView();
            ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.mRefresh))).mo22382r();
            boolean z = true;
            if (SearchProductFragment.this.f22112h != 1) {
                if ((listEntity == null ? null : listEntity.getList()) != null) {
                    List<ProductData> list2 = listEntity.getList();
                    C7234l.m30616d(list2, "t.list");
                    if (!list2.isEmpty()) {
                        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = SearchProductFragment.this.f22111g;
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
                ((SmartRefreshLayout) obj).mo22350I(false);
                return;
            }
            if (listEntity == null || (list = listEntity.getList()) == null || !list.isEmpty()) {
                z = false;
            }
            if (!z) {
                ProductMatchKeywordsAdapter productMatchKeywordsAdapter2 = SearchProductFragment.this.f22111g;
                if (productMatchKeywordsAdapter2 == null) {
                    return;
                }
                if (listEntity != null) {
                    obj = listEntity.getList();
                }
                productMatchKeywordsAdapter2.setNewData(obj);
                return;
            }
            ProductMatchKeywordsAdapter productMatchKeywordsAdapter3 = SearchProductFragment.this.f22111g;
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
    public static final class C6007c extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ ProductData f22115d;

        /* renamed from: e */
        final /* synthetic */ SearchProductFragment f22116e;

        /* renamed from: f */
        final /* synthetic */ int f22117f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6007c(ProductData productData, SearchProductFragment searchProductFragment, int i, Activity activity) {
            super(activity, true);
            this.f22115d = productData;
            this.f22116e = searchProductFragment;
            this.f22117f = i;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            SearchProductFragment searchProductFragment;
            Activity activity;
            int i;
            ProductData productData = this.f22115d;
            int i2 = 0;
            if (productData != null && productData.getIs_subscrib() == 0) {
                this.f22115d.setIs_subscrib(1);
                ProductData productData2 = this.f22115d;
                productData2.setSubscribs(productData2.getSubscribs() + 1);
                searchProductFragment = this.f22116e;
                activity = searchProductFragment.f13543b;
                i = R.string.product_subscribe;
            } else {
                ProductData productData3 = this.f22115d;
                if (productData3 != null) {
                    productData3.setIs_subscrib(0);
                }
                ProductData productData4 = this.f22115d;
                if (productData4 != null) {
                    if (productData4 != null) {
                        i2 = productData4.getSubscribs() - 1;
                    }
                    productData4.setSubscribs(i2);
                }
                searchProductFragment = this.f22116e;
                activity = searchProductFragment.f13543b;
                i = R.string.cancel_product_subscribe;
            }
            C1465z.m7463e(activity, searchProductFragment.getString(i));
            ProductMatchKeywordsAdapter productMatchKeywordsAdapter = this.f22116e.f22111g;
            if (productMatchKeywordsAdapter == null) {
                return;
            }
            productMatchKeywordsAdapter.notifyItemChanged(this.f22117f);
        }
    }

    /* renamed from: O */
    private final void m26286O() {
        C5456i.m24297b().mo20992H(this.f22113i, this.f22112h).mo24599k(C1459v.m7425g(this)).mo24598d(new C6006b(this.f13543b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m26287P(SearchProductFragment searchProductFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(searchProductFragment, "this$0");
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = searchProductFragment.f22111g;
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
        C5352i.m23813O(searchProductFragment.f13543b, ProductDetailActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public static final void m26288Q(SearchProductFragment searchProductFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(searchProductFragment, "this$0");
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = searchProductFragment.f22111g;
        String str = null;
        ProductData item = productMatchKeywordsAdapter == null ? null : productMatchKeywordsAdapter.getItem(i);
        if (view.getId() == R.id.tv_follow) {
            if (ApplicationC5319b.f20658h.mo12209l()) {
                C5352i.m23845w(searchProductFragment.f13543b);
                return;
            }
            AbstractC5444b m24297b = C5456i.m24297b();
            if (item != null) {
                str = item.getId();
            }
            m24297b.mo21027b0(str).mo24599k(C1459v.m7425g(searchProductFragment)).mo24598d(new C6007c(item, searchProductFragment, i, searchProductFragment.f13543b));
        }
    }

    /* renamed from: T */
    private final void m26291T(Integer num) {
        String str = "关键词:" + this.f22113i + ",搜到" + num + "个出品方";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C5508k.m24456f(getContext(), R.color.colorPrimary)), str.length() - (String.valueOf(num).length() + 4), str.length() - 4, 33);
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
    /* renamed from: K */
    public void mo12193K() {
        String string;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("keywords")) != null) {
            str = string;
        }
        this.f22113i = str;
        Bundle arguments2 = getArguments();
        m26291T(Integer.valueOf(arguments2 == null ? 0 : arguments2.getInt("itemCount")));
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.rvSearchResult))).setNestedScrollingEnabled(false);
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).mo22356O(this);
        this.f22111g = new ProductMatchKeywordsAdapter(this.f22113i, R.layout.item_product_list);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).mo22350I(true);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).mo22351J(false);
        View view6 = getView();
        ((RecyclerView) (view6 == null ? null : view6.findViewById(R$id.rvSearchResult))).setLayoutManager(new LinearLayoutManager(this.f13543b));
        View view7 = getView();
        ((RecyclerView) (view7 == null ? null : view7.findViewById(R$id.rvSearchResult))).setAdapter(this.f22111g);
        View view8 = getView();
        if (view8 != null) {
            view2 = view8.findViewById(R$id.rvSearchResult);
        }
        ((RecyclerView) view2).mo3835h(new C5299r(2, 16, true));
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = this.f22111g;
        if (productMatchKeywordsAdapter != null) {
            productMatchKeywordsAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.f
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view9, int i) {
                    SearchProductFragment.m26287P(SearchProductFragment.this, baseQuickAdapter, view9, i);
                }
            });
        }
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter2 = this.f22111g;
        if (productMatchKeywordsAdapter2 == null) {
            return;
        }
        productMatchKeywordsAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.search.e
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view9, int i) {
                SearchProductFragment.m26288Q(SearchProductFragment.this, baseQuickAdapter, view9, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m26286O();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        View view = getView();
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22350I(true);
        this.f22112h = 1;
        m26286O();
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_sub_search, (ViewGroup) null);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f22112h++;
        m26286O();
    }
}
