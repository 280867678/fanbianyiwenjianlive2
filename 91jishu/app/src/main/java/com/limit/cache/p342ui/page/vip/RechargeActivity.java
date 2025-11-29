package com.limit.cache.p342ui.page.vip;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0579r;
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
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.RechargePayAdapter;
import com.limit.cache.bean.PayResult;
import com.limit.cache.bean.RechargeData;
import com.limit.cache.bean.RechargeListData;
import com.limit.cache.bean.login.AutoRegisterEntity;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5543r;
import com.limit.cache.p342ui.page.login.C5782e;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1474s;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p424c0.C7122p;
import p421f.p435x.p437c.C7261l;

@Route(path = "/app/RechargeActivity")
/* renamed from: com.limit.cache.ui.page.vip.RechargeActivity */
/* loaded from: classes.dex */
public final class RechargeActivity extends BaseActivity {

    /* renamed from: u */
    private RechargePayAdapter f24393u;

    /* renamed from: v */
    private Fragment f24394v;

    /* renamed from: w */
    private final List<Fragment> f24395w = new ArrayList();

    /* renamed from: x */
    private int f24396x;

    /* renamed from: y */
    private String f24397y;

    /* renamed from: z */
    private String f24398z;

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$a */
    /* loaded from: classes.dex */
    public static final class C6088a extends AbstractC5471c<AutoRegisterEntity> {

        /* renamed from: e */
        final /* synthetic */ String f24400e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6088a(String str) {
            super(RechargeActivity.this, true);
            this.f24400e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(AutoRegisterEntity autoRegisterEntity) {
            if (autoRegisterEntity == null) {
                ToastUtils.m14501s("注册失败！", new Object[0]);
                return;
            }
            ApplicationC5344b.f22811h.m14596m(autoRegisterEntity.getAccount());
            ApplicationC5344b.f22811h.m14595n(autoRegisterEntity.getPassword());
            RechargeActivity.this.m5376h1(autoRegisterEntity.getAccount(), autoRegisterEntity.getPassword(), this.f24400e);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$b */
    /* loaded from: classes.dex */
    public static final class C6089b extends AbstractC5471c<RechargeData> {
        C6089b() {
            super(RechargeActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo5349h(RechargeData rechargeData) {
            TextView textView;
            boolean m2132z;
            boolean z;
            Boolean bool = null;
            RechargeActivity.this.f24398z = rechargeData == null ? null : rechargeData.getPayqq();
            int i = 8;
            if (TextUtils.isEmpty(RechargeActivity.this.f24398z)) {
                TextView textView2 = (TextView) RechargeActivity.this.findViewById(R$id.tv_qq);
                C7261l.m1865c(textView2);
                textView2.setVisibility(8);
                textView = (TextView) RechargeActivity.this.findViewById(R$id.tv_qq_copy);
                C7261l.m1865c(textView);
            } else {
                TextView textView3 = (TextView) RechargeActivity.this.findViewById(R$id.tv_qq);
                C7261l.m1865c(textView3);
                textView3.setVisibility(0);
                textView = (TextView) RechargeActivity.this.findViewById(R$id.tv_qq_copy);
                C7261l.m1865c(textView);
                String str = RechargeActivity.this.f24398z;
                if (str != null) {
                    m2132z = C7122p.m2132z(str, "http", false, 2, null);
                    if (!m2132z) {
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
            C7261l.m1865c(textView4);
            textView4.setText(RechargeActivity.this.f24398z);
            List<RechargeListData> list = rechargeData == null ? null : rechargeData.getList();
            if (list != null) {
                bool = Boolean.valueOf(!list.isEmpty());
            }
            C7261l.m1865c(bool);
            if (bool.booleanValue()) {
                list.get(0).setChecked(true);
                RechargePayAdapter rechargePayAdapter = RechargeActivity.this.f24393u;
                C7261l.m1865c(rechargePayAdapter);
                rechargePayAdapter.setNewData(list);
                for (RechargeListData rechargeListData : list) {
                    String component1 = rechargeListData.component1();
                    rechargeListData.component4();
                    rechargeListData.component5();
                    RechargeActivity.this.f24395w.add(RechargeMoneyFragment.f24414c.m5350a(component1));
                }
                RechargeActivity.this.f24397y = list.get(0).getId();
                RechargeActivity rechargeActivity = RechargeActivity.this;
                rechargeActivity.m5371m1((Fragment) rechargeActivity.f24395w.get(0));
                RechargeActivity.this.m5372l1(0);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$c */
    /* loaded from: classes.dex */
    public static final class C6090c extends AbstractC5471c<PayAmountEntity> {
        C6090c() {
            super(RechargeActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(PayAmountEntity payAmountEntity) {
            if (payAmountEntity != null) {
                ((TextView) RechargeActivity.this.findViewById(R$id.tv_activity_wallet_km_money)).setText(C1474s.m20632c(Double.valueOf(payAmountEntity.getAmount())));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$d */
    /* loaded from: classes.dex */
    public static final class C6091d extends AbstractC5471c<UserInfo> {

        /* renamed from: e */
        final /* synthetic */ String f24404e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6091d(String str) {
            super(RechargeActivity.this, true);
            this.f24404e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(UserInfo userInfo) {
            C5782e.f23785a.m6296a(userInfo, RechargeActivity.this);
            C7786c.m177c().m168l(new UpdateUserLocalDataEvent());
            C5377i.m7507g(RechargeActivity.this);
            RechargeActivity rechargeActivity = RechargeActivity.this;
            rechargeActivity.m5375i1(rechargeActivity.f24397y, this.f24404e);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$e */
    /* loaded from: classes.dex */
    public static final class C6092e extends AbstractC5471c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f24405d;

        /* renamed from: e */
        final /* synthetic */ String f24406e;

        /* renamed from: f */
        final /* synthetic */ RechargeActivity f24407f;

        /* renamed from: g */
        final /* synthetic */ String f24408g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6092e(String str, String str2, RechargeActivity rechargeActivity, String str3) {
            super(rechargeActivity, true);
            this.f24405d = str;
            this.f24406e = str2;
            this.f24407f = rechargeActivity;
            this.f24408g = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Auth auth) {
            ApplicationC5344b.f22811h.m14595n(this.f24405d);
            ApplicationC5344b.f22811h.m14596m(this.f24406e);
            ApplicationC5344b applicationC5344b = ApplicationC5344b.f22811h;
            String str = null;
            String user_id = auth == null ? null : auth.getUser_id();
            if (auth != null) {
                str = auth.getToken();
            }
            applicationC5344b.m14594o(new Auth(user_id, str));
            this.f24407f.m5388V0(this.f24408g);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeActivity$f */
    /* loaded from: classes.dex */
    public static final class C6093f extends AbstractC5471c<PayResult> {
        C6093f() {
            super(RechargeActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(PayResult payResult) {
            C5377i.m7529I(RechargeActivity.this, payResult == null ? null : payResult.getUrl());
        }
    }

    /* renamed from: R0 */
    private final void m5392R0(String str) {
        C5482i.m7101b().m7160d0().m2454k(C1477v.m20621f(this)).mo2376d(new C6088a(str));
    }

    /* renamed from: S0 */
    private final void m5391S0() {
        TextView m14611z0 = m14611z0();
        m14611z0.setText("交易记录");
        m14611z0.setVisibility(0);
        m14611z0.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m5390T0(RechargeActivity.this, view);
            }
        });
        C5482i.m7101b().m7153h().m2454k(C1477v.m20621f(this)).mo2376d(new C6089b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m5390T0(RechargeActivity rechargeActivity, View view) {
        C7261l.m1863e(rechargeActivity, "this$0");
        C5377i.m7528J(rechargeActivity);
    }

    /* renamed from: U0 */
    private final void m5389U0() {
        C5482i.m7101b().m7129t().m2454k(C1477v.m20621f(this)).mo2376d(new C6090c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public final void m5388V0(String str) {
        C5482i.m7101b().m7171W().m2454k(C1477v.m20621f(this)).mo2376d(new C6091d(str));
    }

    /* renamed from: W0 */
    private final void m5387W0() {
        ((TextView) findViewById(R$id.tv_qq_copy)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m5386X0(RechargeActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_qq)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m5385Y0(RechargeActivity.this, view);
            }
        });
        ((Button) findViewById(R$id.btn_recharge)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m5384Z0(RechargeActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_activity_wallet_km_money)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.m5383a1(RechargeActivity.this, view);
            }
        });
        m5374j1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m5386X0(RechargeActivity rechargeActivity, View view) {
        C7261l.m1863e(rechargeActivity, "this$0");
        C1482y.m20596b(rechargeActivity.f24398z, rechargeActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public static final void m5385Y0(RechargeActivity rechargeActivity, View view) {
        C7261l.m1863e(rechargeActivity, "this$0");
        C5377i.m7496r(rechargeActivity, rechargeActivity.f24398z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public static final void m5384Z0(RechargeActivity rechargeActivity, View view) {
        C7261l.m1863e(rechargeActivity, "this$0");
        String m5357M = ((RechargeMoneyFragment) rechargeActivity.f24395w.get(rechargeActivity.f24396x)).m5357M();
        if (TextUtils.isEmpty(m5357M)) {
            C1483z.m20581e(rechargeActivity, rechargeActivity.getString(R.string.pls_select_amount));
        } else if (ApplicationC5344b.f22811h.m14597l()) {
            rechargeActivity.m5392R0(m5357M);
        } else {
            rechargeActivity.m5375i1(rechargeActivity.f24397y, m5357M);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public static final void m5383a1(RechargeActivity rechargeActivity, View view) {
        C7261l.m1863e(rechargeActivity, "this$0");
        rechargeActivity.m5389U0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h1 */
    public final void m5376h1(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m14501s("账号为空", new Object[0]);
        } else if (TextUtils.isEmpty(str2)) {
            ToastUtils.m14501s("密码为空", new Object[0]);
        } else {
            C5482i.m7101b().m7189M(str, str2).m2454k(C1477v.m20621f(this)).mo2376d(new C6092e(str2, str, this, str3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i1 */
    public final void m5375i1(String str, String str2) {
        C5482i.m7101b().m7173U(str, str2).m2454k(C1477v.m20621f(this)).mo2376d(new C6093f());
    }

    /* renamed from: j1 */
    private final void m5374j1() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        int i = R$id.rv_recharge_type;
        ((RecyclerView) findViewById(i)).setLayoutManager(gridLayoutManager);
        this.f24393u = new RechargePayAdapter(R.layout.item_recharge_pay);
        ((RecyclerView) findViewById(i)).setAdapter(this.f24393u);
        RechargePayAdapter rechargePayAdapter = this.f24393u;
        C7261l.m1865c(rechargePayAdapter);
        rechargePayAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.vip.g
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                RechargeActivity.m5373k1(RechargeActivity.this, baseQuickAdapter, view, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k1 */
    public static final void m5373k1(RechargeActivity rechargeActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(rechargeActivity, "this$0");
        RechargePayAdapter rechargePayAdapter = rechargeActivity.f24393u;
        C7261l.m1865c(rechargePayAdapter);
        int itemCount = rechargePayAdapter.getItemCount();
        if (itemCount > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                RechargePayAdapter rechargePayAdapter2 = rechargeActivity.f24393u;
                C7261l.m1865c(rechargePayAdapter2);
                rechargePayAdapter2.getData().get(i2).setChecked(i2 == i);
                if (i3 >= itemCount) {
                    break;
                }
                i2 = i3;
            }
        }
        rechargeActivity.m5372l1(i);
        rechargeActivity.f24396x = i;
        RechargePayAdapter rechargePayAdapter3 = rechargeActivity.f24393u;
        C7261l.m1865c(rechargePayAdapter3);
        RechargeListData item = rechargePayAdapter3.getItem(i);
        C7261l.m1865c(item);
        rechargeActivity.f24397y = item.getId();
        baseQuickAdapter.notifyDataSetChanged();
        rechargeActivity.m5371m1(rechargeActivity.f24395w.get(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l1 */
    public final void m5372l1(int i) {
        TextView textView;
        int i2;
        RechargePayAdapter rechargePayAdapter = this.f24393u;
        C7261l.m1865c(rechargePayAdapter);
        RechargeListData item = rechargePayAdapter.getItem(i);
        C7261l.m1865c(item);
        if (item.getType() == 2) {
            LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_recharge);
            C7261l.m1865c(linearLayout);
            linearLayout.setVisibility(8);
            Button button = (Button) findViewById(R$id.btn_recharge);
            C7261l.m1865c(button);
            button.setVisibility(8);
            textView = (TextView) findViewById(R$id.tv_recharge_title);
            C7261l.m1865c(textView);
            i2 = R.string.contact_type;
        } else {
            LinearLayout linearLayout2 = (LinearLayout) findViewById(R$id.ll_recharge);
            C7261l.m1865c(linearLayout2);
            linearLayout2.setVisibility(0);
            Button button2 = (Button) findViewById(R$id.btn_recharge);
            C7261l.m1865c(button2);
            button2.setVisibility(0);
            textView = (TextView) findViewById(R$id.tv_recharge_title);
            C7261l.m1865c(textView);
            i2 = R.string.recharge_amount;
        }
        textView.setText(getString(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m1 */
    public final void m5371m1(Fragment fragment) {
        if (this.f24394v == fragment) {
            return;
        }
        AbstractC0579r m24163i = m24335c0().m24163i();
        C7261l.m1864d(m24163i, "supportFragmentManager.beginTransaction()");
        Fragment fragment2 = this.f24394v;
        if (fragment2 != null) {
            C7261l.m1865c(fragment2);
            m24163i.mo24051o(fragment2);
        }
        if (fragment.isAdded()) {
            m24163i.mo24045u(fragment);
        } else {
            m24163i.m24063c(R.id.fl_content, fragment, fragment.getClass().getSimpleName());
        }
        m24163i.mo24058h();
        this.f24394v = fragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_recharge);
        m14616B0(findViewById(R.id.toolbar));
        m14612F0("充值中心");
        m5387W0();
        m5389U0();
        m5391S0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C5543r.f23213a.m6959a(this);
    }
}
