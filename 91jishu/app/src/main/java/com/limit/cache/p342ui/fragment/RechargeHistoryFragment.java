package com.limit.cache.p342ui.fragment;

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
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.umeng.analytics.pro.C6475am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1474s;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.C7145r;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment */
/* loaded from: classes.dex */
public final class RechargeHistoryFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5588a f23342f = new C5588a(null);

    /* renamed from: g */
    private final int f23343g;

    /* renamed from: h */
    private RechargeHistoryAdapter f23344h;

    /* renamed from: i */
    private int f23345i = 1;

    /* renamed from: j */
    private LoadService<?> f23346j;

    /* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment$a */
    /* loaded from: classes.dex */
    public static final class C5588a {
        private C5588a() {
        }

        public /* synthetic */ C5588a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final BaseFragment m6743a(int i) {
            return new RechargeHistoryFragment(i);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment$b */
    /* loaded from: classes.dex */
    public static final class C5589b extends AbstractC5471c<PayHistoryEntity> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5589b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            RechargeHistoryFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            List<PayHistoryItemEntity> data;
            LoadService loadService;
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            RechargeHistoryAdapter rechargeHistoryAdapter = RechargeHistoryFragment.this.f23344h;
            boolean z = true;
            if (rechargeHistoryAdapter == null || (data = rechargeHistoryAdapter.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = RechargeHistoryFragment.this.f23346j) == null) {
                return;
            }
            loadService.showCallback(C5354b.class);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(PayHistoryEntity payHistoryEntity) {
            List<PayHistoryItemEntity> data;
            LoadService loadService;
            LoadService loadService2 = RechargeHistoryFragment.this.f23346j;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            if (payHistoryEntity != null && payHistoryEntity.getList() != null) {
                View view = null;
                boolean z = true;
                if (RechargeHistoryFragment.this.f23345i == 1) {
                    View view2 = RechargeHistoryFragment.this.getView();
                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.refreshLayout));
                    if (smartRefreshLayout != null) {
                        smartRefreshLayout.m5115w();
                    }
                    RechargeHistoryAdapter rechargeHistoryAdapter = RechargeHistoryFragment.this.f23344h;
                    if (rechargeHistoryAdapter != null) {
                        rechargeHistoryAdapter.setNewData(payHistoryEntity.getList());
                    }
                } else {
                    View view3 = RechargeHistoryFragment.this.getView();
                    SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.refreshLayout));
                    if (smartRefreshLayout2 != null) {
                        smartRefreshLayout2.m5120r();
                    }
                    RechargeHistoryAdapter rechargeHistoryAdapter2 = RechargeHistoryFragment.this.f23344h;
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
                        smartRefreshLayout3.m5142I(false);
                    }
                }
                RechargeHistoryAdapter rechargeHistoryAdapter3 = RechargeHistoryFragment.this.f23344h;
                if (rechargeHistoryAdapter3 == null || (data = rechargeHistoryAdapter3.getData()) == null || !data.isEmpty()) {
                    z = false;
                }
                if (z && payHistoryEntity.getList().isEmpty() && (loadService = RechargeHistoryFragment.this.f23346j) != null) {
                    loadService.showCallback(C5353a.class);
                }
            }
            RechargeHistoryFragment.this.m6744W(payHistoryEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment$c */
    /* loaded from: classes.dex */
    public static final class C5590c implements AbstractC6204h {
        C5590c() {
            RechargeHistoryFragment.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
        /* renamed from: g */
        public void mo5089g(AbstractC6190f abstractC6190f) {
            C7261l.m1863e(abstractC6190f, "refreshLayout");
            RechargeHistoryFragment.this.f23345i = 1;
            RechargeHistoryFragment.this.m6748S();
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
        /* renamed from: p */
        public void mo5098p(AbstractC6190f abstractC6190f) {
            C7261l.m1863e(abstractC6190f, "refreshLayout");
            RechargeHistoryFragment.this.f23345i++;
            RechargeHistoryFragment.this.m6748S();
        }
    }

    public RechargeHistoryFragment(int i) {
        this.f23343g = i;
    }

    /* renamed from: S */
    public final C7145r m6748S() {
        C5482i.m7101b().m7159e(this.f23345i, this.f23343g, 20).m2454k(C1477v.m20620g(this)).mo2376d(new C5589b(getActivity()));
        return C7145r.f29143a;
    }

    /* renamed from: T */
    private final void m6747T() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RechargeHistoryAdapter rechargeHistoryAdapter = new RechargeHistoryAdapter(R.layout.item_recharge_history, new ArrayList());
        this.f23344h = rechargeHistoryAdapter;
        if (rechargeHistoryAdapter != null) {
            rechargeHistoryAdapter.m7669c(this.f23343g);
        }
        LayoutInflater from = LayoutInflater.from(getActivity());
        View view3 = getView();
        View inflate = from.inflate(R.layout.empty_activity_two, (ViewGroup) (view3 == null ? null : view3.findViewById(R$id.recyclerView)), false);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.w
            {
                RechargeHistoryFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                RechargeHistoryFragment.m6746U(RechargeHistoryFragment.this, view4);
            }
        });
        RechargeHistoryAdapter rechargeHistoryAdapter2 = this.f23344h;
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
        recyclerView2.setAdapter(this.f23344h);
    }

    /* renamed from: U */
    public static final void m6746U(RechargeHistoryFragment rechargeHistoryFragment, View view) {
        C7261l.m1863e(rechargeHistoryFragment, "this$0");
        rechargeHistoryFragment.m6748S();
    }

    /* renamed from: W */
    public final void m6744W(PayHistoryEntity payHistoryEntity) {
        String str;
        if (payHistoryEntity == null) {
            return;
        }
        String m20631d = C1474s.m20631d(payHistoryEntity.getSum());
        int count = payHistoryEntity.getCount();
        if (this.f23343g == 1) {
            str = "金额合计：¥" + m20631d + "  成功充值：" + count + "笔  赠送金额：¥" + C1474s.m20631d(payHistoryEntity.getGive());
        } else {
            str = "金额合计：¥" + m20631d + "  成功消费：" + count + (char) 31508;
        }
        View view = getView();
        ((TextView) (view == null ? null : view.findViewById(R$id.tv_fragment_recharge_history_title))).setText(str);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).m5141J(false);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.refreshLayout);
        }
        ((SmartRefreshLayout) view2).m5136O(new C5590c());
        m6747T();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6748S();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_recharge_history, viewGroup, false), this);
        this.f23346j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        m6748S();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        mo5551K();
    }
}
