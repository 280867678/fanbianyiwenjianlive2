package com.limit.cache.p342ui.fragment;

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
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.HomeMovieAdapter;
import com.limit.cache.adapter.SubscriptionProAdapter;
import com.limit.cache.adapter.SubscriptionStartAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductFollowEvent;
import com.limit.cache.bean.SubscriptionProduct;
import com.limit.cache.bean.SubscriptionStart;
import com.limit.cache.p336d.C5369a0;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5378j;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.limit.cache.p342ui.page.main.ProductDetailActivity;
import com.limit.cache.p342ui.page.main.StarDetailActivity;
import com.limit.cache.p342ui.widget.CommonFooterView;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import com.stx.xhb.xbanner.XBanner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.C7145r;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7271u;

/* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment */
/* loaded from: classes.dex */
public final class SubscriptionFragment extends LazyFragment implements AbstractC6203g, AbstractC6201e {

    /* renamed from: f */
    private View f23370f;

    /* renamed from: g */
    private SubscriptionStartAdapter f23371g;

    /* renamed from: i */
    private SubscriptionProAdapter f23373i;

    /* renamed from: k */
    private SmartRefreshLayout f23375k;

    /* renamed from: l */
    private HomeMovieAdapter f23376l;

    /* renamed from: m */
    private RecyclerView f23377m;

    /* renamed from: o */
    private NestedScrollView f23379o;

    /* renamed from: p */
    private View f23380p;

    /* renamed from: h */
    private List<SubscriptionStart> f23372h = new ArrayList();

    /* renamed from: j */
    private List<SubscriptionProduct> f23374j = new ArrayList();

    /* renamed from: n */
    private int f23378n = 1;

    /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$a */
    /* loaded from: classes.dex */
    public static final class C5600a extends AbstractC5471c<ListEntity<Movies>> {

        /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$a$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnGlobalLayoutListenerC5601a implements ViewTreeObserver.OnGlobalLayoutListener {

            /* renamed from: a */
            final /* synthetic */ SubscriptionFragment f23382a;

            ViewTreeObserver$OnGlobalLayoutListenerC5601a(SubscriptionFragment subscriptionFragment) {
                this.f23382a = subscriptionFragment;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver;
                RecyclerView recyclerView = this.f23382a.f23377m;
                if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                SubscriptionFragment subscriptionFragment = this.f23382a;
                CommonFooterView commonFooterView = new CommonFooterView(subscriptionFragment.f13549b, subscriptionFragment.f23377m, this.f23382a.f23375k, this.f23382a.f23379o);
                HomeMovieAdapter homeMovieAdapter = this.f23382a.f23376l;
                if (homeMovieAdapter == null) {
                    return;
                }
                homeMovieAdapter.addFooterView(commonFooterView);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5600a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            SubscriptionFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23375k;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            SmartRefreshLayout smartRefreshLayout2 = SubscriptionFragment.this.f23375k;
            if (smartRefreshLayout2 == null) {
                return;
            }
            smartRefreshLayout2.m5120r();
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            ViewTreeObserver viewTreeObserver;
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23375k;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            if (listEntity == null) {
                listEntity = new ListEntity<>();
            }
            boolean z = true;
            if (SubscriptionFragment.this.f23378n == 1) {
                SmartRefreshLayout smartRefreshLayout2 = SubscriptionFragment.this.f23375k;
                if (smartRefreshLayout2 != null) {
                    smartRefreshLayout2.m5142I(true);
                }
                HomeMovieAdapter homeMovieAdapter = SubscriptionFragment.this.f23376l;
                if (homeMovieAdapter != null) {
                    homeMovieAdapter.setNewData(listEntity.getList());
                }
            } else {
                SmartRefreshLayout smartRefreshLayout3 = SubscriptionFragment.this.f23375k;
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.m5120r();
                }
                if (listEntity.getList().size() > 0) {
                    HomeMovieAdapter homeMovieAdapter2 = SubscriptionFragment.this.f23376l;
                    if (homeMovieAdapter2 != null) {
                        homeMovieAdapter2.addData((Collection) listEntity.getList());
                    }
                    HomeMovieAdapter homeMovieAdapter3 = SubscriptionFragment.this.f23376l;
                    if (homeMovieAdapter3 != null) {
                        homeMovieAdapter3.notifyDataSetChanged();
                    }
                }
            }
            if (listEntity.getList().size() <= 0) {
                z = false;
            }
            View view = SubscriptionFragment.this.f23380p;
            if (view != null) {
                view.setVisibility(z ? 0 : 8);
            }
            if (listEntity.getList().size() < 20) {
                SmartRefreshLayout smartRefreshLayout4 = SubscriptionFragment.this.f23375k;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.m5142I(false);
                }
                HomeMovieAdapter homeMovieAdapter4 = SubscriptionFragment.this.f23376l;
                if (homeMovieAdapter4 != null) {
                    homeMovieAdapter4.removeAllFooterView();
                }
                RecyclerView recyclerView = SubscriptionFragment.this.f23377m;
                if (recyclerView == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null) {
                    return;
                }
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5601a(SubscriptionFragment.this));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$b */
    /* loaded from: classes.dex */
    public static final class C5602b extends AbstractC5471c<ListEntity<SubscriptionProduct>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5602b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            SubscriptionFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23375k;
            if (smartRefreshLayout == null) {
                return;
            }
            smartRefreshLayout.m5115w();
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<SubscriptionProduct> listEntity) {
            SubscriptionFragment.this.f23374j.clear();
            SubscriptionFragment subscriptionFragment = SubscriptionFragment.this;
            List<SubscriptionProduct> list = listEntity == null ? null : listEntity.getList();
            Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.limit.cache.bean.SubscriptionProduct>");
            subscriptionFragment.f23374j = C7271u.m1839b(list);
            SubscriptionFragment.this.f23374j.add(new SubscriptionProduct());
            SubscriptionProAdapter subscriptionProAdapter = SubscriptionFragment.this.f23373i;
            if (subscriptionProAdapter != null) {
                subscriptionProAdapter.setNewData(SubscriptionFragment.this.f23374j);
            }
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23375k;
            if (smartRefreshLayout == null) {
                return;
            }
            smartRefreshLayout.m5115w();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.SubscriptionFragment$c */
    /* loaded from: classes.dex */
    public static final class C5603c extends AbstractC5471c<ListEntity<SubscriptionStart>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5603c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            SubscriptionFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23375k;
            if (smartRefreshLayout == null) {
                return;
            }
            smartRefreshLayout.m5115w();
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<SubscriptionStart> listEntity) {
            SmartRefreshLayout smartRefreshLayout = SubscriptionFragment.this.f23375k;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            SubscriptionFragment.this.f23372h.clear();
            if (listEntity != null && listEntity.getList() != null) {
                SubscriptionFragment subscriptionFragment = SubscriptionFragment.this;
                List<SubscriptionStart> list = listEntity.getList();
                Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.limit.cache.bean.SubscriptionStart>");
                subscriptionFragment.f23372h = C7271u.m1839b(list);
            }
            SubscriptionFragment.this.f23372h.add(new SubscriptionStart());
            SubscriptionStartAdapter subscriptionStartAdapter = SubscriptionFragment.this.f23371g;
            if (subscriptionStartAdapter == null) {
                return;
            }
            subscriptionStartAdapter.setNewData(SubscriptionFragment.this.f23372h);
        }
    }

    /* renamed from: Y */
    private final C7145r m6688Y() {
        C5482i.m7101b().m7123w(this.f23378n, 20).m2454k(C1477v.m20620g(this)).mo2376d(new C5600a(getActivity()));
        return C7145r.f29143a;
    }

    /* renamed from: Z */
    private final C7145r m6687Z() {
        if (ApplicationC5344b.f22811h.m14597l()) {
            return C7145r.f29143a;
        }
        C5482i.m7101b().m7195J().m2454k(C1477v.m20620g(this)).mo2376d(new C5602b(getActivity()));
        return C7145r.f29143a;
    }

    /* renamed from: a0 */
    private final C7145r m6686a0() {
        if (ApplicationC5344b.f22811h.m14597l()) {
            return C7145r.f29143a;
        }
        C5482i.m7101b().m7158e0().m2454k(C1477v.m20620g(this)).mo2376d(new C5603c(getActivity()));
        return C7145r.f29143a;
    }

    /* renamed from: b0 */
    private final void m6685b0() {
        AdData m7469a = C5379k.m7469a();
        View view = this.f23370f;
        C5378j.m7481g(view == null ? null : (XBanner) view.findViewById(R.id.banner1), m7469a == null ? null : m7469a.getDy_top(), 0, 4, null);
        View view2 = this.f23370f;
        C5378j.m7481g(view2 == null ? null : (XBanner) view2.findViewById(R.id.banner2), m7469a == null ? null : m7469a.getDy_under(), 0, 4, null);
    }

    /* renamed from: c0 */
    private final void m6684c0() {
        m6685b0();
        this.f23378n = 1;
        m6686a0();
        m6687Z();
        m6688Y();
    }

    /* renamed from: d0 */
    private final void m6683d0() {
        View view = this.f23370f;
        this.f23379o = view == null ? null : (NestedScrollView) view.findViewById(R.id.scrollView);
    }

    /* renamed from: e0 */
    private final void m6682e0() {
        View view = this.f23370f;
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
        this.f23374j.clear();
        this.f23374j.add(new SubscriptionProduct());
        SubscriptionProAdapter subscriptionProAdapter = new SubscriptionProAdapter(R.layout.item_sub_video, this.f23374j);
        this.f23373i = subscriptionProAdapter;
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
                    SubscriptionFragment.m6681f0(SubscriptionFragment.this, view2);
                }
            });
        }
        SubscriptionProAdapter subscriptionProAdapter2 = this.f23373i;
        if (subscriptionProAdapter2 == null) {
            return;
        }
        subscriptionProAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.d0
            {
                SubscriptionFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                SubscriptionFragment.m6680g0(SubscriptionFragment.this, baseQuickAdapter, view2, i);
            }
        });
    }

    /* renamed from: f0 */
    public static final void m6681f0(SubscriptionFragment subscriptionFragment, View view) {
        C7261l.m1863e(subscriptionFragment, "this$0");
        C5377i.m7521Q(subscriptionFragment, ApplicationC5344b.f22811h.m14597l() ? 1 : 0);
    }

    /* renamed from: g0 */
    public static final void m6680g0(SubscriptionFragment subscriptionFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(subscriptionFragment, "this$0");
        SubscriptionProAdapter subscriptionProAdapter = subscriptionFragment.f23373i;
        SubscriptionProduct item = subscriptionProAdapter == null ? null : subscriptionProAdapter.getItem(i);
        if (item == null) {
            return;
        }
        if (item.getProduct_id() == 0 && TextUtils.isEmpty(item.getIcon())) {
            C5377i.m7521Q(subscriptionFragment, ApplicationC5344b.f22811h.m14597l() ? 1 : 0);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", item.getProduct_id() + "");
        bundle.putString("title", item.getTitle());
        bundle.putString("icon", item.getIcon());
        bundle.putString("image", item.getImage());
        C5377i.m7523O(subscriptionFragment.f13549b, ProductDetailActivity.class, bundle);
    }

    /* renamed from: h0 */
    private final void m6679h0() {
        View view = this.f23370f;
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
        this.f23372h.clear();
        this.f23372h.add(new SubscriptionStart());
        SubscriptionStartAdapter subscriptionStartAdapter = new SubscriptionStartAdapter(R.layout.item_sub_start, this.f23372h);
        this.f23371g = subscriptionStartAdapter;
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
                    SubscriptionFragment.m6678i0(SubscriptionFragment.this, view2);
                }
            });
        }
        SubscriptionStartAdapter subscriptionStartAdapter2 = this.f23371g;
        if (subscriptionStartAdapter2 == null) {
            return;
        }
        subscriptionStartAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.g0
            {
                SubscriptionFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                SubscriptionFragment.m6677j0(SubscriptionFragment.this, baseQuickAdapter, view2, i);
            }
        });
    }

    /* renamed from: i0 */
    public static final void m6678i0(SubscriptionFragment subscriptionFragment, View view) {
        C7261l.m1863e(subscriptionFragment, "this$0");
        C5377i.m7519S(subscriptionFragment, ApplicationC5344b.f22811h.m14597l() ? 1 : 0);
    }

    /* renamed from: j0 */
    public static final void m6677j0(SubscriptionFragment subscriptionFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(subscriptionFragment, "this$0");
        C7261l.m1863e(baseQuickAdapter, "adapter");
        SubscriptionStart subscriptionStart = (SubscriptionStart) baseQuickAdapter.getItem(i);
        if (subscriptionStart == null) {
            return;
        }
        if (TextUtils.isEmpty(subscriptionStart.getStar_id())) {
            C5377i.m7519S(subscriptionFragment, ApplicationC5344b.f22811h.m14597l() ? 1 : 0);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", subscriptionStart.getStar_id());
        bundle.putString("avatar", subscriptionStart.getAvatar());
        C5377i.m7505i(subscriptionFragment, StarDetailActivity.class, bundle);
    }

    /* renamed from: k0 */
    private final void m6676k0() {
        View view = this.f23370f;
        RecyclerView recyclerView = null;
        View findViewById = view == null ? null : view.findViewById(R.id.subNewLayout);
        this.f23380p = findViewById;
        TextView textView = findViewById == null ? null : (TextView) findViewById.findViewById(R.id.tv_more);
        View view2 = this.f23380p;
        TextView textView2 = view2 == null ? null : (TextView) view2.findViewById(R.id.tv_title);
        View view3 = this.f23380p;
        if (view3 != null) {
            recyclerView = (RecyclerView) view3.findViewById(R.id.recyclerView);
        }
        this.f23377m = recyclerView;
        if (textView != null) {
            textView.setVisibility(4);
        }
        if (textView2 != null) {
            textView2.setText(R.string.new_activity);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 2);
        RecyclerView recyclerView2 = this.f23377m;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(gridLayoutManager);
        }
        this.f23376l = new HomeMovieAdapter();
        RecyclerView recyclerView3 = this.f23377m;
        if (recyclerView3 != null) {
            recyclerView3.setNestedScrollingEnabled(false);
        }
        RecyclerView recyclerView4 = this.f23377m;
        if (recyclerView4 != null) {
            recyclerView4.setHasFixedSize(true);
        }
        RecyclerView recyclerView5 = this.f23377m;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(this.f23376l);
        }
        HomeMovieAdapter homeMovieAdapter = this.f23376l;
        if (homeMovieAdapter != null) {
            homeMovieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.f0
                {
                    SubscriptionFragment.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                    SubscriptionFragment.m6675l0(SubscriptionFragment.this, baseQuickAdapter, view4, i);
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
                    SubscriptionFragment.m6674m0(SubscriptionFragment.this, view4);
                }
            });
        }
        m6666u0();
    }

    /* renamed from: l0 */
    public static final void m6675l0(SubscriptionFragment subscriptionFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<Movies> data;
        C7261l.m1863e(subscriptionFragment, "this$0");
        HomeMovieAdapter homeMovieAdapter = subscriptionFragment.f23376l;
        String str = null;
        Movies movies = (homeMovieAdapter == null || (data = homeMovieAdapter.getData()) == null) ? null : data.get(i);
        MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
        Activity activity = subscriptionFragment.f13549b;
        if (movies != null) {
            str = movies.getId();
        }
        c5789a.m6184a(activity, str);
    }

    /* renamed from: m0 */
    public static final void m6674m0(SubscriptionFragment subscriptionFragment, View view) {
        C7261l.m1863e(subscriptionFragment, "this$0");
        C5377i.m7497q(subscriptionFragment.f13549b, "", 1);
    }

    /* renamed from: t0 */
    private final void m6667t0() {
        if (ApplicationC5344b.f22811h.m14597l()) {
            this.f23372h.clear();
            this.f23372h.add(new SubscriptionStart());
            SubscriptionStartAdapter subscriptionStartAdapter = this.f23371g;
            if (subscriptionStartAdapter != null) {
                subscriptionStartAdapter.setNewData(this.f23372h);
            }
            this.f23374j.clear();
            this.f23374j.add(new SubscriptionProduct());
            SubscriptionProAdapter subscriptionProAdapter = this.f23373i;
            if (subscriptionProAdapter != null) {
                subscriptionProAdapter.setNewData(this.f23374j);
            }
        } else {
            m6684c0();
        }
        m6666u0();
    }

    /* renamed from: u0 */
    private final void m6666u0() {
        View view = this.f23380p;
        if (view == null) {
            return;
        }
        view.setVisibility(ApplicationC5344b.f22811h.m14597l() ? 8 : 0);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        m6679h0();
        m6682e0();
        m6676k0();
        View view = this.f23370f;
        SmartRefreshLayout smartRefreshLayout = view == null ? null : (SmartRefreshLayout) view.findViewById(R.id.mRefresh);
        this.f23375k = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5142I(true);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23375k;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5137N(this);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f23375k;
        if (smartRefreshLayout3 == null) {
            return;
        }
        smartRefreshLayout3.m5138M(this);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6684c0();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23378n = 1;
        HomeMovieAdapter homeMovieAdapter = this.f23376l;
        if (homeMovieAdapter != null) {
            homeMovieAdapter.removeAllFooterView();
        }
        m6684c0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            m6686a0();
            m6687Z();
            this.f23378n = 1;
            m6688Y();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        this.f23370f = layoutInflater.inflate(R.layout.fragment_home_subscription, (ViewGroup) null);
        C7786c.m177c().m164p(this);
        return this.f23370f;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @AbstractC7802m
    public final void onProductFollowEvent(ProductFollowEvent productFollowEvent) {
        m6684c0();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        m6667t0();
    }

    @AbstractC7802m
    public final void onSubscribeChangeEvent(C5369a0 c5369a0) {
        m6684c0();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        m6683d0();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23378n++;
        m6688Y();
    }
}
