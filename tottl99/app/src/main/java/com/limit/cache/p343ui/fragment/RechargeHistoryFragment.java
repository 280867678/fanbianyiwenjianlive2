package com.limit.cache.p343ui.fragment;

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
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1456s;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.C7118r;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment */
/* loaded from: classes.dex */
public final class RechargeHistoryFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5562a f21190f = new C5562a(null);

    /* renamed from: g */
    private final int f21191g;

    /* renamed from: h */
    private RechargeHistoryAdapter f21192h;

    /* renamed from: i */
    private int f21193i = 1;

    /* renamed from: j */
    private LoadService<?> f21194j;

    /* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment$a */
    /* loaded from: classes.dex */
    public static final class C5562a {
        private C5562a() {
        }

        public /* synthetic */ C5562a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final BaseFragment mo21250a(int i) {
            return new RechargeHistoryFragment(i);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment$b */
    /* loaded from: classes.dex */
    public static final class C5563b extends AbstractC5445c<PayHistoryEntity> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5563b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            RechargeHistoryFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            List<PayHistoryItemEntity> data;
            LoadService loadService;
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            RechargeHistoryAdapter rechargeHistoryAdapter = RechargeHistoryFragment.this.f21192h;
            boolean z = true;
            if (rechargeHistoryAdapter == null || (data = rechargeHistoryAdapter.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = RechargeHistoryFragment.this.f21194j) == null) {
                return;
            }
            loadService.showCallback(C5329b.class);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(PayHistoryEntity payHistoryEntity) {
            List<PayHistoryItemEntity> data;
            LoadService loadService;
            LoadService loadService2 = RechargeHistoryFragment.this.f21194j;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            if (payHistoryEntity != null && payHistoryEntity.getList() != null) {
                View view = null;
                boolean z = true;
                if (RechargeHistoryFragment.this.f21193i == 1) {
                    View view2 = RechargeHistoryFragment.this.getView();
                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.refreshLayout));
                    if (smartRefreshLayout != null) {
                        smartRefreshLayout.mo22393w();
                    }
                    RechargeHistoryAdapter rechargeHistoryAdapter = RechargeHistoryFragment.this.f21192h;
                    if (rechargeHistoryAdapter != null) {
                        rechargeHistoryAdapter.setNewData(payHistoryEntity.getList());
                    }
                } else {
                    View view3 = RechargeHistoryFragment.this.getView();
                    SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.refreshLayout));
                    if (smartRefreshLayout2 != null) {
                        smartRefreshLayout2.mo22382r();
                    }
                    RechargeHistoryAdapter rechargeHistoryAdapter2 = RechargeHistoryFragment.this.f21192h;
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
                        smartRefreshLayout3.mo22350I(false);
                    }
                }
                RechargeHistoryAdapter rechargeHistoryAdapter3 = RechargeHistoryFragment.this.f21192h;
                if (rechargeHistoryAdapter3 == null || (data = rechargeHistoryAdapter3.getData()) == null || !data.isEmpty()) {
                    z = false;
                }
                if (z && payHistoryEntity.getList().isEmpty() && (loadService = RechargeHistoryFragment.this.f21194j) != null) {
                    loadService.showCallback(C5328a.class);
                }
            }
            RechargeHistoryFragment.this.m24783W(payHistoryEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.RechargeHistoryFragment$c */
    /* loaded from: classes.dex */
    public static final class C5564c implements AbstractC6177h {
        C5564c() {
            RechargeHistoryFragment.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
        /* renamed from: g */
        public void mo20900g(AbstractC6163f abstractC6163f) {
            C7234l.m30617e(abstractC6163f, "refreshLayout");
            RechargeHistoryFragment.this.f21193i = 1;
            RechargeHistoryFragment.this.m24779S();
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
        /* renamed from: p */
        public void mo20881p(AbstractC6163f abstractC6163f) {
            C7234l.m30617e(abstractC6163f, "refreshLayout");
            RechargeHistoryFragment.this.f21193i++;
            RechargeHistoryFragment.this.m24779S();
        }
    }

    public RechargeHistoryFragment(int i) {
        this.f21191g = i;
    }

    /* renamed from: S */
    public final C7118r m24779S() {
        C5456i.m24297b().mo21032e(this.f21193i, this.f21191g, 20).mo24599k(C1459v.m7425g(this)).mo24598d(new C5563b(getActivity()));
        return C7118r.f26294a;
    }

    /* renamed from: T */
    private final void m24780T() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RechargeHistoryAdapter rechargeHistoryAdapter = new RechargeHistoryAdapter(R.layout.item_recharge_history, new ArrayList());
        this.f21192h = rechargeHistoryAdapter;
        if (rechargeHistoryAdapter != null) {
            rechargeHistoryAdapter.mo19359c(this.f21191g);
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
                RechargeHistoryFragment.m24781U(RechargeHistoryFragment.this, view4);
            }
        });
        RechargeHistoryAdapter rechargeHistoryAdapter2 = this.f21192h;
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
        recyclerView2.setAdapter(this.f21192h);
    }

    /* renamed from: U */
    public static final void m24781U(RechargeHistoryFragment rechargeHistoryFragment, View view) {
        C7234l.m30617e(rechargeHistoryFragment, "this$0");
        rechargeHistoryFragment.m24779S();
    }

    /* renamed from: W */
    public final void m24783W(PayHistoryEntity payHistoryEntity) {
        String str;
        if (payHistoryEntity == null) {
            return;
        }
        String m7414d = C1456s.m7414d(payHistoryEntity.getSum());
        int count = payHistoryEntity.getCount();
        if (this.f21191g == 1) {
            str = "金额合计：¥" + m7414d + "  成功充值：" + count + "笔  赠送金额：¥" + C1456s.m7414d(payHistoryEntity.getGive());
        } else {
            str = "金额合计：¥" + m7414d + "  成功消费：" + count + (char) 31508;
        }
        View view = getView();
        ((TextView) (view == null ? null : view.findViewById(R$id.tv_fragment_recharge_history_title))).setText(str);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).mo22351J(false);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.refreshLayout);
        }
        ((SmartRefreshLayout) view2).mo22356O(new C5564c());
        m24780T();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m24779S();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_recharge_history, viewGroup, false), this);
        this.f21194j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        m24779S();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        mo12193K();
    }
}
