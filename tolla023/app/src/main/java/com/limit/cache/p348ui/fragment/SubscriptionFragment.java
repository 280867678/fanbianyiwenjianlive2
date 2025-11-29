package com.limit.cache.p348ui.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.HomeMovieAdapter;
import com.limit.cache.adapter.SubscriptionProAdapter;
import com.limit.cache.adapter.SubscriptionStartAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductFollowEvent;
import com.limit.cache.bean.SubscriptionProduct;
import com.limit.cache.bean.SubscriptionStart;
import com.limit.cache.p341d.C5472f0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5478k;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.limit.cache.p348ui.page.main.ProductDetailActivity;
import com.limit.cache.p348ui.page.main.StarDetailActivity;
import com.limit.cache.p348ui.widget.CommonFooterView;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.stx.xhb.xbanner.XBanner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7614v;

/* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment */
/* loaded from: classes.dex */
public final class SubscriptionFragment extends LazyFragment implements AbstractC6545g, AbstractC6543e {

    /* renamed from: f */
    private View f23781f;

    /* renamed from: g */
    private SubscriptionStartAdapter f23782g;

    /* renamed from: i */
    private SubscriptionProAdapter f23784i;

    /* renamed from: k */
    private SmartRefreshLayout f23786k;

    /* renamed from: l */
    private HomeMovieAdapter f23787l;

    /* renamed from: m */
    private RecyclerView f23788m;

    /* renamed from: o */
    private NestedScrollView f23790o;

    /* renamed from: p */
    private View f23791p;

    /* renamed from: h */
    private List<SubscriptionStart> f23783h = new ArrayList();

    /* renamed from: j */
    private List<SubscriptionProduct> f23785j = new ArrayList();

    /* renamed from: n */
    private int f23789n = 1;

    /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$a */
    /* loaded from: classes.dex */
    public static final class C5762a extends AbstractC5583c<ListEntity<Movies>> {

        /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnGlobalLayoutListenerC5763a implements ViewTreeObserver.OnGlobalLayoutListener {

            /* renamed from: a */
            final /* synthetic */ SubscriptionFragment f23793a;

            ViewTreeObserver$OnGlobalLayoutListenerC5763a(SubscriptionFragment subscriptionFragment) {
                this.f23793a = subscriptionFragment;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver;
                RecyclerView recyclerView = this.f23793a.f23788m;
                if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                SubscriptionFragment subscriptionFragment = this.f23793a;
                CommonFooterView commonFooterView = new CommonFooterView(subscriptionFragment.f13691b, subscriptionFragment.f23788m, this.f23793a.f23786k, this.f23793a.f23790o);
                HomeMovieAdapter homeMovieAdapter = this.f23793a.f23787l;
                if (homeMovieAdapter == null) {
                    return;
                }
                homeMovieAdapter.addFooterView(commonFooterView);
            }
        }

        C5762a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23786k;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            SmartRefreshLayout smartRefreshLayout2 = SubscriptionFragment.this.f23786k;
            if (smartRefreshLayout2 == null) {
                return;
            }
            smartRefreshLayout2.m5247r();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            ViewTreeObserver viewTreeObserver;
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23786k;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            if (listEntity == null) {
                listEntity = new ListEntity<>();
            }
            boolean z = true;
            if (SubscriptionFragment.this.f23789n == 1) {
                SmartRefreshLayout smartRefreshLayout2 = SubscriptionFragment.this.f23786k;
                if (smartRefreshLayout2 != null) {
                    smartRefreshLayout2.m5269I(true);
                }
                HomeMovieAdapter homeMovieAdapter = SubscriptionFragment.this.f23787l;
                if (homeMovieAdapter != null) {
                    homeMovieAdapter.setNewData(listEntity.getList());
                }
            } else {
                SmartRefreshLayout smartRefreshLayout3 = SubscriptionFragment.this.f23786k;
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.m5247r();
                }
                if (listEntity.getList().size() > 0) {
                    HomeMovieAdapter homeMovieAdapter2 = SubscriptionFragment.this.f23787l;
                    if (homeMovieAdapter2 != null) {
                        homeMovieAdapter2.addData((Collection) listEntity.getList());
                    }
                    HomeMovieAdapter homeMovieAdapter3 = SubscriptionFragment.this.f23787l;
                    if (homeMovieAdapter3 != null) {
                        homeMovieAdapter3.notifyDataSetChanged();
                    }
                }
            }
            if (listEntity.getList().size() <= 0) {
                z = false;
            }
            View view = SubscriptionFragment.this.f23791p;
            if (view != null) {
                view.setVisibility(z ? 0 : 8);
            }
            if (listEntity.getList().size() < 20) {
                SmartRefreshLayout smartRefreshLayout4 = SubscriptionFragment.this.f23786k;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.m5269I(false);
                }
                HomeMovieAdapter homeMovieAdapter4 = SubscriptionFragment.this.f23787l;
                if (homeMovieAdapter4 != null) {
                    homeMovieAdapter4.removeAllFooterView();
                }
                RecyclerView recyclerView = SubscriptionFragment.this.f23788m;
                if (recyclerView == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null) {
                    return;
                }
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5763a(SubscriptionFragment.this));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$b */
    /* loaded from: classes.dex */
    public static final class C5764b extends AbstractC5583c<ListEntity<SubscriptionProduct>> {
        C5764b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23786k;
            if (smartRefreshLayout == null) {
                return;
            }
            smartRefreshLayout.m5242w();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<SubscriptionProduct> listEntity) {
            SubscriptionFragment.this.f23785j.clear();
            SubscriptionFragment subscriptionFragment = SubscriptionFragment.this;
            List<SubscriptionProduct> list = listEntity == null ? null : listEntity.getList();
            Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.limit.cache.bean.SubscriptionProduct>");
            subscriptionFragment.f23785j = C7614v.m1956b(list);
            SubscriptionFragment.this.f23785j.add(new SubscriptionProduct());
            SubscriptionProAdapter subscriptionProAdapter = SubscriptionFragment.this.f23784i;
            if (subscriptionProAdapter != null) {
                subscriptionProAdapter.setNewData(SubscriptionFragment.this.f23785j);
            }
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23786k;
            if (smartRefreshLayout == null) {
                return;
            }
            smartRefreshLayout.m5242w();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$c */
    /* loaded from: classes.dex */
    public static final class C5765c extends AbstractC5583c<ListEntity<SubscriptionStart>> {
        C5765c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23786k;
            if (smartRefreshLayout == null) {
                return;
            }
            smartRefreshLayout.m5242w();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<SubscriptionStart> listEntity) {
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23786k;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            SubscriptionFragment.this.f23783h.clear();
            if (listEntity != null && listEntity.getList() != null) {
                SubscriptionFragment subscriptionFragment = SubscriptionFragment.this;
                List<SubscriptionStart> list = listEntity.getList();
                Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.limit.cache.bean.SubscriptionStart>");
                subscriptionFragment.f23783h = C7614v.m1956b(list);
            }
            SubscriptionFragment.this.f23783h.add(new SubscriptionStart());
            SubscriptionStartAdapter subscriptionStartAdapter = SubscriptionFragment.this.f23782g;
            if (subscriptionStartAdapter == null) {
                return;
            }
            subscriptionStartAdapter.setNewData(SubscriptionFragment.this.f23783h);
        }
    }

    /* renamed from: d0 */
    private final C7487r m7242d0() {
        C5594i.m7839b().m7855z(this.f23789n, 20).m2583k(C1493w.m21633g(this)).mo2505d(new C5762a(getActivity()));
        return C7487r.f29901a;
    }

    /* renamed from: e0 */
    private final C7487r m7241e0() {
        if (ApplicationC5437b.f23061h.m15534l()) {
            return C7487r.f29901a;
        }
        C5594i.m7839b().m7938S().m2583k(C1493w.m21633g(this)).mo2505d(new C5764b(getActivity()));
        return C7487r.f29901a;
    }

    /* renamed from: f0 */
    private final C7487r m7240f0() {
        if (ApplicationC5437b.f23061h.m15534l()) {
            return C7487r.f29901a;
        }
        C5594i.m7839b().m7866t0().m2583k(C1493w.m21633g(this)).mo2505d(new C5765c(getActivity()));
        return C7487r.f29901a;
    }

    /* renamed from: g0 */
    private final void m7239g0() {
        AdData m8261a = C5479l.m8261a();
        View view = this.f23781f;
        C5478k.m8280g(view == null ? null : (XBanner) view.findViewById(R.id.banner1), m8261a == null ? null : m8261a.getDy_top(), 0, 4, null);
        View view2 = this.f23781f;
        C5478k.m8280g(view2 == null ? null : (XBanner) view2.findViewById(R.id.banner2), m8261a == null ? null : m8261a.getDy_under(), 0, 4, null);
    }

    /* renamed from: h0 */
    private final void m7238h0() {
        m7239g0();
        this.f23789n = 1;
        m7240f0();
        m7241e0();
        m7242d0();
    }

    /* renamed from: i0 */
    private final void m7237i0() {
        View view = this.f23781f;
        this.f23790o = view == null ? null : (NestedScrollView) view.findViewById(R.id.scrollView);
    }

    /* renamed from: j0 */
    private final void m7236j0() {
        View view = this.f23781f;
        RecyclerView recyclerView = null;
        View findViewById = view == null ? null : view.findViewById(R.id.subProLayout);
        TextView textView = findViewById == null ? null : (TextView) findViewById.findViewById(R.id.tv_more);
        TextView textView2 = findViewById == null ? null : (TextView) findViewById.findViewById(R.id.tv_title);
        if (findViewById != null) {
            recyclerView = (RecyclerView) findViewById.findViewById(R.id.recyclerView);
        }
        if (textView2 != null) {
            textView2.setText(R.string.my_subscribe);
        }
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), 0, false);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        this.f23785j.clear();
        this.f23785j.add(new SubscriptionProduct());
        SubscriptionProAdapter subscriptionProAdapter = new SubscriptionProAdapter(R.layout.item_sub_video, this.f23785j);
        this.f23784i = subscriptionProAdapter;
        if (recyclerView != null) {
            recyclerView.setAdapter(subscriptionProAdapter);
        }
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.c1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SubscriptionFragment.m7235k0(SubscriptionFragment.this, view2);
                }
            });
        }
        SubscriptionProAdapter subscriptionProAdapter2 = this.f23784i;
        if (subscriptionProAdapter2 == null) {
            return;
        }
        subscriptionProAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.x0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                SubscriptionFragment.m7234l0(SubscriptionFragment.this, baseQuickAdapter, view2, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k0 */
    public static final void m7235k0(SubscriptionFragment subscriptionFragment, View view) {
        C7603l.m1980e(subscriptionFragment, "this$0");
        C5477j.m8319X(subscriptionFragment, ApplicationC5437b.f23061h.m15534l() ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l0 */
    public static final void m7234l0(SubscriptionFragment subscriptionFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(subscriptionFragment, "this$0");
        SubscriptionProAdapter subscriptionProAdapter = subscriptionFragment.f23784i;
        SubscriptionProduct item = subscriptionProAdapter == null ? null : subscriptionProAdapter.getItem(i);
        if (item == null) {
            return;
        }
        if (item.getProduct_id() == 0 && TextUtils.isEmpty(item.getIcon())) {
            C5477j.m8319X(subscriptionFragment, ApplicationC5437b.f23061h.m15534l() ? 1 : 0);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", item.getProduct_id() + "");
        bundle.putString("title", item.getTitle());
        bundle.putString("icon", item.getIcon());
        bundle.putString("image", item.getImage());
        C5477j.m8321V(subscriptionFragment.f13691b, ProductDetailActivity.class, bundle);
    }

    /* renamed from: m0 */
    private final void m7233m0() {
        View view = this.f23781f;
        RecyclerView recyclerView = null;
        View findViewById = view == null ? null : view.findViewById(R.id.subStartLayout);
        TextView textView = findViewById == null ? null : (TextView) findViewById.findViewById(R.id.tv_more);
        TextView textView2 = findViewById == null ? null : (TextView) findViewById.findViewById(R.id.tv_title);
        if (findViewById != null) {
            recyclerView = (RecyclerView) findViewById.findViewById(R.id.recyclerView);
        }
        if (textView2 != null) {
            textView2.setText(R.string.my_start);
        }
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), 0, false);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        this.f23783h.clear();
        this.f23783h.add(new SubscriptionStart());
        SubscriptionStartAdapter subscriptionStartAdapter = new SubscriptionStartAdapter(R.layout.item_sub_start, this.f23783h);
        this.f23782g = subscriptionStartAdapter;
        if (recyclerView != null) {
            recyclerView.setAdapter(subscriptionStartAdapter);
        }
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.b1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SubscriptionFragment.m7232n0(SubscriptionFragment.this, view2);
                }
            });
        }
        SubscriptionStartAdapter subscriptionStartAdapter2 = this.f23782g;
        if (subscriptionStartAdapter2 == null) {
            return;
        }
        subscriptionStartAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.a1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                SubscriptionFragment.m7231o0(SubscriptionFragment.this, baseQuickAdapter, view2, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n0 */
    public static final void m7232n0(SubscriptionFragment subscriptionFragment, View view) {
        C7603l.m1980e(subscriptionFragment, "this$0");
        C5477j.m8317Z(subscriptionFragment, ApplicationC5437b.f23061h.m15534l() ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o0 */
    public static final void m7231o0(SubscriptionFragment subscriptionFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(subscriptionFragment, "this$0");
        C7603l.m1980e(baseQuickAdapter, "adapter");
        SubscriptionStart subscriptionStart = (SubscriptionStart) baseQuickAdapter.getItem(i);
        if (subscriptionStart == null) {
            return;
        }
        if (TextUtils.isEmpty(subscriptionStart.getStar_id())) {
            C5477j.m8317Z(subscriptionFragment, ApplicationC5437b.f23061h.m15534l() ? 1 : 0);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", subscriptionStart.getStar_id());
        bundle.putString("avatar", subscriptionStart.getAvatar());
        C5477j.m8300m(subscriptionFragment, StarDetailActivity.class, bundle);
    }

    /* renamed from: p0 */
    private final void m7230p0() {
        View view = this.f23781f;
        RecyclerView recyclerView = null;
        View findViewById = view == null ? null : view.findViewById(R.id.subNewLayout);
        this.f23791p = findViewById;
        TextView textView = findViewById == null ? null : (TextView) findViewById.findViewById(R.id.tv_more);
        View view2 = this.f23791p;
        TextView textView2 = view2 == null ? null : (TextView) view2.findViewById(R.id.tv_title);
        View view3 = this.f23791p;
        if (view3 != null) {
            recyclerView = (RecyclerView) view3.findViewById(R.id.recyclerView);
        }
        this.f23788m = recyclerView;
        if (textView != null) {
            textView.setVisibility(4);
        }
        if (textView2 != null) {
            textView2.setText(R.string.new_activity);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 2);
        RecyclerView recyclerView2 = this.f23788m;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(gridLayoutManager);
        }
        this.f23787l = new HomeMovieAdapter();
        RecyclerView recyclerView3 = this.f23788m;
        if (recyclerView3 != null) {
            recyclerView3.setNestedScrollingEnabled(false);
        }
        RecyclerView recyclerView4 = this.f23788m;
        if (recyclerView4 != null) {
            recyclerView4.setHasFixedSize(true);
        }
        RecyclerView recyclerView5 = this.f23788m;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(this.f23787l);
        }
        HomeMovieAdapter homeMovieAdapter = this.f23787l;
        if (homeMovieAdapter != null) {
            homeMovieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.z0
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                    SubscriptionFragment.m7229q0(SubscriptionFragment.this, baseQuickAdapter, view4, i);
                }
            });
        }
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.y0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    SubscriptionFragment.m7228r0(SubscriptionFragment.this, view4);
                }
            });
        }
        m7220z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q0 */
    public static final void m7229q0(SubscriptionFragment subscriptionFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<Movies> data;
        C7603l.m1980e(subscriptionFragment, "this$0");
        HomeMovieAdapter homeMovieAdapter = subscriptionFragment.f23787l;
        String str = null;
        Movies movies = (homeMovieAdapter == null || (data = homeMovieAdapter.getData()) == null) ? null : data.get(i);
        MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
        Activity activity = subscriptionFragment.f13691b;
        if (movies != null) {
            str = movies.getId();
        }
        c6067a.m6491a(activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r0 */
    public static final void m7228r0(SubscriptionFragment subscriptionFragment, View view) {
        C7603l.m1980e(subscriptionFragment, "this$0");
        C5477j.m8292u(subscriptionFragment.f13691b, "", 1);
    }

    /* renamed from: y0 */
    private final void m7221y0() {
        if (ApplicationC5437b.f23061h.m15534l()) {
            this.f23783h.clear();
            this.f23783h.add(new SubscriptionStart());
            SubscriptionStartAdapter subscriptionStartAdapter = this.f23782g;
            if (subscriptionStartAdapter != null) {
                subscriptionStartAdapter.setNewData(this.f23783h);
            }
            this.f23785j.clear();
            this.f23785j.add(new SubscriptionProduct());
            SubscriptionProAdapter subscriptionProAdapter = this.f23784i;
            if (subscriptionProAdapter != null) {
                subscriptionProAdapter.setNewData(this.f23785j);
            }
        } else {
            m7238h0();
        }
        m7220z0();
    }

    /* renamed from: z0 */
    private final void m7220z0() {
        View view = this.f23791p;
        if (view == null) {
            return;
        }
        view.setVisibility(ApplicationC5437b.f23061h.m15534l() ? 8 : 0);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        m7233m0();
        m7236j0();
        m7230p0();
        View view = this.f23781f;
        SmartRefreshLayout smartRefreshLayout = view == null ? null : (SmartRefreshLayout) view.findViewById(R.id.mRefresh);
        this.f23786k = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5269I(true);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23786k;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5264N(this);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f23786k;
        if (smartRefreshLayout3 == null) {
            return;
        }
        smartRefreshLayout3.m5265M(this);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7238h0();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23789n++;
        m7242d0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            m7240f0();
            m7241e0();
            this.f23789n = 1;
            m7242d0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        this.f23781f = layoutInflater.inflate(R.layout.fragment_home_subscription, (ViewGroup) null);
        C8162c.m177c().m164p(this);
        return this.f23781f;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @AbstractC8178m
    public final void onProductFollowEvent(ProductFollowEvent productFollowEvent) {
        m7238h0();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        m7221y0();
    }

    @AbstractC8178m
    public final void onSubscribeChangeEvent(C5472f0 c5472f0) {
        m7238h0();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m7237i0();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23789n = 1;
        HomeMovieAdapter homeMovieAdapter = this.f23787l;
        if (homeMovieAdapter != null) {
            homeMovieAdapter.removeAllFooterView();
        }
        m7238h0();
    }
}
