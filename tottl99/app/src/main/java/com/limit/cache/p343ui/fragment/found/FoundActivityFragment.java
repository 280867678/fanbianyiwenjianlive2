package com.limit.cache.p343ui.fragment.found;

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
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p337d.C5353j;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.shortvideo.p348dc.MarqueeData;
import com.limit.shortvideo.p348dc.MarqueeDataItem;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.stx.xhb.xbanner.XBanner;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment */
/* loaded from: classes.dex */
public final class FoundActivityFragment extends LazyFragment {

    /* renamed from: f */
    private LoadService<?> f21333f;

    /* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment$a */
    /* loaded from: classes.dex */
    public static final class C5612a extends AbstractC5445c<AdData> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5612a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            FoundActivityFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            View view = FoundActivityFragment.this.getView();
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).mo22393w();
            FoundActivityFragment.this.m25030Q();
            FoundActivityFragment.this.m25031R();
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(AdData adData) {
            View view = FoundActivityFragment.this.getView();
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).mo22393w();
            if (adData != null) {
                C5354k.m23876p(adData);
                FoundActivityFragment.this.m25030Q();
                FoundActivityFragment.this.m25031R();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment$b */
    /* loaded from: classes.dex */
    public static final class C5613b implements AbstractC6177h {
        C5613b() {
            FoundActivityFragment.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
        /* renamed from: g */
        public void mo20900g(AbstractC6163f abstractC6163f) {
            C7234l.m30617e(abstractC6163f, "refreshLayout");
            FoundActivityFragment.this.m25029P();
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
        /* renamed from: p */
        public void mo20881p(AbstractC6163f abstractC6163f) {
            C7234l.m30617e(abstractC6163f, "refreshLayout");
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.found.FoundActivityFragment$c */
    /* loaded from: classes.dex */
    static final class C5614c implements Callback.OnReloadListener {
        C5614c() {
            FoundActivityFragment.this = r1;
        }

        @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
        public final void onReload(View view) {
            FoundActivityFragment.this.m25029P();
        }
    }

    /* renamed from: P */
    public final void m25029P() {
        C5456i.m24297b().mo21000L().mo24599k(C1459v.m7425g(this)).mo24598d(new C5612a(getActivity()));
    }

    /* renamed from: Q */
    public final void m25030Q() {
        List<AdDataItem> activity_banner;
        AdData m23863a = C5354k.m23863a();
        if (((m23863a == null || (activity_banner = m23863a.getActivity_banner()) == null) ? 0 : activity_banner.size()) > 0) {
            LoadService<?> loadService = this.f21333f;
            if (loadService != null) {
                loadService.showSuccess();
            }
            C5353j.m23855g((XBanner) requireView().findViewById(R.id.banner), m23863a == null ? null : m23863a.getActivity_banner(), 0, 4, null);
            return;
        }
        LoadService<?> loadService2 = this.f21333f;
        if (loadService2 == null) {
            return;
        }
        loadService2.showCallback(C5328a.class);
    }

    /* renamed from: R */
    public final void m25031R() {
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
        AdData m23863a = C5354k.m23863a();
        if (m23863a != null && (activity_list = m23863a.getActivity_list()) != null) {
            i = activity_list.size();
        }
        if (i > 0) {
            activityAdapter.setNewData(m23863a == null ? null : m23863a.getActivity_list());
        }
    }

    /* renamed from: S */
    private final void m25032S() {
        MarqueeData m23871k = C5354k.m23871k();
        View view = null;
        List<MarqueeDataItem> activity = m23871k == null ? null : m23871k.getActivity();
        View view2 = getView();
        if (view2 != null) {
            view = view2.findViewById(R$id.marqueeView);
        }
        C5353j.m23852d((MyAdMarqueeView) view, activity);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).mo22350I(false);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.refreshLayout);
        }
        ((SmartRefreshLayout) view2).mo22356O(new C5613b());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m25029P();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_found_activity, viewGroup, false), new C5614c());
        this.f21333f = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        m25032S();
        mo12193K();
        m25030Q();
        m25031R();
    }
}
