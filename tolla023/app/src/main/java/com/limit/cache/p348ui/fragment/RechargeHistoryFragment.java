package com.limit.cache.p348ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.base.LazyFragment;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.R$id;
import com.limit.cache.adapter.vip.RechargeHistoryAdapter;
import com.limit.cache.bean.vip.PayHistoryEntity;
import com.limit.cache.bean.vip.PayHistoryItemEntity;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1490t;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment */
/* loaded from: classes.dex */
public final class RechargeHistoryFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5750a f23735f = new C5750a(null);

    /* renamed from: g */
    private final int f23736g;

    /* renamed from: h */
    private RechargeHistoryAdapter f23737h;

    /* renamed from: i */
    private int f23738i = 1;

    /* renamed from: j */
    private LoadService<?> f23739j;

    /* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment$a */
    /* loaded from: classes.dex */
    public static final class C5750a {
        private C5750a() {
        }

        public /* synthetic */ C5750a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final BaseFragment m7341a(int i) {
            return new RechargeHistoryFragment(i);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment$b */
    /* loaded from: classes.dex */
    public static final class C5751b extends AbstractC5583c<PayHistoryEntity> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5751b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            RechargeHistoryFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            List<PayHistoryItemEntity> data;
            LoadService loadService;
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            RechargeHistoryAdapter rechargeHistoryAdapter = RechargeHistoryFragment.this.f23737h;
            boolean z = true;
            if (rechargeHistoryAdapter == null || (data = rechargeHistoryAdapter.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = RechargeHistoryFragment.this.f23739j) == null) {
                return;
            }
            loadService.showCallback(C5447b.class);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(PayHistoryEntity payHistoryEntity) {
            List<PayHistoryItemEntity> data;
            LoadService loadService;
            LoadService loadService2 = RechargeHistoryFragment.this.f23739j;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            if (payHistoryEntity != null && payHistoryEntity.getList() != null) {
                View view = null;
                boolean z = true;
                if (RechargeHistoryFragment.this.f23738i == 1) {
                    View view2 = RechargeHistoryFragment.this.getView();
                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.refreshLayout));
                    if (smartRefreshLayout != null) {
                        smartRefreshLayout.m5242w();
                    }
                    RechargeHistoryAdapter rechargeHistoryAdapter = RechargeHistoryFragment.this.f23737h;
                    if (rechargeHistoryAdapter != null) {
                        rechargeHistoryAdapter.setNewData(payHistoryEntity.getList());
                    }
                } else {
                    View view3 = RechargeHistoryFragment.this.getView();
                    SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.refreshLayout));
                    if (smartRefreshLayout2 != null) {
                        smartRefreshLayout2.m5247r();
                    }
                    RechargeHistoryAdapter rechargeHistoryAdapter2 = RechargeHistoryFragment.this.f23737h;
                    if (rechargeHistoryAdapter2 != null) {
                        rechargeHistoryAdapter2.addData((Collection) payHistoryEntity.getList());
                    }
                }
                if (payHistoryEntity.getList().isEmpty()) {
                    View view4 = RechargeHistoryFragment.this.getView();
                    if (view4 != null) {
                        view = view4.findViewById(R$id.refreshLayout);
                    }
                    SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) view;
                    if (smartRefreshLayout3 != null) {
                        smartRefreshLayout3.m5269I(false);
                    }
                }
                RechargeHistoryAdapter rechargeHistoryAdapter3 = RechargeHistoryFragment.this.f23737h;
                if (rechargeHistoryAdapter3 == null || (data = rechargeHistoryAdapter3.getData()) == null || !data.isEmpty()) {
                    z = false;
                }
                if (z && payHistoryEntity.getList().isEmpty() && (loadService = RechargeHistoryFragment.this.f23739j) != null) {
                    loadService.showCallback(C5446a.class);
                }
            }
            RechargeHistoryFragment.this.m7342b0(payHistoryEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment$c */
    /* loaded from: classes.dex */
    public static final class C5752c implements AbstractC6546h {
        C5752c() {
            RechargeHistoryFragment.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            C7603l.m1980e(abstractC6532f, "refreshLayout");
            RechargeHistoryFragment.this.f23738i++;
            RechargeHistoryFragment.this.m7346X();
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            C7603l.m1980e(abstractC6532f, "refreshLayout");
            RechargeHistoryFragment.this.f23738i = 1;
            RechargeHistoryFragment.this.m7346X();
        }
    }

    public RechargeHistoryFragment(int i) {
        this.f23736g = i;
    }

    /* renamed from: X */
    public final C7487r m7346X() {
        C5594i.m7839b().m7910e(this.f23738i, this.f23736g, 20).m2583k(C1493w.m21633g(this)).mo2505d(new C5751b(getActivity()));
        return C7487r.f29901a;
    }

    /* renamed from: Y */
    private final void m7345Y() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RechargeHistoryAdapter rechargeHistoryAdapter = new RechargeHistoryAdapter(R.layout.item_recharge_history, new ArrayList());
        this.f23737h = rechargeHistoryAdapter;
        if (rechargeHistoryAdapter != null) {
            rechargeHistoryAdapter.m8527c(this.f23736g);
        }
        LayoutInflater from = LayoutInflater.from(getActivity());
        View view3 = getView();
        View inflate = from.inflate(R.layout.empty_activity_two, (ViewGroup) (view3 == null ? null : view3.findViewById(R$id.recyclerView)), false);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.b0
            {
                RechargeHistoryFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                RechargeHistoryFragment.m7344Z(RechargeHistoryFragment.this, view4);
            }
        });
        RechargeHistoryAdapter rechargeHistoryAdapter2 = this.f23737h;
        if (rechargeHistoryAdapter2 != null) {
            rechargeHistoryAdapter2.setEmptyView(inflate);
        }
        View view4 = getView();
        if (view4 != null) {
            view2 = view4.findViewById(R$id.recyclerView);
        }
        RecyclerView recyclerView2 = (RecyclerView) view2;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setAdapter(this.f23737h);
    }

    /* renamed from: Z */
    public static final void m7344Z(RechargeHistoryFragment rechargeHistoryFragment, View view) {
        C7603l.m1980e(rechargeHistoryFragment, "this$0");
        rechargeHistoryFragment.m7346X();
    }

    /* renamed from: b0 */
    public final void m7342b0(PayHistoryEntity payHistoryEntity) {
        String str;
        if (payHistoryEntity == null) {
            return;
        }
        String m21645d = C1490t.m21645d(payHistoryEntity.getSum());
        int count = payHistoryEntity.getCount();
        if (this.f23736g == 1) {
            str = "金额合计：¥" + m21645d + "  成功充值：" + count + "笔  赠送金额：¥" + C1490t.m21645d(payHistoryEntity.getGive());
        } else {
            str = "金额合计：¥" + m21645d + "  成功消费：" + count + (char) 31508;
        }
        View view = getView();
        ((TextView) (view == null ? null : view.findViewById(R$id.tv_fragment_recharge_history_title))).setText(str);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).m5268J(false);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.refreshLayout);
        }
        ((SmartRefreshLayout) view2).m5263O(new C5752c());
        m7345Y();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7346X();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_recharge_history, viewGroup, false), this);
        this.f23739j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        m7346X();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        mo5822O();
    }
}
