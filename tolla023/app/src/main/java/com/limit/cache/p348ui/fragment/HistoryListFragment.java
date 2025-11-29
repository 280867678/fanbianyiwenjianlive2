package com.limit.cache.p348ui.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.HistoryMvListAdapter;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p341d.C5502v;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.limit.cache.p348ui.page.mine.HistoryActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.ui.fragment.HistoryListFragment */
/* loaded from: classes.dex */
public class HistoryListFragment extends BaseFragment {

    /* renamed from: d */
    private View f23627d;

    /* renamed from: e */
    private HistoryMvListAdapter f23628e;

    /* renamed from: g */
    private SmartRefreshLayout f23630g;

    /* renamed from: c */
    private int f23626c = 1;

    /* renamed from: f */
    private int f23629f = 1;

    /* renamed from: com.limit.cache.ui.fragment.HistoryListFragment$a */
    /* loaded from: classes.dex */
    public class C5720a implements AbstractC6546h {
        C5720a() {
            HistoryListFragment.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            HistoryListFragment.this.m7505c0();
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            HistoryListFragment.this.m7504d0();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.HistoryListFragment$b */
    /* loaded from: classes.dex */
    public class C5721b extends AbstractC5583c<ListEntity<CacheMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5721b(Activity activity, boolean z) {
            super(activity, z);
            HistoryListFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<CacheMovie> listEntity) {
            if (listEntity != null) {
                HistoryListFragment.this.m7501g0(listEntity.getList());
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.HistoryListFragment$c */
    /* loaded from: classes.dex */
    public class C5722c extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f23633d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5722c(Activity activity, boolean z, String str) {
            super(activity, z);
            HistoryListFragment.this = r1;
            this.f23633d = str;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            HistoryListFragment.this.m7513U(this.f23633d);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.HistoryListFragment$d */
    /* loaded from: classes.dex */
    public class C5723d extends AbstractC5583c<ListEntity<CacheMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5723d(Activity activity, boolean z) {
            super(activity, z);
            HistoryListFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<CacheMovie> listEntity) {
            if (listEntity != null) {
                HistoryListFragment.this.m7501g0(listEntity.getList());
            }
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        public void onComplete() {
            super.onComplete();
            HistoryListFragment.this.f23630g.m5242w();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.HistoryListFragment$e */
    /* loaded from: classes.dex */
    public class C5724e extends AbstractC5583c<ListEntity<CacheMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5724e(Activity activity, boolean z) {
            super(activity, z);
            HistoryListFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<CacheMovie> listEntity) {
            if (listEntity != null) {
                HistoryListFragment.this.m7501g0(listEntity.getList());
            }
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        public void onComplete() {
            super.onComplete();
            HistoryListFragment.this.f23630g.m5247r();
        }
    }

    /* renamed from: U */
    public void m7513U(String str) {
        List<CacheMovie> data = this.f23628e.getData();
        Iterator<CacheMovie> it = data.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next().getId())) {
                it.remove();
            }
        }
        if (data.size() == 0) {
            ((HistoryActivity) getActivity()).m6112S0(this.f23626c);
        }
        C8162c.m177c().m168l(str);
        this.f23628e.notifyDataSetChanged();
    }

    /* renamed from: V */
    private void m7512V() {
        List<CacheMovie> data = this.f23628e.getData();
        StringBuilder sb = new StringBuilder();
        for (CacheMovie cacheMovie : data) {
            if (cacheMovie.isSelected()) {
                sb.append(cacheMovie.getId());
                sb.append(",");
            }
        }
        if (TextUtils.isEmpty(sb.toString())) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.please_choose_mv));
            return;
        }
        StringBuilder sb2 = new StringBuilder(sb.substring(0, sb.length() - 1));
        C5594i.m7839b().m7957I0(sb2.toString()).m2583k(C1493w.m21633g(this)).mo2505d(new C5722c(getActivity(), false, sb2.toString()));
    }

    /* renamed from: W */
    private void m7511W() {
        for (CacheMovie cacheMovie : this.f23628e.getData()) {
            cacheMovie.setSelected(false);
        }
        this.f23628e.m8718b();
    }

    /* renamed from: X */
    private void m7510X() {
        this.f23626c = getArguments().getInt("timeType");
        C5594i.m7839b().m7959H0(this.f23626c + "", this.f23629f + "").m2583k(C1493w.m21633g(this)).mo2505d(new C5721b(getActivity(), false));
    }

    /* renamed from: Y */
    private void m7509Y() {
        RecyclerView recyclerView = (RecyclerView) this.f23627d.findViewById(R.id.rv_list);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.f23627d.findViewById(R.id.refreshLayout);
        this.f23630g = smartRefreshLayout;
        smartRefreshLayout.m5268J(false);
        this.f23630g.m5263O(new C5720a());
        this.f23628e = new HistoryMvListAdapter(R.layout.item_history);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f23628e.setEmptyView(LayoutInflater.from(getActivity()).inflate(R.layout.empty_activity_two, (ViewGroup) recyclerView, false));
        recyclerView.setAdapter(this.f23628e);
    }

    /* renamed from: Z */
    public static HistoryListFragment m7508Z(int i) {
        HistoryListFragment historyListFragment = new HistoryListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("timeType", i);
        historyListFragment.setArguments(bundle);
        return historyListFragment;
    }

    /* renamed from: a0 */
    public /* synthetic */ void m7506b0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CacheMovie cacheMovie = this.f23628e.getData().get(i);
        if (!this.f23628e.m8715e()) {
            MoviesDetailActivity.m6517X1(getActivity(), cacheMovie.getMid());
            return;
        }
        cacheMovie.setSelected(!cacheMovie.isSelected());
        this.f23628e.notifyItemChanged(i);
    }

    /* renamed from: c0 */
    public void m7505c0() {
        this.f23629f++;
        C5594i.m7839b().m7959H0(this.f23626c + "", this.f23629f + "").m2583k(C1493w.m21633g(this)).mo2505d(new C5724e(getActivity(), false));
    }

    /* renamed from: d0 */
    public void m7504d0() {
        this.f23629f = 1;
        C5594i.m7839b().m7959H0(this.f23626c + "", this.f23629f + "").m2583k(C1493w.m21633g(this)).mo2505d(new C5723d(getActivity(), false));
    }

    /* renamed from: e0 */
    private void m7503e0() {
        m7511W();
        if (this.f23628e.getData().size() == 0) {
            ((HistoryActivity) getActivity()).m6112S0(this.f23626c);
        } else {
            ((HistoryActivity) getActivity()).m6106Y0(this.f23626c);
        }
    }

    /* renamed from: f0 */
    private void m7502f0() {
        for (CacheMovie cacheMovie : this.f23628e.getData()) {
            cacheMovie.setSelected(true);
        }
        this.f23628e.notifyDataSetChanged();
    }

    /* renamed from: g0 */
    public void m7501g0(List<CacheMovie> list) {
        if (this.f23629f == 1) {
            this.f23628e.setNewData(list);
        } else {
            for (CacheMovie cacheMovie : this.f23628e.getData()) {
                cacheMovie.setSelected(false);
            }
            this.f23628e.addData((Collection) list);
        }
        this.f23628e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.i
            {
                HistoryListFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HistoryListFragment.this.m7506b0(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: h0 */
    private void m7500h0() {
        this.f23628e.m8714f();
    }

    /* renamed from: i0 */
    private void m7499i0() {
        for (CacheMovie cacheMovie : this.f23628e.getData()) {
            cacheMovie.setSelected(false);
        }
        this.f23628e.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f23627d = layoutInflater.inflate(R.layout.page_list_view, viewGroup, false);
        C8162c.m177c().m164p(this);
        return this.f23627d;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @AbstractC8178m
    public void onReciveEvent(C5502v c5502v) {
        if (c5502v.m8179b() != this.f23626c || this.f23628e == null) {
            return;
        }
        switch (c5502v.m8180a()) {
            case 1:
                m7502f0();
                return;
            case 2:
                m7499i0();
                return;
            case 3:
                m7512V();
                return;
            case 4:
                m7503e0();
                return;
            case 5:
                m7500h0();
                return;
            case 6:
                m7511W();
                return;
            default:
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m7509Y();
        m7510X();
    }
}
