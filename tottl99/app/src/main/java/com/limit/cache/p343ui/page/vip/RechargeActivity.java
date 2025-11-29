package com.limit.cache.p343ui.page.vip;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0568r;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.RechargePayAdapter;
import com.limit.cache.bean.PayResult;
import com.limit.cache.bean.RechargeData;
import com.limit.cache.bean.RechargeListData;
import com.limit.cache.bean.login.AutoRegisterEntity;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5517r;
import com.limit.cache.p343ui.page.login.C5756e;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1456s;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p426c0.C7095p;
import p423f.p437x.p439c.C7234l;

@Route(path = "/app/RechargeActivity")
/* renamed from: com.limit.cache.ui.page.vip.RechargeActivity */
/* loaded from: classes.dex */
public final class RechargeActivity extends BaseActivity {

    /* renamed from: u */
    private RechargePayAdapter f22241u;

    /* renamed from: v */
    private Fragment f22242v;

    /* renamed from: w */
    private final List<Fragment> f22243w = new ArrayList();

    /* renamed from: x */
    private int f22244x;

    /* renamed from: y */
    private String f22245y;

    /* renamed from: z */
    private String f22246z;

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$a */
    /* loaded from: classes.dex */
    public static final class C6061a extends AbstractC5445c<AutoRegisterEntity> {

        /* renamed from: e */
        final /* synthetic */ String f22248e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6061a(String str) {
            super(RechargeActivity.this, true);
            this.f22248e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(AutoRegisterEntity autoRegisterEntity) {
            if (autoRegisterEntity == null) {
                ToastUtils.m15311s("注册失败！", new Object[0]);
                return;
            }
            ApplicationC5319b.f20658h.mo12210m(autoRegisterEntity.getAccount());
            ApplicationC5319b.f20658h.mo12211n(autoRegisterEntity.getPassword());
            RechargeActivity.this.m26546h1(autoRegisterEntity.getAccount(), autoRegisterEntity.getPassword(), this.f22248e);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$b */
    /* loaded from: classes.dex */
    public static final class C6062b extends AbstractC5445c<RechargeData> {
        C6062b() {
            super(RechargeActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo19264h(RechargeData rechargeData) {
            TextView textView;
            boolean m30328z;
            boolean z;
            Boolean bool = null;
            RechargeActivity.this.f22246z = rechargeData == null ? null : rechargeData.getPayqq();
            int i = 8;
            if (TextUtils.isEmpty(RechargeActivity.this.f22246z)) {
                TextView textView2 = (TextView) RechargeActivity.this.findViewById(R$id.tv_qq);
                C7234l.m30615c(textView2);
                textView2.setVisibility(8);
                textView = (TextView) RechargeActivity.this.findViewById(R$id.tv_qq_copy);
                C7234l.m30615c(textView);
            } else {
                TextView textView3 = (TextView) RechargeActivity.this.findViewById(R$id.tv_qq);
                C7234l.m30615c(textView3);
                textView3.setVisibility(0);
                textView = (TextView) RechargeActivity.this.findViewById(R$id.tv_qq_copy);
                C7234l.m30615c(textView);
                String str = RechargeActivity.this.f22246z;
                if (str != null) {
                    m30328z = C7095p.m30328z(str, "http", false, 2, null);
                    if (!m30328z) {
                        z = true;
                        if (z) {
                            i = 0;
                        }
                    }
                }
                z = false;
                if (z) {
                }
            }
            textView.setVisibility(i);
            TextView textView4 = (TextView) RechargeActivity.this.findViewById(R$id.tv_qq_copy);
            C7234l.m30615c(textView4);
            textView4.setText(RechargeActivity.this.f22246z);
            List<RechargeListData> list = rechargeData == null ? null : rechargeData.getList();
            if (list != null) {
                bool = Boolean.valueOf(!list.isEmpty());
            }
            C7234l.m30615c(bool);
            if (bool.booleanValue()) {
                list.get(0).setChecked(true);
                RechargePayAdapter rechargePayAdapter = RechargeActivity.this.f22241u;
                C7234l.m30615c(rechargePayAdapter);
                rechargePayAdapter.setNewData(list);
                for (RechargeListData rechargeListData : list) {
                    String component1 = rechargeListData.component1();
                    rechargeListData.component4();
                    rechargeListData.component5();
                    RechargeActivity.this.f22243w.add(RechargeMoneyFragment.f22262c.mo21750a(component1));
                }
                RechargeActivity.this.f22245y = list.get(0).getId();
                RechargeActivity rechargeActivity = RechargeActivity.this;
                rechargeActivity.m26551m1((Fragment) rechargeActivity.f22243w.get(0));
                RechargeActivity.this.m26550l1(0);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$c */
    /* loaded from: classes.dex */
    public static final class C6063c extends AbstractC5445c<PayAmountEntity> {
        C6063c() {
            super(RechargeActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(PayAmountEntity payAmountEntity) {
            if (payAmountEntity != null) {
                ((TextView) RechargeActivity.this.findViewById(R$id.tv_activity_wallet_km_money)).setText(C1456s.m7413c(Double.valueOf(payAmountEntity.getAmount())));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$d */
    /* loaded from: classes.dex */
    public static final class C6064d extends AbstractC5445c<UserInfo> {

        /* renamed from: e */
        final /* synthetic */ String f22252e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6064d(String str) {
            super(RechargeActivity.this, true);
            this.f22252e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(UserInfo userInfo) {
            C5756e.f21633a.mo21450a(userInfo, RechargeActivity.this);
            C7759c.m32683c().mo26425l(new UpdateUserLocalDataEvent());
            C5352i.m23829g(RechargeActivity.this);
            RechargeActivity rechargeActivity = RechargeActivity.this;
            rechargeActivity.m26547i1(rechargeActivity.f22245y, this.f22252e);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$e */
    /* loaded from: classes.dex */
    public static final class C6065e extends AbstractC5445c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f22253d;

        /* renamed from: e */
        final /* synthetic */ String f22254e;

        /* renamed from: f */
        final /* synthetic */ RechargeActivity f22255f;

        /* renamed from: g */
        final /* synthetic */ String f22256g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6065e(String str, String str2, RechargeActivity rechargeActivity, String str3) {
            super(rechargeActivity, true);
            this.f22253d = str;
            this.f22254e = str2;
            this.f22255f = rechargeActivity;
            this.f22256g = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Auth auth) {
            ApplicationC5319b.f20658h.mo12211n(this.f22253d);
            ApplicationC5319b.f20658h.mo12210m(this.f22254e);
            ApplicationC5319b applicationC5319b = ApplicationC5319b.f20658h;
            String str = null;
            String user_id = auth == null ? null : auth.getUser_id();
            if (auth != null) {
                str = auth.getToken();
            }
            applicationC5319b.mo12212o(new Auth(user_id, str));
            this.f22255f.m26534V0(this.f22256g);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$f */
    /* loaded from: classes.dex */
    public static final class C6066f extends AbstractC5445c<PayResult> {
        C6066f() {
            super(RechargeActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(PayResult payResult) {
            C5352i.m23807I(RechargeActivity.this, payResult == null ? null : payResult.getUrl());
        }
    }

    /* renamed from: R0 */
    private final void m26530R0(String str) {
        C5456i.m24297b().mo21031d0().mo24599k(C1459v.m7424f(this)).mo24598d(new C6061a(str));
    }

    /* renamed from: S0 */
    private final void m26531S0() {
        TextView mo12191z0 = mo12191z0();
        mo12191z0.setText("交易记录");
        mo12191z0.setVisibility(0);
        mo12191z0.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m26532T0(RechargeActivity.this, view);
            }
        });
        C5456i.m24297b().mo21038h().mo24599k(C1459v.m7424f(this)).mo24598d(new C6062b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m26532T0(RechargeActivity rechargeActivity, View view) {
        C7234l.m30617e(rechargeActivity, "this$0");
        C5352i.m23808J(rechargeActivity);
    }

    /* renamed from: U0 */
    private final void m26533U0() {
        C5456i.m24297b().mo21062t().mo24599k(C1459v.m7424f(this)).mo24598d(new C6063c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public final void m26534V0(String str) {
        C5456i.m24297b().mo21020W().mo24599k(C1459v.m7424f(this)).mo24598d(new C6064d(str));
    }

    /* renamed from: W0 */
    private final void m26535W0() {
        ((TextView) findViewById(R$id.tv_qq_copy)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m26536X0(RechargeActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_qq)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m26537Y0(RechargeActivity.this, view);
            }
        });
        ((Button) findViewById(R$id.btn_recharge)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m26538Z0(RechargeActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_activity_wallet_km_money)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m26539a1(RechargeActivity.this, view);
            }
        });
        m26548j1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m26536X0(RechargeActivity rechargeActivity, View view) {
        C7234l.m30617e(rechargeActivity, "this$0");
        C1464y.m7449b(rechargeActivity.f22246z, rechargeActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public static final void m26537Y0(RechargeActivity rechargeActivity, View view) {
        C7234l.m30617e(rechargeActivity, "this$0");
        C5352i.m23840r(rechargeActivity, rechargeActivity.f22246z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public static final void m26538Z0(RechargeActivity rechargeActivity, View view) {
        C7234l.m30617e(rechargeActivity, "this$0");
        String mo21749M = ((RechargeMoneyFragment) rechargeActivity.f22243w.get(rechargeActivity.f22244x)).mo21749M();
        if (TextUtils.isEmpty(mo21749M)) {
            C1465z.m7463e(rechargeActivity, rechargeActivity.getString(R.string.pls_select_amount));
        } else if (ApplicationC5319b.f20658h.mo12209l()) {
            rechargeActivity.m26530R0(mo21749M);
        } else {
            rechargeActivity.m26547i1(rechargeActivity.f22245y, mo21749M);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public static final void m26539a1(RechargeActivity rechargeActivity, View view) {
        C7234l.m30617e(rechargeActivity, "this$0");
        rechargeActivity.m26533U0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h1 */
    public final void m26546h1(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m15311s("账号为空", new Object[0]);
        } else if (TextUtils.isEmpty(str2)) {
            ToastUtils.m15311s("密码为空", new Object[0]);
        } else {
            C5456i.m24297b().mo21002M(str, str2).mo24599k(C1459v.m7424f(this)).mo24598d(new C6065e(str2, str, this, str3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i1 */
    public final void m26547i1(String str, String str2) {
        C5456i.m24297b().mo21018U(str, str2).mo24599k(C1459v.m7424f(this)).mo24598d(new C6066f());
    }

    /* renamed from: j1 */
    private final void m26548j1() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        int i = R$id.rv_recharge_type;
        ((RecyclerView) findViewById(i)).setLayoutManager(gridLayoutManager);
        this.f22241u = new RechargePayAdapter(R.layout.item_recharge_pay);
        ((RecyclerView) findViewById(i)).setAdapter(this.f22241u);
        RechargePayAdapter rechargePayAdapter = this.f22241u;
        C7234l.m30615c(rechargePayAdapter);
        rechargePayAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.vip.g
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                RechargeActivity.m26549k1(RechargeActivity.this, baseQuickAdapter, view, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k1 */
    public static final void m26549k1(RechargeActivity rechargeActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(rechargeActivity, "this$0");
        RechargePayAdapter rechargePayAdapter = rechargeActivity.f22241u;
        C7234l.m30615c(rechargePayAdapter);
        int itemCount = rechargePayAdapter.getItemCount();
        if (itemCount > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                RechargePayAdapter rechargePayAdapter2 = rechargeActivity.f22241u;
                C7234l.m30615c(rechargePayAdapter2);
                rechargePayAdapter2.getData().get(i2).setChecked(i2 == i);
                if (i3 >= itemCount) {
                    break;
                }
                i2 = i3;
            }
        }
        rechargeActivity.m26550l1(i);
        rechargeActivity.f22244x = i;
        RechargePayAdapter rechargePayAdapter3 = rechargeActivity.f22241u;
        C7234l.m30615c(rechargePayAdapter3);
        RechargeListData item = rechargePayAdapter3.getItem(i);
        C7234l.m30615c(item);
        rechargeActivity.f22245y = item.getId();
        baseQuickAdapter.notifyDataSetChanged();
        rechargeActivity.m26551m1(rechargeActivity.f22243w.get(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l1 */
    public final void m26550l1(int i) {
        TextView textView;
        int i2;
        RechargePayAdapter rechargePayAdapter = this.f22241u;
        C7234l.m30615c(rechargePayAdapter);
        RechargeListData item = rechargePayAdapter.getItem(i);
        C7234l.m30615c(item);
        if (item.getType() == 2) {
            LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_recharge);
            C7234l.m30615c(linearLayout);
            linearLayout.setVisibility(8);
            Button button = (Button) findViewById(R$id.btn_recharge);
            C7234l.m30615c(button);
            button.setVisibility(8);
            textView = (TextView) findViewById(R$id.tv_recharge_title);
            C7234l.m30615c(textView);
            i2 = R.string.contact_type;
        } else {
            LinearLayout linearLayout2 = (LinearLayout) findViewById(R$id.ll_recharge);
            C7234l.m30615c(linearLayout2);
            linearLayout2.setVisibility(0);
            Button button2 = (Button) findViewById(R$id.btn_recharge);
            C7234l.m30615c(button2);
            button2.setVisibility(0);
            textView = (TextView) findViewById(R$id.tv_recharge_title);
            C7234l.m30615c(textView);
            i2 = R.string.recharge_amount;
        }
        textView.setText(getString(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m1 */
    public final void m26551m1(Fragment fragment) {
        if (this.f22242v == fragment) {
            return;
        }
        AbstractC0568r mo3359i = mo3155c0().mo3359i();
        C7234l.m30616d(mo3359i, "supportFragmentManager.beginTransaction()");
        Fragment fragment2 = this.f22242v;
        if (fragment2 != null) {
            C7234l.m30615c(fragment2);
            mo3359i.mo3239o(fragment2);
        }
        if (fragment.isAdded()) {
            mo3359i.mo3243u(fragment);
        } else {
            mo3359i.mo3470c(R.id.fl_content, fragment, fragment.getClass().getSimpleName());
        }
        mo3359i.mo3233h();
        this.f22242v = fragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_recharge);
        mo12187B0(findViewById(R.id.toolbar));
        mo12190F0("充值中心");
        m26535W0();
        m26533U0();
        m26531S0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C5517r.f21061a.mo21168a(this);
    }
}
