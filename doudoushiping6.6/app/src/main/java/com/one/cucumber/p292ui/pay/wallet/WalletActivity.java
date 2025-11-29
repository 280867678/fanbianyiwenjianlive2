package com.one.cucumber.p292ui.pay.wallet;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.ListFragmentPagerAdapter;
import com.one.cucumber.base.BaseCommonActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.main.SlidingTabLayout;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.main.IncomeActivity;
import com.one.cucumber.p292ui.mine.UserManagerActivity;
import com.one.cucumber.p292ui.pay.core.C10001a;
import com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10064a;
import com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10065b;
import com.one.cucumber.p292ui.pay.wallet.tab.BaseWalletFragment;
import com.one.cucumber.p292ui.pay.wallet.tab.WalletRechargeFragment;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.vip.UserConsumptionRecordActivity;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10724x;
import com.umeng.socialize.net.dplus.C16398a;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.pay.wallet.WalletActivity */
/* loaded from: classes3.dex */
public class WalletActivity extends BaseCommonActivity implements ViewPager.OnPageChangeListener, View.OnClickListener, AbstractC10065b {

    /* renamed from: a */
    private static final String f33785a = "tab";

    /* renamed from: b */
    private CircleImageView f33786b;

    /* renamed from: c */
    private TextView f33787c;

    /* renamed from: d */
    private TextView f33788d;

    /* renamed from: e */
    private TextView f33789e;

    /* renamed from: f */
    private TextView f33790f;

    /* renamed from: g */
    private TextView f33791g;

    /* renamed from: h */
    private TextView f33792h;

    /* renamed from: i */
    private TextView f33793i;

    /* renamed from: j */
    private TextView f33794j;

    /* renamed from: k */
    private ViewPager f33795k;

    /* renamed from: l */
    private Button f33796l;

    /* renamed from: m */
    private LottieAnimationView f33797m;

    /* renamed from: p */
    private AbstractC10064a f33800p;

    /* renamed from: r */
    private boolean f33802r;

    /* renamed from: s */
    private boolean f33803s;

    /* renamed from: u */
    private ListFragmentPagerAdapter<BaseWalletFragment> f33805u;

    /* renamed from: n */
    private boolean f33798n = true;

    /* renamed from: o */
    private int f33799o = -1;

    /* renamed from: q */
    private AmountBalanceBean f33801q = null;

    /* renamed from: t */
    private int f33804t = 0;

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    /* renamed from: a */
    public static void m38330a(Context context) {
        Intent intent = new Intent(context, WalletActivity.class);
        intent.addFlags(C16398a.f51297ad);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m38329a(Context context, int i) {
        Intent intent = new Intent(context, WalletActivity.class);
        intent.putExtra(f33785a, i);
        intent.addFlags(C16398a.f51297ad);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected int mo38011a() {
        return C8607R.C8611layout.activity_wallet;
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected void mo38006a(@AbstractC0209ag Bundle bundle) {
        super.mo38006a(bundle);
        m41517m();
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: b */
    protected void mo38003b() {
        this.f33786b = (CircleImageView) findViewById(C8607R.C8610id.iv_avatar);
        this.f33787c = (TextView) findViewById(C8607R.C8610id.tv_nickname);
        this.f33788d = (TextView) findViewById(C8607R.C8610id.tv_tips);
        this.f33789e = (TextView) findViewById(C8607R.C8610id.tv_balance);
        this.f33790f = (TextView) findViewById(C8607R.C8610id.tv_account_balance);
        this.f33791g = (TextView) findViewById(C8607R.C8610id.tv_game_balance);
        this.f33792h = (TextView) findViewById(C8607R.C8610id.tv_promotion_commission);
        this.f33793i = (TextView) findViewById(C8607R.C8610id.tv_live_revenue);
        this.f33794j = (TextView) findViewById(C8607R.C8610id.tv_up_revenue);
        this.f33795k = (ViewPager) findViewById(C8607R.C8610id.view_pager);
        this.f33796l = (Button) findViewById(C8607R.C8610id.btn_action);
        this.f33797m = (LottieAnimationView) findViewById(C8607R.C8610id.lottie_refresh_balance);
        ArrayList arrayList = new ArrayList();
        arrayList.add(WalletRechargeFragment.m38243e(0));
        arrayList.add(WalletRechargeFragment.m38243e(1));
        this.f33805u = new ListFragmentPagerAdapter<>(getSupportFragmentManager());
        this.f33805u.m41858b(arrayList);
        this.f33795k.setAdapter(this.f33805u);
        this.f33795k.setOffscreenPageLimit(this.f33805u.getCount());
        ((SlidingTabLayout) findViewById(C8607R.C8610id.tab_layout)).setViewPager(this.f33795k, getResources().getStringArray(C8607R.array.wallet_tab_title));
        m38319c(getIntent().getIntExtra(f33785a, 0));
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: c */
    protected void mo38320c() {
        m41529a(C8607R.C8610id.btn_back, C8607R.C8610id.btn_detailed, C8607R.C8610id.btn_withdraw, C8607R.C8610id.cl_user_info, C8607R.C8610id.btn_action);
        this.f33795k.addOnPageChangeListener(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m38310r();
        C10001a.m38465a().m38449c();
    }

    /* renamed from: c */
    private void m38319c(int i) {
        if (this.f33799o != i) {
            if (this.f33795k.getCurrentItem() != i) {
                this.f33795k.setCurrentItem(i);
            }
            this.f33799o = i;
            this.f33800p = this.f33805u.getItem(i);
            AbstractC10064a aVar = this.f33800p;
            if (aVar != null) {
                aVar.mo38292y_();
            }
        }
    }

    /* renamed from: r */
    private void m38310r() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || l.getUserCls() != 2) {
            this.f33786b.setImageBitmap(null);
            this.f33788d.setText(C8607R.string.sync_balance_information_after_login);
            this.f33787c.setText(C8607R.string.immediate_login);
            this.f33789e.setText("");
            this.f33790f.setText("");
            this.f33791g.setText("");
            this.f33792h.setText("");
            this.f33793i.setText("");
            this.f33794j.setText("");
            return;
        }
        this.f33788d.setText(C8607R.string.wallet_tips_label);
        this.f33787c.setText(C10633an.m36595a().m36578b(l));
        C8930b.m41342a(this.f33786b, l.getIcon());
        m38309s();
        m38308t();
    }

    /* renamed from: s */
    private void m38309s() {
        if (this.f33789e.isEnabled()) {
            if (this.f33798n) {
                this.f33797m.setVisibility(0);
            }
            this.f33789e.setEnabled(false);
            C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.ui.pay.wallet.WalletActivity.1
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                    if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                        WalletActivity.this.f33801q = baseModel2.dataList.get(0);
                        WalletActivity.this.f33789e.setText(C10724x.m35990c(WalletActivity.this.f33801q.getTotalBalance()));
                        WalletActivity.this.f33790f.setText(C10724x.m35990c(WalletActivity.this.f33801q.getRechangeBalance()));
                        WalletActivity.this.f33791g.setText(C10724x.m35990c(WalletActivity.this.f33801q.getGameBalance()));
                        WalletActivity.this.f33792h.setText(C10724x.m35990c(WalletActivity.this.f33801q.getPopBalance()));
                        WalletActivity.this.f33793i.setText(C10724x.m35990c(WalletActivity.this.f33801q.getAnchorBalance()));
                        WalletActivity.this.f33794j.setText(C10724x.m35990c(WalletActivity.this.f33801q.getUperBalance()));
                        if (WalletActivity.this.f33800p != null) {
                            WalletActivity.this.f33800p.mo38289a(WalletActivity.this.f33801q);
                        }
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<AmountBalanceBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    if (WalletActivity.this.f33798n) {
                        WalletActivity.this.m41531a(baseModel2.msg, C8607R.string.get_balance_info_failed);
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    WalletActivity.this.f33789e.setEnabled(true);
                    if (WalletActivity.this.f33798n) {
                        WalletActivity.this.f33798n = false;
                        WalletActivity.this.f33797m.setVisibility(8);
                    }
                }
            });
        }
    }

    /* renamed from: t */
    private void m38308t() {
        if (this.f33804t <= 0) {
            this.f33804t = 2;
            C10001a.m38465a().m38464a(2, new C10001a.AbstractC10013b() { // from class: com.one.cucumber.ui.pay.wallet.-$$Lambda$WalletActivity$a6mmZ69Mp7QpjDRgcaeIgbN6ktQ
                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10013b
                public final void onResult(boolean z) {
                    WalletActivity.this.m38321b(z);
                }
            });
            C10001a.m38465a().m38464a(3, new C10001a.AbstractC10013b() { // from class: com.one.cucumber.ui.pay.wallet.-$$Lambda$WalletActivity$UTzPV02SYbHup6tmcsXIY9b8XZg
                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10013b
                public final void onResult(boolean z) {
                    WalletActivity.this.m38323a(z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m38321b(boolean z) {
        this.f33802r = z;
        m38307u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38323a(boolean z) {
        this.f33803s = z;
        m38307u();
    }

    /* renamed from: u */
    private void m38307u() {
        AbstractC10064a aVar;
        int i = this.f33804t - 1;
        this.f33804t = i;
        if (i == 0 && (aVar = this.f33800p) != null) {
            aVar.mo38224z_();
        }
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected void mo38328a(View view) {
        AbstractC10064a aVar;
        int id = view.getId();
        if (id == C8607R.C8610id.btn_back) {
            finish();
        } else if (C10537c.m36867b(this)) {
            if (id == C8607R.C8610id.btn_detailed) {
                C8932e.m41311a("我的", C9025c.C9102z.C9116n.f30192a, "充值记录");
                UserConsumptionRecordActivity.m36812a(this, 0);
            } else if (id == C8607R.C8610id.btn_withdraw) {
                startActivity(new Intent(this, IncomeActivity.class));
            } else if (id == C8607R.C8610id.cl_user_info) {
                startActivity(new Intent(this, UserManagerActivity.class));
            } else if (id == C8607R.C8610id.btn_action && (aVar = this.f33800p) != null) {
                aVar.mo38260A_();
            }
        }
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        m38319c(i);
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10065b
    /* renamed from: a */
    public void mo38301a(int i, boolean z) {
        this.f33796l.setEnabled(z);
        this.f33796l.setText(i);
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10065b
    /* renamed from: n */
    public void mo38300n() {
        this.f33798n = true;
        m38309s();
        m38308t();
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10065b
    /* renamed from: o */
    public boolean mo38299o() {
        return this.f33802r;
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10065b
    /* renamed from: p */
    public boolean mo38298p() {
        return this.f33803s;
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10065b
    @AbstractC0209ag
    /* renamed from: q */
    public AmountBalanceBean mo38297q() {
        return this.f33801q;
    }
}
