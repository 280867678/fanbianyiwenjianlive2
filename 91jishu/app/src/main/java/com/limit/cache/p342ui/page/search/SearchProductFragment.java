package com.limit.cache.p342ui.page.search;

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
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5324r;
import com.limit.cache.adapter.ProductMatchKeywordsAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductData;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p342ui.page.main.ProductDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.search.SearchProductFragment */
/* loaded from: classes.dex */
public final class SearchProductFragment extends LazyFragment implements AbstractC6204h {

    /* renamed from: f */
    public static final C6032a f24262f = new C6032a(null);

    /* renamed from: g */
    private ProductMatchKeywordsAdapter f24263g;

    /* renamed from: h */
    private int f24264h = 1;

    /* renamed from: i */
    private String f24265i = "";

    /* renamed from: com.limit.cache.ui.page.search.SearchProductFragment$a */
    /* loaded from: classes.dex */
    public static final class C6032a {
        private C6032a() {
        }

        public /* synthetic */ C6032a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final SearchProductFragment m5575a(String str, Integer num) {
            C7261l.m1863e(str, "mKeyWords");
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
    public static final class C6033b extends AbstractC5471c<ListEntity<ProductData>> {
        C6033b(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            View view = SearchProductFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
            View view3 = SearchProductFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5120r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<ProductData> listEntity) {
            List<ProductData> list;
            View view = SearchProductFragment.this.getView();
            Object obj = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
            View view2 = SearchProductFragment.this.getView();
            ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.mRefresh))).m5120r();
            boolean z = true;
            if (SearchProductFragment.this.f24264h != 1) {
                if ((listEntity == null ? null : listEntity.getList()) != null) {
                    List<ProductData> list2 = listEntity.getList();
                    C7261l.m1864d(list2, "t.list");
                    if (!list2.isEmpty()) {
                        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = SearchProductFragment.this.f24263g;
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
                ((SmartRefreshLayout) obj).m5142I(false);
                return;
            }
            if (listEntity == null || (list = listEntity.getList()) == null || !list.isEmpty()) {
                z = false;
            }
            if (!z) {
                ProductMatchKeywordsAdapter productMatchKeywordsAdapter2 = SearchProductFragment.this.f24263g;
                if (productMatchKeywordsAdapter2 == null) {
                    return;
                }
                if (listEntity != null) {
                    obj = listEntity.getList();
                }
                productMatchKeywordsAdapter2.setNewData(obj);
                return;
            }
            ProductMatchKeywordsAdapter productMatchKeywordsAdapter3 = SearchProductFragment.this.f24263g;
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
    public static final class C6034c extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ ProductData f24267d;

        /* renamed from: e */
        final /* synthetic */ SearchProductFragment f24268e;

        /* renamed from: f */
        final /* synthetic */ int f24269f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6034c(ProductData productData, SearchProductFragment searchProductFragment, int i, Activity activity) {
            super(activity, true);
            this.f24267d = productData;
            this.f24268e = searchProductFragment;
            this.f24269f = i;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            SearchProductFragment searchProductFragment;
            Activity activity;
            int i;
            ProductData productData = this.f24267d;
            int i2 = 0;
            if (productData != null && productData.getIs_subscrib() == 0) {
                this.f24267d.setIs_subscrib(1);
                ProductData productData2 = this.f24267d;
                productData2.setSubscribs(productData2.getSubscribs() + 1);
                searchProductFragment = this.f24268e;
                activity = searchProductFragment.f13549b;
                i = R.string.product_subscribe;
            } else {
                ProductData productData3 = this.f24267d;
                if (productData3 != null) {
                    productData3.setIs_subscrib(0);
                }
                ProductData productData4 = this.f24267d;
                if (productData4 != null) {
                    if (productData4 != null) {
                        i2 = productData4.getSubscribs() - 1;
                    }
                    productData4.setSubscribs(i2);
                }
                searchProductFragment = this.f24268e;
                activity = searchProductFragment.f13549b;
                i = R.string.cancel_product_subscribe;
            }
            C1483z.m20581e(activity, searchProductFragment.getString(i));
            ProductMatchKeywordsAdapter productMatchKeywordsAdapter = this.f24268e.f24263g;
            if (productMatchKeywordsAdapter == null) {
                return;
            }
            productMatchKeywordsAdapter.notifyItemChanged(this.f24269f);
        }
    }

    /* renamed from: O */
    private final void m5581O() {
        C5482i.m7101b().m7199H(this.f24265i, this.f24264h).m2454k(C1477v.m20620g(this)).mo2376d(new C6033b(this.f13549b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m5580P(SearchProductFragment searchProductFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(searchProductFragment, "this$0");
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = searchProductFragment.f24263g;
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
        C5377i.m7523O(searchProductFragment.f13549b, ProductDetailActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public static final void m5579Q(SearchProductFragment searchProductFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(searchProductFragment, "this$0");
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = searchProductFragment.f24263g;
        String str = null;
        ProductData item = productMatchKeywordsAdapter == null ? null : productMatchKeywordsAdapter.getItem(i);
        if (view.getId() == R.id.tv_follow) {
            if (ApplicationC5344b.f22811h.m14597l()) {
                C5377i.m7491w(searchProductFragment.f13549b);
                return;
            }
            AbstractC5470b m7101b = C5482i.m7101b();
            if (item != null) {
                str = item.getId();
            }
            m7101b.m7164b0(str).m2454k(C1477v.m20620g(searchProductFragment)).mo2376d(new C6034c(item, searchProductFragment, i, searchProductFragment.f13549b));
        }
    }

    /* renamed from: T */
    private final void m5576T(Integer num) {
        String str = "关键词:" + this.f24265i + ",搜到" + num + "个出品方";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C5534k.m6985f(getContext(), R.color.colorPrimary)), str.length() - (String.valueOf(num).length() + 4), str.length() - 4, 33);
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
    public void mo5551K() {
        String string;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("keywords")) != null) {
            str = string;
        }
        this.f24265i = str;
        Bundle arguments2 = getArguments();
        m5576T(Integer.valueOf(arguments2 == null ? 0 : arguments2.getInt("itemCount")));
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.rvSearchResult))).setNestedScrollingEnabled(false);
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5136O(this);
        this.f24263g = new ProductMatchKeywordsAdapter(this.f24265i, R.layout.item_product_list);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5142I(true);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).m5141J(false);
        View view6 = getView();
        ((RecyclerView) (view6 == null ? null : view6.findViewById(R$id.rvSearchResult))).setLayoutManager(new LinearLayoutManager(this.f13549b));
        View view7 = getView();
        ((RecyclerView) (view7 == null ? null : view7.findViewById(R$id.rvSearchResult))).setAdapter(this.f24263g);
        View view8 = getView();
        if (view8 != null) {
            view2 = view8.findViewById(R$id.rvSearchResult);
        }
        ((RecyclerView) view2).m23733h(new C5324r(2, 16, true));
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter = this.f24263g;
        if (productMatchKeywordsAdapter != null) {
            productMatchKeywordsAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.search.f
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view9, int i) {
                    SearchProductFragment.m5580P(SearchProductFragment.this, baseQuickAdapter, view9, i);
                }
            });
        }
        ProductMatchKeywordsAdapter productMatchKeywordsAdapter2 = this.f24263g;
        if (productMatchKeywordsAdapter2 == null) {
            return;
        }
        productMatchKeywordsAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.search.e
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view9, int i) {
                SearchProductFragment.m5579Q(SearchProductFragment.this, baseQuickAdapter, view9, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m5581O();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        View view = getView();
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5142I(true);
        this.f24264h = 1;
        m5581O();
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_sub_search, (ViewGroup) null);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f24264h++;
        m5581O();
    }
}
