package com.limit.cache.p342ui.fragment.found;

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
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p336d.C5378j;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.shortvideo.p347dc.MarqueeData;
import com.limit.shortvideo.p347dc.MarqueeDataItem;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.stx.xhb.xbanner.XBanner;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment */
/* loaded from: classes.dex */
public final class FoundActivityFragment extends LazyFragment {

    /* renamed from: f */
    private LoadService<?> f23485f;

    /* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment$a */
    /* loaded from: classes.dex */
    public static final class C5638a extends AbstractC5471c<AdData> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5638a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            FoundActivityFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            View view = FoundActivityFragment.this.getView();
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).m5115w();
            FoundActivityFragment.this.m6558Q();
            FoundActivityFragment.this.m6557R();
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(AdData adData) {
            View view = FoundActivityFragment.this.getView();
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).m5115w();
            if (adData != null) {
                C5379k.m7454p(adData);
                FoundActivityFragment.this.m6558Q();
                FoundActivityFragment.this.m6557R();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment$b */
    /* loaded from: classes.dex */
    public static final class C5639b implements AbstractC6204h {
        C5639b() {
            FoundActivityFragment.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
        /* renamed from: g */
        public void mo5089g(AbstractC6190f abstractC6190f) {
            C7261l.m1863e(abstractC6190f, "refreshLayout");
            FoundActivityFragment.this.m6559P();
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
        /* renamed from: p */
        public void mo5098p(AbstractC6190f abstractC6190f) {
            C7261l.m1863e(abstractC6190f, "refreshLayout");
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment$c */
    /* loaded from: classes.dex */
    static final class C5640c implements Callback.OnReloadListener {
        C5640c() {
            FoundActivityFragment.this = r1;
        }

        @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
        public final void onReload(View view) {
            FoundActivityFragment.this.m6559P();
        }
    }

    /* renamed from: P */
    public final void m6559P() {
        C5482i.m7101b().m7191L().m2454k(C1477v.m20620g(this)).mo2376d(new C5638a(getActivity()));
    }

    /* renamed from: Q */
    public final void m6558Q() {
        List<AdDataItem> activity_banner;
        AdData m7469a = C5379k.m7469a();
        if (((m7469a == null || (activity_banner = m7469a.getActivity_banner()) == null) ? 0 : activity_banner.size()) > 0) {
            LoadService<?> loadService = this.f23485f;
            if (loadService != null) {
                loadService.showSuccess();
            }
            C5378j.m7481g((XBanner) requireView().findViewById(R.id.banner), m7469a == null ? null : m7469a.getActivity_banner(), 0, 4, null);
            return;
        }
        LoadService<?> loadService2 = this.f23485f;
        if (loadService2 == null) {
            return;
        }
        loadService2.showCallback(C5353a.class);
    }

    /* renamed from: R */
    public final void m6557R() {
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
        AdData m7469a = C5379k.m7469a();
        if (m7469a != null && (activity_list = m7469a.getActivity_list()) != null) {
            i = activity_list.size();
        }
        if (i > 0) {
            activityAdapter.setNewData(m7469a == null ? null : m7469a.getActivity_list());
        }
    }

    /* renamed from: S */
    private final void m6556S() {
        MarqueeData m7459k = C5379k.m7459k();
        View view = null;
        List<MarqueeDataItem> activity = m7459k == null ? null : m7459k.getActivity();
        View view2 = getView();
        if (view2 != null) {
            view = view2.findViewById(R$id.marqueeView);
        }
        C5378j.m7484d((MyAdMarqueeView) view, activity);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).m5142I(false);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.refreshLayout);
        }
        ((SmartRefreshLayout) view2).m5136O(new C5639b());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6559P();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_found_activity, viewGroup, false), new C5640c());
        this.f23485f = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        m6556S();
        mo5551K();
        m6558Q();
        m6557R();
    }
}
