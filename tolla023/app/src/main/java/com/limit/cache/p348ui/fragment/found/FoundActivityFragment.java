package com.limit.cache.p348ui.fragment.found;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.widget.MyAdMarqueeView;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ActivityAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.AdDataItem;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p341d.C5478k;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.shortvideo.p352dc.MarqueeData;
import com.limit.shortvideo.p352dc.MarqueeDataItem;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.stx.xhb.xbanner.XBanner;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment */
/* loaded from: classes.dex */
public final class FoundActivityFragment extends LazyFragment {

    /* renamed from: f */
    private LoadService<?> f23933f;

    /* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment$a */
    /* loaded from: classes.dex */
    public static final class C5824a extends AbstractC5583c<AdData> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5824a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            FoundActivityFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            View view = FoundActivityFragment.this.getView();
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).m5242w();
            FoundActivityFragment.this.m7077V();
            FoundActivityFragment.this.m7076W();
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(AdData adData) {
            View view = FoundActivityFragment.this.getView();
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).m5242w();
            if (adData != null) {
                C5479l.m8242t(adData);
                FoundActivityFragment.this.m7077V();
                FoundActivityFragment.this.m7076W();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment$b */
    /* loaded from: classes.dex */
    public static final class C5825b implements AbstractC6546h {
        C5825b() {
            FoundActivityFragment.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            C7603l.m1980e(abstractC6532f, "refreshLayout");
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            C7603l.m1980e(abstractC6532f, "refreshLayout");
            FoundActivityFragment.this.m7078U();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment$c */
    /* loaded from: classes.dex */
    static final class C5826c implements Callback.OnReloadListener {
        C5826c() {
            FoundActivityFragment.this = r1;
        }

        @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
        public final void onReload(View view) {
            FoundActivityFragment.this.m7078U();
        }
    }

    /* renamed from: U */
    public final void m7078U() {
        C5594i.m7839b().m7932V().m2583k(C1493w.m21633g(this)).mo2505d(new C5824a(getActivity()));
    }

    /* renamed from: V */
    public final void m7077V() {
        List<AdDataItem> activity_banner;
        AdData m8261a = C5479l.m8261a();
        if (((m8261a == null || (activity_banner = m8261a.getActivity_banner()) == null) ? 0 : activity_banner.size()) > 0) {
            LoadService<?> loadService = this.f23933f;
            if (loadService != null) {
                loadService.showSuccess();
            }
            C5478k.m8280g((XBanner) requireView().findViewById(R.id.banner), m8261a == null ? null : m8261a.getActivity_banner(), 0, 4, null);
            return;
        }
        LoadService<?> loadService2 = this.f23933f;
        if (loadService2 == null) {
            return;
        }
        loadService2.showCallback(C5446a.class);
    }

    /* renamed from: W */
    public final void m7076W() {
        List<AdDataItem> activity_list;
        RecyclerView recyclerView = (RecyclerView) requireView().findViewById(R$id.rly_ad);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        ActivityAdapter activityAdapter = new ActivityAdapter(R.layout.item_activity, new ArrayList());
        int i = 0;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setNestedScrollingEnabled(false);
        }
        activityAdapter.bindToRecyclerView(recyclerView);
        AdData m8261a = C5479l.m8261a();
        if (m8261a != null && (activity_list = m8261a.getActivity_list()) != null) {
            i = activity_list.size();
        }
        if (i > 0) {
            activityAdapter.setNewData(m8261a == null ? null : m8261a.getActivity_list());
        }
    }

    /* renamed from: X */
    private final void m7075X() {
        MarqueeData m8248n = C5479l.m8248n();
        View view = null;
        List<MarqueeDataItem> activity = m8248n == null ? null : m8248n.getActivity();
        View view2 = getView();
        if (view2 != null) {
            view = view2.findViewById(R$id.marqueeView);
        }
        C5478k.m8283d((MyAdMarqueeView) view, activity);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).m5269I(false);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.refreshLayout);
        }
        ((SmartRefreshLayout) view2).m5263O(new C5825b());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7078U();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_found_activity, viewGroup, false), new C5826c());
        this.f23933f = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m7075X();
        mo5822O();
        m7077V();
        m7076W();
    }
}
