package com.limit.cache.p348ui.page.vip;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.R$id;
import com.limit.cache.adapter.AgentRechargeMoneyAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.RechargeMoney;
import com.limit.cache.dialog.ManualRechargeDialog;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.vip.AgentRechargeFragment */
/* loaded from: classes.dex */
public final class AgentRechargeFragment extends BaseFragment {

    /* renamed from: c */
    public static final C6423a f25109c = new C6423a(null);

    /* renamed from: d */
    private View f25110d;

    /* renamed from: e */
    private AgentRechargeMoneyAdapter f25111e;

    /* renamed from: f */
    private String f25112f;

    /* renamed from: g */
    private String f25113g;

    /* renamed from: com.limit.cache.ui.page.vip.AgentRechargeFragment$a */
    /* loaded from: classes.dex */
    public static final class C6423a {
        private C6423a() {
        }

        public /* synthetic */ C6423a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final Fragment m5567a(String str, String str2) {
            AgentRechargeFragment agentRechargeFragment = new AgentRechargeFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            bundle.putString("info", str2);
            agentRechargeFragment.setArguments(bundle);
            return agentRechargeFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.AgentRechargeFragment$b */
    /* loaded from: classes.dex */
    public static final class C6424b extends AbstractC5583c<ListEntity<RechargeMoney>> {
        C6424b(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<RechargeMoney> listEntity) {
            List<RechargeMoney> list = listEntity == null ? null : listEntity.getList();
            AgentRechargeMoneyAdapter agentRechargeMoneyAdapter = AgentRechargeFragment.this.f25111e;
            if (agentRechargeMoneyAdapter == null) {
                return;
            }
            agentRechargeMoneyAdapter.setNewData(list);
        }
    }

    /* renamed from: P */
    private final C7487r m5571P() {
        C5594i.m7839b().m7886m(this.f25112f).m2583k(C1493w.m21633g(this)).mo2505d(new C6424b(this.f13691b));
        return C7487r.f29901a;
    }

    /* renamed from: S */
    private final void m5569S() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13691b);
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).setLayoutManager(linearLayoutManager);
        this.f25111e = new AgentRechargeMoneyAdapter(R.layout.item_recharge_manual);
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setAdapter(this.f25111e);
        if (!TextUtils.isEmpty(this.f25113g)) {
            View view4 = getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.tv_tips);
            }
            ((TextView) view2).setText(getString(R.string.friendly_tips, this.f25113g));
        }
        AgentRechargeMoneyAdapter agentRechargeMoneyAdapter = this.f25111e;
        if (agentRechargeMoneyAdapter == null) {
            return;
        }
        agentRechargeMoneyAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.vip.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                AgentRechargeFragment.m5568T(AgentRechargeFragment.this, baseQuickAdapter, view5, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public static final void m5568T(AgentRechargeFragment agentRechargeFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ManualRechargeDialog manualRechargeDialog;
        AbstractC0557j childFragmentManager;
        String str;
        C7603l.m1980e(agentRechargeFragment, "this$0");
        RechargeMoney rechargeMoney = null;
        if (view.getId() == R.id.tv_wx) {
            Activity activity = agentRechargeFragment.f13691b;
            AgentRechargeMoneyAdapter agentRechargeMoneyAdapter = agentRechargeFragment.f25111e;
            if (agentRechargeMoneyAdapter != null) {
                rechargeMoney = agentRechargeMoneyAdapter.getItem(i);
            }
            manualRechargeDialog = new ManualRechargeDialog(activity, rechargeMoney, 0);
            childFragmentManager = agentRechargeFragment.getChildFragmentManager();
            str = "wxTips";
        } else if (view.getId() != R.id.tv_qq) {
            return;
        } else {
            Activity activity2 = agentRechargeFragment.f13691b;
            AgentRechargeMoneyAdapter agentRechargeMoneyAdapter2 = agentRechargeFragment.f25111e;
            if (agentRechargeMoneyAdapter2 != null) {
                rechargeMoney = agentRechargeMoneyAdapter2.getItem(i);
            }
            manualRechargeDialog = new ManualRechargeDialog(activity2, rechargeMoney, 1);
            childFragmentManager = agentRechargeFragment.getChildFragmentManager();
            str = "qqTips";
        }
        manualRechargeDialog.show(childFragmentManager, str);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_agent_recharge, viewGroup, false);
        this.f25110d = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        this.f25112f = requireArguments().getString("id");
        this.f25113g = requireArguments().getString("info");
        m5569S();
        m5571P();
    }
}
