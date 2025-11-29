package com.limit.cache.p343ui.fragment;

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
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.HomeMovieAdapter;
import com.limit.cache.adapter.SubscriptionProAdapter;
import com.limit.cache.adapter.SubscriptionStartAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductFollowEvent;
import com.limit.cache.bean.SubscriptionProduct;
import com.limit.cache.bean.SubscriptionStart;
import com.limit.cache.p337d.C5344a0;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5353j;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.limit.cache.p343ui.page.main.ProductDetailActivity;
import com.limit.cache.p343ui.page.main.StarDetailActivity;
import com.limit.cache.p343ui.widget.CommonFooterView;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import com.stx.xhb.xbanner.XBanner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.C7118r;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7244u;

/* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment */
/* loaded from: classes.dex */
public final class SubscriptionFragment extends LazyFragment implements AbstractC6176g, AbstractC6174e {

    /* renamed from: f */
    private View f21218f;

    /* renamed from: g */
    private SubscriptionStartAdapter f21219g;

    /* renamed from: i */
    private SubscriptionProAdapter f21221i;

    /* renamed from: k */
    private SmartRefreshLayout f21223k;

    /* renamed from: l */
    private HomeMovieAdapter f21224l;

    /* renamed from: m */
    private RecyclerView f21225m;

    /* renamed from: o */
    private NestedScrollView f21227o;

    /* renamed from: p */
    private View f21228p;

    /* renamed from: h */
    private List<SubscriptionStart> f21220h = new ArrayList();

    /* renamed from: j */
    private List<SubscriptionProduct> f21222j = new ArrayList();

    /* renamed from: n */
    private int f21226n = 1;

    /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$a */
    /* loaded from: classes.dex */
    public static final class C5574a extends AbstractC5445c<ListEntity<Movies>> {

        /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnGlobalLayoutListenerC5575a implements ViewTreeObserver.OnGlobalLayoutListener {

            /* renamed from: a */
            final /* synthetic */ SubscriptionFragment f21230a;

            ViewTreeObserver$OnGlobalLayoutListenerC5575a(SubscriptionFragment subscriptionFragment) {
                this.f21230a = subscriptionFragment;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver;
                RecyclerView recyclerView = this.f21230a.f21225m;
                if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                SubscriptionFragment subscriptionFragment = this.f21230a;
                CommonFooterView commonFooterView = new CommonFooterView(subscriptionFragment.f13543b, subscriptionFragment.f21225m, this.f21230a.f21223k, this.f21230a.f21227o);
                HomeMovieAdapter homeMovieAdapter = this.f21230a.f21224l;
                if (homeMovieAdapter == null) {
                    return;
                }
                homeMovieAdapter.addFooterView(commonFooterView);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5574a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            SubscriptionFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f21223k;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            SmartRefreshLayout smartRefreshLayout2 = SubscriptionFragment.this.f21223k;
            if (smartRefreshLayout2 == null) {
                return;
            }
            smartRefreshLayout2.mo22382r();
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            ViewTreeObserver viewTreeObserver;
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f21223k;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            if (listEntity == null) {
                listEntity = new ListEntity<>();
            }
            boolean z = true;
            if (SubscriptionFragment.this.f21226n == 1) {
                SmartRefreshLayout smartRefreshLayout2 = SubscriptionFragment.this.f21223k;
                if (smartRefreshLayout2 != null) {
                    smartRefreshLayout2.mo22350I(true);
                }
                HomeMovieAdapter homeMovieAdapter = SubscriptionFragment.this.f21224l;
                if (homeMovieAdapter != null) {
                    homeMovieAdapter.setNewData(listEntity.getList());
                }
            } else {
                SmartRefreshLayout smartRefreshLayout3 = SubscriptionFragment.this.f21223k;
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.mo22382r();
                }
                if (listEntity.getList().size() > 0) {
                    HomeMovieAdapter homeMovieAdapter2 = SubscriptionFragment.this.f21224l;
                    if (homeMovieAdapter2 != null) {
                        homeMovieAdapter2.addData((Collection) listEntity.getList());
                    }
                    HomeMovieAdapter homeMovieAdapter3 = SubscriptionFragment.this.f21224l;
                    if (homeMovieAdapter3 != null) {
                        homeMovieAdapter3.notifyDataSetChanged();
                    }
                }
            }
            if (listEntity.getList().size() <= 0) {
                z = false;
            }
            View view = SubscriptionFragment.this.f21228p;
            if (view != null) {
                view.setVisibility(z ? 0 : 8);
            }
            if (listEntity.getList().size() < 20) {
                SmartRefreshLayout smartRefreshLayout4 = SubscriptionFragment.this.f21223k;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.mo22350I(false);
                }
                HomeMovieAdapter homeMovieAdapter4 = SubscriptionFragment.this.f21224l;
                if (homeMovieAdapter4 != null) {
                    homeMovieAdapter4.removeAllFooterView();
                }
                RecyclerView recyclerView = SubscriptionFragment.this.f21225m;
                if (recyclerView == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null) {
                    return;
                }
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5575a(SubscriptionFragment.this));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$b */
    /* loaded from: classes.dex */
    public static final class C5576b extends AbstractC5445c<ListEntity<SubscriptionProduct>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5576b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            SubscriptionFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f21223k;
            if (smartRefreshLayout == null) {
                return;
            }
            smartRefreshLayout.mo22393w();
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<SubscriptionProduct> listEntity) {
            SubscriptionFragment.this.f21222j.clear();
            SubscriptionFragment subscriptionFragment = SubscriptionFragment.this;
            List<SubscriptionProduct> list = listEntity == null ? null : listEntity.getList();
            Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.limit.cache.bean.SubscriptionProduct>");
            subscriptionFragment.f21222j = C7244u.m30641b(list);
            SubscriptionFragment.this.f21222j.add(new SubscriptionProduct());
            SubscriptionProAdapter subscriptionProAdapter = SubscriptionFragment.this.f21221i;
            if (subscriptionProAdapter != null) {
                subscriptionProAdapter.setNewData(SubscriptionFragment.this.f21222j);
            }
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f21223k;
            if (smartRefreshLayout == null) {
                return;
            }
            smartRefreshLayout.mo22393w();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$c */
    /* loaded from: classes.dex */
    public static final class C5577c extends AbstractC5445c<ListEntity<SubscriptionStart>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5577c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            SubscriptionFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f21223k;
            if (smartRefreshLayout == null) {
                return;
            }
            smartRefreshLayout.mo22393w();
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<SubscriptionStart> listEntity) {
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f21223k;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            SubscriptionFragment.this.f21220h.clear();
            if (listEntity != null && listEntity.getList() != null) {
                SubscriptionFragment subscriptionFragment = SubscriptionFragment.this;
                List<SubscriptionStart> list = listEntity.getList();
                Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.limit.cache.bean.SubscriptionStart>");
                subscriptionFragment.f21220h = C7244u.m30641b(list);
            }
            SubscriptionFragment.this.f21220h.add(new SubscriptionStart());
            SubscriptionStartAdapter subscriptionStartAdapter = SubscriptionFragment.this.f21219g;
            if (subscriptionStartAdapter == null) {
                return;
            }
            subscriptionStartAdapter.setNewData(SubscriptionFragment.this.f21220h);
        }
    }

    /* renamed from: Y */
    private final C7118r m24857Y() {
        C5456i.m24297b().mo21068w(this.f21226n, 20).mo24599k(C1459v.m7425g(this)).mo24598d(new C5574a(getActivity()));
        return C7118r.f26294a;
    }

    /* renamed from: Z */
    private final C7118r m24858Z() {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            return C7118r.f26294a;
        }
        C5456i.m24297b().mo20996J().mo24599k(C1459v.m7425g(this)).mo24598d(new C5576b(getActivity()));
        return C7118r.f26294a;
    }

    /* renamed from: a0 */
    private final C7118r m24859a0() {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            return C7118r.f26294a;
        }
        C5456i.m24297b().mo21033e0().mo24599k(C1459v.m7425g(this)).mo24598d(new C5577c(getActivity()));
        return C7118r.f26294a;
    }

    /* renamed from: b0 */
    private final void m24860b0() {
        AdData m23863a = C5354k.m23863a();
        View view = this.f21218f;
        C5353j.m23855g(view == null ? null : (XBanner) view.findViewById(R.id.banner1), m23863a == null ? null : m23863a.getDy_top(), 0, 4, null);
        View view2 = this.f21218f;
        C5353j.m23855g(view2 == null ? null : (XBanner) view2.findViewById(R.id.banner2), m23863a == null ? null : m23863a.getDy_under(), 0, 4, null);
    }

    /* renamed from: c0 */
    private final void m24861c0() {
        m24860b0();
        this.f21226n = 1;
        m24859a0();
        m24858Z();
        m24857Y();
    }

    /* renamed from: d0 */
    private final void m24862d0() {
        View view = this.f21218f;
        this.f21227o = view == null ? null : (NestedScrollView) view.findViewById(R.id.scrollView);
    }

    /* renamed from: e0 */
    private final void m24863e0() {
        View view = this.f21218f;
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
        this.f21222j.clear();
        this.f21222j.add(new SubscriptionProduct());
        SubscriptionProAdapter subscriptionProAdapter = new SubscriptionProAdapter(R.layout.item_sub_video, this.f21222j);
        this.f21221i = subscriptionProAdapter;
        if (recyclerView != null) {
            recyclerView.setAdapter(subscriptionProAdapter);
        }
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.i0
                {
                    SubscriptionFragment.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SubscriptionFragment.m24864f0(SubscriptionFragment.this, view2);
                }
            });
        }
        SubscriptionProAdapter subscriptionProAdapter2 = this.f21221i;
        if (subscriptionProAdapter2 == null) {
            return;
        }
        subscriptionProAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.d0
            {
                SubscriptionFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                SubscriptionFragment.m24865g0(SubscriptionFragment.this, baseQuickAdapter, view2, i);
            }
        });
    }

    /* renamed from: f0 */
    public static final void m24864f0(SubscriptionFragment subscriptionFragment, View view) {
        C7234l.m30617e(subscriptionFragment, "this$0");
        C5352i.m23815Q(subscriptionFragment, ApplicationC5319b.f20658h.mo12209l() ? 1 : 0);
    }

    /* renamed from: g0 */
    public static final void m24865g0(SubscriptionFragment subscriptionFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(subscriptionFragment, "this$0");
        SubscriptionProAdapter subscriptionProAdapter = subscriptionFragment.f21221i;
        SubscriptionProduct item = subscriptionProAdapter == null ? null : subscriptionProAdapter.getItem(i);
        if (item == null) {
            return;
        }
        if (item.getProduct_id() == 0 && TextUtils.isEmpty(item.getIcon())) {
            C5352i.m23815Q(subscriptionFragment, ApplicationC5319b.f20658h.mo12209l() ? 1 : 0);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", item.getProduct_id() + "");
        bundle.putString("title", item.getTitle());
        bundle.putString("icon", item.getIcon());
        bundle.putString("image", item.getImage());
        C5352i.m23813O(subscriptionFragment.f13543b, ProductDetailActivity.class, bundle);
    }

    /* renamed from: h0 */
    private final void m24866h0() {
        View view = this.f21218f;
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
        this.f21220h.clear();
        this.f21220h.add(new SubscriptionStart());
        SubscriptionStartAdapter subscriptionStartAdapter = new SubscriptionStartAdapter(R.layout.item_sub_start, this.f21220h);
        this.f21219g = subscriptionStartAdapter;
        if (recyclerView != null) {
            recyclerView.setAdapter(subscriptionStartAdapter);
        }
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.h0
                {
                    SubscriptionFragment.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SubscriptionFragment.m24867i0(SubscriptionFragment.this, view2);
                }
            });
        }
        SubscriptionStartAdapter subscriptionStartAdapter2 = this.f21219g;
        if (subscriptionStartAdapter2 == null) {
            return;
        }
        subscriptionStartAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.g0
            {
                SubscriptionFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                SubscriptionFragment.m24868j0(SubscriptionFragment.this, baseQuickAdapter, view2, i);
            }
        });
    }

    /* renamed from: i0 */
    public static final void m24867i0(SubscriptionFragment subscriptionFragment, View view) {
        C7234l.m30617e(subscriptionFragment, "this$0");
        C5352i.m23817S(subscriptionFragment, ApplicationC5319b.f20658h.mo12209l() ? 1 : 0);
    }

    /* renamed from: j0 */
    public static final void m24868j0(SubscriptionFragment subscriptionFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(subscriptionFragment, "this$0");
        C7234l.m30617e(baseQuickAdapter, "adapter");
        SubscriptionStart subscriptionStart = (SubscriptionStart) baseQuickAdapter.getItem(i);
        if (subscriptionStart == null) {
            return;
        }
        if (TextUtils.isEmpty(subscriptionStart.getStar_id())) {
            C5352i.m23817S(subscriptionFragment, ApplicationC5319b.f20658h.mo12209l() ? 1 : 0);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", subscriptionStart.getStar_id());
        bundle.putString("avatar", subscriptionStart.getAvatar());
        C5352i.m23831i(subscriptionFragment, StarDetailActivity.class, bundle);
    }

    /* renamed from: k0 */
    private final void m24869k0() {
        View view = this.f21218f;
        RecyclerView recyclerView = null;
        View findViewById = view == null ? null : view.findViewById(R.id.subNewLayout);
        this.f21228p = findViewById;
        TextView textView = findViewById == null ? null : (TextView) findViewById.findViewById(R.id.tv_more);
        View view2 = this.f21228p;
        TextView textView2 = view2 == null ? null : (TextView) view2.findViewById(R.id.tv_title);
        View view3 = this.f21228p;
        if (view3 != null) {
            recyclerView = (RecyclerView) view3.findViewById(R.id.recyclerView);
        }
        this.f21225m = recyclerView;
        if (textView != null) {
            textView.setVisibility(4);
        }
        if (textView2 != null) {
            textView2.setText(R.string.new_activity);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 2);
        RecyclerView recyclerView2 = this.f21225m;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(gridLayoutManager);
        }
        this.f21224l = new HomeMovieAdapter();
        RecyclerView recyclerView3 = this.f21225m;
        if (recyclerView3 != null) {
            recyclerView3.setNestedScrollingEnabled(false);
        }
        RecyclerView recyclerView4 = this.f21225m;
        if (recyclerView4 != null) {
            recyclerView4.setHasFixedSize(true);
        }
        RecyclerView recyclerView5 = this.f21225m;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(this.f21224l);
        }
        HomeMovieAdapter homeMovieAdapter = this.f21224l;
        if (homeMovieAdapter != null) {
            homeMovieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.f0
                {
                    SubscriptionFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                    SubscriptionFragment.m24870l0(SubscriptionFragment.this, baseQuickAdapter, view4, i);
                }
            });
        }
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.e0
                {
                    SubscriptionFragment.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    SubscriptionFragment.m24871m0(SubscriptionFragment.this, view4);
                }
            });
        }
        m24879u0();
    }

    /* renamed from: l0 */
    public static final void m24870l0(SubscriptionFragment subscriptionFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<Movies> data;
        C7234l.m30617e(subscriptionFragment, "this$0");
        HomeMovieAdapter homeMovieAdapter = subscriptionFragment.f21224l;
        String str = null;
        Movies movies = (homeMovieAdapter == null || (data = homeMovieAdapter.getData()) == null) ? null : data.get(i);
        MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
        Activity activity = subscriptionFragment.f13543b;
        if (movies != null) {
            str = movies.getId();
        }
        c5763a.mo21475a(activity, str);
    }

    /* renamed from: m0 */
    public static final void m24871m0(SubscriptionFragment subscriptionFragment, View view) {
        C7234l.m30617e(subscriptionFragment, "this$0");
        C5352i.m23839q(subscriptionFragment.f13543b, "", 1);
    }

    /* renamed from: t0 */
    private final void m24878t0() {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            this.f21220h.clear();
            this.f21220h.add(new SubscriptionStart());
            SubscriptionStartAdapter subscriptionStartAdapter = this.f21219g;
            if (subscriptionStartAdapter != null) {
                subscriptionStartAdapter.setNewData(this.f21220h);
            }
            this.f21222j.clear();
            this.f21222j.add(new SubscriptionProduct());
            SubscriptionProAdapter subscriptionProAdapter = this.f21221i;
            if (subscriptionProAdapter != null) {
                subscriptionProAdapter.setNewData(this.f21222j);
            }
        } else {
            m24861c0();
        }
        m24879u0();
    }

    /* renamed from: u0 */
    private final void m24879u0() {
        View view = this.f21228p;
        if (view == null) {
            return;
        }
        view.setVisibility(ApplicationC5319b.f20658h.mo12209l() ? 8 : 0);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        m24866h0();
        m24863e0();
        m24869k0();
        View view = this.f21218f;
        SmartRefreshLayout smartRefreshLayout = view == null ? null : (SmartRefreshLayout) view.findViewById(R.id.mRefresh);
        this.f21223k = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo22350I(true);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f21223k;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.mo22355N(this);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f21223k;
        if (smartRefreshLayout3 == null) {
            return;
        }
        smartRefreshLayout3.mo22354M(this);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m24861c0();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21226n = 1;
        HomeMovieAdapter homeMovieAdapter = this.f21224l;
        if (homeMovieAdapter != null) {
            homeMovieAdapter.removeAllFooterView();
        }
        m24861c0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            m24859a0();
            m24858Z();
            this.f21226n = 1;
            m24857Y();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        this.f21218f = layoutInflater.inflate(R.layout.fragment_home_subscription, (ViewGroup) null);
        C7759c.m32683c().mo26426p(this);
        return this.f21218f;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @AbstractC7775m
    public final void onProductFollowEvent(ProductFollowEvent productFollowEvent) {
        m24861c0();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        m24878t0();
    }

    @AbstractC7775m
    public final void onSubscribeChangeEvent(C5344a0 c5344a0) {
        m24861c0();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        m24862d0();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21226n++;
        m24857Y();
    }
}
