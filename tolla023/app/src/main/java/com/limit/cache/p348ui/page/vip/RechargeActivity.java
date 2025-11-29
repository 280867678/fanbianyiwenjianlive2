package com.limit.cache.p348ui.page.vip;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0579r;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.RechargePayAdapter;
import com.limit.cache.bean.PayResult;
import com.limit.cache.bean.RechargeData;
import com.limit.cache.bean.RechargeListData;
import com.limit.cache.bean.login.AutoRegisterEntity;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5686w;
import com.limit.cache.p348ui.page.login.C6057j;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1490t;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7603l;

@Route(path = "/app/RechargeActivity")
/* renamed from: com.limit.cache.ui.page.vip.RechargeActivity */
/* loaded from: classes.dex */
public final class RechargeActivity extends BaseActivity {

    /* renamed from: u */
    private RechargePayAdapter f25138u;

    /* renamed from: v */
    private Fragment f25139v;

    /* renamed from: w */
    private final List<Fragment> f25140w = new ArrayList();

    /* renamed from: x */
    private int f25141x;

    /* renamed from: y */
    private String f25142y;

    /* renamed from: z */
    private String f25143z;

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$a */
    /* loaded from: classes.dex */
    public static final class C6428a extends AbstractC5583c<AutoRegisterEntity> {

        /* renamed from: e */
        final /* synthetic */ String f25145e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6428a(String str) {
            super(RechargeActivity.this, true);
            this.f25145e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(AutoRegisterEntity autoRegisterEntity) {
            if (autoRegisterEntity == null) {
                ToastUtils.m15411t("注册失败！", new Object[0]);
                return;
            }
            ApplicationC5437b.f23061h.m15533m(autoRegisterEntity.getAccount());
            ApplicationC5437b.f23061h.m15532n(autoRegisterEntity.getPassword());
            RechargeActivity.this.m5507r1(autoRegisterEntity.getAccount(), autoRegisterEntity.getPassword(), this.f25145e);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$b */
    /* loaded from: classes.dex */
    public static final class C6429b extends AbstractC5583c<RechargeData> {
        C6429b() {
            super(RechargeActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(RechargeData rechargeData) {
            Boolean bool = null;
            RechargeActivity.this.f25143z = rechargeData == null ? null : rechargeData.getPayqq();
            if (TextUtils.isEmpty(RechargeActivity.this.f25143z)) {
                TextView textView = (TextView) RechargeActivity.this.findViewById(R$id.tv_service);
                C7603l.m1982c(textView);
                textView.setVisibility(8);
            } else {
                TextView textView2 = (TextView) RechargeActivity.this.findViewById(R$id.tv_service);
                C7603l.m1982c(textView2);
                textView2.setVisibility(0);
            }
            List<RechargeListData> list = rechargeData == null ? null : rechargeData.getList();
            if (list != null) {
                bool = Boolean.valueOf(!list.isEmpty());
            }
            C7603l.m1982c(bool);
            if (bool.booleanValue()) {
                list.get(0).setChecked(true);
                RechargePayAdapter rechargePayAdapter = RechargeActivity.this.f25138u;
                C7603l.m1982c(rechargePayAdapter);
                rechargePayAdapter.setNewData(list);
                for (RechargeListData rechargeListData : list) {
                    String component1 = rechargeListData.component1();
                    int component4 = rechargeListData.component4();
                    String component5 = rechargeListData.component5();
                    if (component4 == 1) {
                        RechargeActivity.this.f25140w.add(RechargeMoneyFragment.f25159c.m5481a(component1));
                    } else {
                        RechargeActivity.this.f25140w.add(AgentRechargeFragment.f25109c.m5567a(component1, component5));
                    }
                }
                RechargeActivity.this.f25142y = list.get(0).getId();
                RechargeActivity rechargeActivity = RechargeActivity.this;
                rechargeActivity.m5502w1((Fragment) rechargeActivity.f25140w.get(0));
                RechargeActivity.this.m5503v1(0);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$c */
    /* loaded from: classes.dex */
    public static final class C6430c extends AbstractC5583c<PayAmountEntity> {
        C6430c() {
            super(RechargeActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(PayAmountEntity payAmountEntity) {
            if (payAmountEntity != null) {
                ((TextView) RechargeActivity.this.findViewById(R$id.tv_wallet_money)).setText(C1490t.m21646c(Double.valueOf(payAmountEntity.getAmount())));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$d */
    /* loaded from: classes.dex */
    public static final class C6431d extends AbstractC5583c<UserInfo> {

        /* renamed from: e */
        final /* synthetic */ String f25149e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6431d(String str) {
            super(RechargeActivity.this, true);
            this.f25149e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(UserInfo userInfo) {
            C6057j.f24392a.m6619a(userInfo, RechargeActivity.this);
            C8162c.m177c().m168l(new UpdateUserLocalDataEvent());
            C5477j.m8302k(RechargeActivity.this);
            RechargeActivity rechargeActivity = RechargeActivity.this;
            rechargeActivity.m5506s1(rechargeActivity.f25142y, this.f25149e);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$e */
    /* loaded from: classes.dex */
    public static final class C6432e extends AbstractC5583c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f25150d;

        /* renamed from: e */
        final /* synthetic */ String f25151e;

        /* renamed from: f */
        final /* synthetic */ RechargeActivity f25152f;

        /* renamed from: g */
        final /* synthetic */ String f25153g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6432e(String str, String str2, RechargeActivity rechargeActivity, String str3) {
            super(rechargeActivity, true);
            this.f25150d = str;
            this.f25151e = str2;
            this.f25152f = rechargeActivity;
            this.f25153g = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Auth auth) {
            ApplicationC5437b.f23061h.m15532n(this.f25150d);
            ApplicationC5437b.f23061h.m15533m(this.f25151e);
            ApplicationC5437b applicationC5437b = ApplicationC5437b.f23061h;
            String str = null;
            String user_id = auth == null ? null : auth.getUser_id();
            if (auth != null) {
                str = auth.getToken();
            }
            applicationC5437b.m15531o(new Auth(user_id, str));
            this.f25152f.m5519f1(this.f25153g);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$f */
    /* loaded from: classes.dex */
    public static final class C6433f extends AbstractC5583c<PayResult> {
        C6433f() {
            super(RechargeActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(PayResult payResult) {
            C5477j.m8328O(RechargeActivity.this, payResult == null ? null : payResult.getUrl());
        }
    }

    /* renamed from: b1 */
    private final void m5523b1(String str) {
        C5594i.m7839b().m7868s0().m2583k(C1493w.m21634f(this)).mo2505d(new C6428a(str));
    }

    /* renamed from: c1 */
    private final void m5522c1() {
        ((TextView) findViewById(R$id.tv_right)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m5521d1(RechargeActivity.this, view);
            }
        });
        C5594i.m7839b().m7901h().m2583k(C1493w.m21634f(this)).mo2505d(new C6429b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d1 */
    public static final void m5521d1(RechargeActivity rechargeActivity, View view) {
        C7603l.m1980e(rechargeActivity, "this$0");
        C5477j.m8327P(rechargeActivity);
    }

    /* renamed from: e1 */
    private final void m5520e1() {
        C5594i.m7839b().m7861w().m2583k(C1493w.m21634f(this)).mo2505d(new C6430c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f1 */
    public final void m5519f1(String str) {
        C5594i.m7839b().m7891k0().m2583k(C1493w.m21634f(this)).mo2505d(new C6431d(str));
    }

    /* renamed from: g1 */
    private final void m5518g1() {
        ((ImageView) findViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m5517h1(RechargeActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_service)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m5516i1(RechargeActivity.this, view);
            }
        });
        ((Button) findViewById(R$id.btn_recharge)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m5515j1(RechargeActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_wallet_money)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m5514k1(RechargeActivity.this, view);
            }
        });
        m5505t1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h1 */
    public static final void m5517h1(RechargeActivity rechargeActivity, View view) {
        C7603l.m1980e(rechargeActivity, "this$0");
        rechargeActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i1 */
    public static final void m5516i1(RechargeActivity rechargeActivity, View view) {
        C7603l.m1980e(rechargeActivity, "this$0");
        C5477j.m8291v(rechargeActivity, rechargeActivity.f25143z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j1 */
    public static final void m5515j1(RechargeActivity rechargeActivity, View view) {
        C7603l.m1980e(rechargeActivity, "this$0");
        String m5488Q = ((RechargeMoneyFragment) rechargeActivity.f25140w.get(rechargeActivity.f25141x)).m5488Q();
        if (TextUtils.isEmpty(m5488Q)) {
            C1467b0.m21713e(rechargeActivity, rechargeActivity.getString(R.string.pls_select_amount));
        } else if (ApplicationC5437b.f23061h.m15534l()) {
            rechargeActivity.m5523b1(m5488Q);
        } else {
            rechargeActivity.m5506s1(rechargeActivity.f25142y, m5488Q);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k1 */
    public static final void m5514k1(RechargeActivity rechargeActivity, View view) {
        C7603l.m1980e(rechargeActivity, "this$0");
        rechargeActivity.m5520e1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r1 */
    public final void m5507r1(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m15411t("账号为空", new Object[0]);
        } else if (TextUtils.isEmpty(str2)) {
            ToastUtils.m15411t("密码为空", new Object[0]);
        } else {
            C5594i.m7839b().m7930W(str, str2).m2583k(C1493w.m21634f(this)).mo2505d(new C6432e(str2, str, this, str3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s1 */
    public final void m5506s1(String str, String str2) {
        C5594i.m7839b().m7900h0(str, str2).m2583k(C1493w.m21634f(this)).mo2505d(new C6433f());
    }

    /* renamed from: t1 */
    private final void m5505t1() {
        int i = R$id.rv_recharge_type;
        ((RecyclerView) findViewById(i)).setLayoutManager(new LinearLayoutManager(this));
        this.f25138u = new RechargePayAdapter(R.layout.item_recharge_pay);
        ((RecyclerView) findViewById(i)).setAdapter(this.f25138u);
        RechargePayAdapter rechargePayAdapter = this.f25138u;
        C7603l.m1982c(rechargePayAdapter);
        rechargePayAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.vip.h
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                RechargeActivity.m5504u1(RechargeActivity.this, baseQuickAdapter, view, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u1 */
    public static final void m5504u1(RechargeActivity rechargeActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(rechargeActivity, "this$0");
        RechargePayAdapter rechargePayAdapter = rechargeActivity.f25138u;
        C7603l.m1982c(rechargePayAdapter);
        int itemCount = rechargePayAdapter.getItemCount();
        if (itemCount > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                RechargePayAdapter rechargePayAdapter2 = rechargeActivity.f25138u;
                C7603l.m1982c(rechargePayAdapter2);
                rechargePayAdapter2.getData().get(i2).setChecked(i2 == i);
                if (i3 >= itemCount) {
                    break;
                }
                i2 = i3;
            }
        }
        rechargeActivity.m5503v1(i);
        rechargeActivity.f25141x = i;
        RechargePayAdapter rechargePayAdapter3 = rechargeActivity.f25138u;
        C7603l.m1982c(rechargePayAdapter3);
        RechargeListData item = rechargePayAdapter3.getItem(i);
        C7603l.m1982c(item);
        rechargeActivity.f25142y = item.getId();
        baseQuickAdapter.notifyDataSetChanged();
        rechargeActivity.m5502w1(rechargeActivity.f25140w.get(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v1 */
    public final void m5503v1(int i) {
        Button button;
        int i2;
        RechargePayAdapter rechargePayAdapter = this.f25138u;
        C7603l.m1982c(rechargePayAdapter);
        RechargeListData item = rechargePayAdapter.getItem(i);
        C7603l.m1982c(item);
        if (item.getType() == 2) {
            button = (Button) findViewById(R$id.btn_recharge);
            C7603l.m1982c(button);
            i2 = 8;
        } else {
            button = (Button) findViewById(R$id.btn_recharge);
            C7603l.m1982c(button);
            i2 = 0;
        }
        button.setVisibility(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w1 */
    public final void m5502w1(Fragment fragment) {
        if (this.f25139v == fragment) {
            return;
        }
        AbstractC0579r m25198i = m25370m0().m25198i();
        C7603l.m1981d(m25198i, "supportFragmentManager.beginTransaction()");
        Fragment fragment2 = this.f25139v;
        if (fragment2 != null) {
            C7603l.m1982c(fragment2);
            m25198i.mo25086o(fragment2);
        }
        if (fragment.isAdded()) {
            m25198i.mo25080u(fragment);
        } else {
            m25198i.m25098c(R.id.fl_content, fragment, fragment.getClass().getSimpleName());
        }
        m25198i.mo25093h();
        this.f25139v = fragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_recharge);
        m15552L0(findViewById(R.id.toolbar));
        m5518g1();
        m5520e1();
        m5522c1();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C5686w.f23558a.m7614a(this);
    }
}
