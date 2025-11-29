package com.one.cucumber.p292ui.pay.wallet.tab;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.RechargeChannelAdapter;
import com.one.cucumber.adapter.RechargePackageAdapter;
import com.one.cucumber.agent.agencyPayment.AgencyRechargeFeedbackActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CoinRechargePackageBean;
import com.one.cucumber.entity.PayRechargeStateBean;
import com.one.cucumber.entity.PayTypeBean;
import com.one.cucumber.entity.VipPackageBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p277b.DialogC8835a;
import com.one.cucumber.p277b.DialogC8839c;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.pay.core.C10001a;
import com.one.cucumber.p292ui.pay.core.C10016b;
import com.one.cucumber.p292ui.pay.core.PayChannel;
import com.one.cucumber.p292ui.pay.core.PaymentInfo;
import com.one.cucumber.p292ui.pay.wallet.DialogC10061a;
import com.one.cucumber.p292ui.pay.wallet.tab.WalletRechargeFragment;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.vip.VipChooseOrderActivity;
import com.one.cucumber.p292ui.vip.VipRcgActivity;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/* renamed from: com.one.cucumber.ui.pay.wallet.tab.WalletRechargeFragment */
/* loaded from: classes4.dex */
public class WalletRechargeFragment extends BaseWalletFragment {

    /* renamed from: a */
    public static final int f33837a = 0;

    /* renamed from: b */
    public static final int f33838b = 1;

    /* renamed from: c */
    private static final String f33839c = "WalletRecharge";

    /* renamed from: d */
    private static final int f33840d = 20;

    /* renamed from: e */
    private static final String f33841e = "type";

    /* renamed from: f */
    private LottieAnimationView f33842f;

    /* renamed from: g */
    private TextView f33843g;

    /* renamed from: h */
    private TextView f33844h;

    /* renamed from: i */
    private TextView f33845i;

    /* renamed from: j */
    private RecyclerView f33846j;

    /* renamed from: k */
    private RecyclerView f33847k;

    /* renamed from: n */
    private CoinRechargePackageBean f33850n;

    /* renamed from: q */
    private String f33853q;

    /* renamed from: r */
    private DialogC10061a f33854r;

    /* renamed from: l */
    private RechargeChannelAdapter f33848l = new RechargeChannelAdapter();

    /* renamed from: m */
    private RechargePackageAdapter f33849m = new RechargePackageAdapter();

    /* renamed from: o */
    private int f33851o = 0;

    /* renamed from: p */
    private boolean f33852p = false;

    /* renamed from: e */
    public static WalletRechargeFragment m38243e(int i) {
        WalletRechargeFragment walletRechargeFragment = new WalletRechargeFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        walletRechargeFragment.setArguments(bundle);
        return walletRechargeFragment;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    public int mo37950f() {
        return C8607R.C8611layout.fragment_wallet_tab_recharge;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37964b(@AbstractC0209ag Bundle bundle) {
        super.mo37964b(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f33851o = arguments.getInt("type", 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        this.f33842f = (LottieAnimationView) m41497c(C8607R.C8610id.lottie_loading);
        this.f33843g = (TextView) m41497c(C8607R.C8610id.tv_message);
        this.f33844h = (TextView) m41497c(C8607R.C8610id.tv_account_order_tips);
        this.f33845i = (TextView) m41497c(C8607R.C8610id.tv_game_order_tips);
        this.f33846j = (RecyclerView) m41497c(C8607R.C8610id.recycler_recharge_channel);
        this.f33847k = (RecyclerView) m41497c(C8607R.C8610id.recycler_recharge_package);
        this.f33846j.setNestedScrollingEnabled(false);
        this.f33846j.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f33846j.setAdapter(this.f33848l);
        this.f33847k.setNestedScrollingEnabled(false);
        this.f33847k.setLayoutManager(new GridLayoutManager(getContext(), 3));
        this.f33847k.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletRechargeFragment.1

            /* renamed from: b */
            private final int f33856b;

            /* renamed from: c */
            private final int f33857c;

            {
                this.f33856b = WalletRechargeFragment.this.getResources().getDimensionPixelOffset(C8607R.dimen.dp_6);
                this.f33857c = WalletRechargeFragment.this.getResources().getDimensionPixelOffset(C8607R.dimen.dp_10);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int i = this.f33856b;
                rect.left = i;
                rect.right = i;
                rect.top = this.f33857c;
            }
        });
        this.f33847k.setAdapter(this.f33849m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    public void mo37948h() {
        m41505a(C8607R.C8610id.btn_account_order, C8607R.C8610id.btn_game_order, C8607R.C8610id.btn_account_recharge_feedback, C8607R.C8610id.btn_game_recharge_feedback, C8607R.C8610id.btn_recharge_help);
        this.f33848l.setOnItemClickListener(new ListRecyclerAdapter.AbstractC9262b() { // from class: com.one.cucumber.ui.pay.wallet.tab.-$$Lambda$WalletRechargeFragment$gSy3Onxe186wxZ0ruqY7Y4hd5wQ
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9262b
            public final void onItemClick(View view, int i, ListRecyclerAdapter listRecyclerAdapter) {
                WalletRechargeFragment.this.m38252b(view, i, listRecyclerAdapter);
            }
        });
        this.f33849m.setOnItemClickListener(new ListRecyclerAdapter.AbstractC9262b() { // from class: com.one.cucumber.ui.pay.wallet.tab.-$$Lambda$WalletRechargeFragment$4kwhSJ0H7GgJuc97T3tKCA7kJQw
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9262b
            public final void onItemClick(View view, int i, ListRecyclerAdapter listRecyclerAdapter) {
                WalletRechargeFragment.this.m38259a(view, i, listRecyclerAdapter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m38252b(View view, int i, ListRecyclerAdapter listRecyclerAdapter) {
        this.f33848l.m41815a(i);
        m38229v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38259a(View view, int i, ListRecyclerAdapter listRecyclerAdapter) {
        this.f33849m.m41802a(i);
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.tab.BaseWalletFragment, com.one.cucumber.base.BaseLazyFragment
    /* renamed from: k */
    public void mo37947k() {
        super.mo37947k();
        mo38224z_();
        m38231t();
        m38227x();
    }

    @Override // com.one.cucumber.base.BaseLazyFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m38225z();
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10064a
    /* renamed from: A_ */
    public void mo38260A_() {
        C8967c.m41225a(C8987b.C8999d.C9000a.C9009e.C9010a.f29698c);
        m38228w();
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.tab.BaseWalletFragment
    /* renamed from: r */
    protected int mo38233r() {
        return C8607R.string.confirm_recharge;
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.tab.BaseWalletFragment
    /* renamed from: s */
    protected boolean mo38232s() {
        return !this.f33849m.m40611d();
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.tab.BaseWalletFragment, com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10064a
    /* renamed from: z_ */
    public void mo38224z_() {
        TextView textView = this.f33844h;
        int i = 0;
        if (textView != null) {
            textView.setVisibility(m38295o() ? 0 : 4);
        }
        TextView textView2 = this.f33845i;
        if (textView2 != null) {
            if (!m38294p()) {
                i = 4;
            }
            textView2.setVisibility(i);
        }
    }

    /* renamed from: t */
    private void m38231t() {
        if (this.f33842f.getVisibility() != 0 && this.f33850n == null) {
            m38248b(true);
            C8940b.m41306a(C8915i.f29236bz, PayTypeBean.class).m41250a("purpose", Integer.valueOf(this.f33851o == 0 ? 2 : 4)).m41253a(new RequestCallback<PayTypeBean>() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletRechargeFragment.2
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<PayTypeBean> baseModel2, boolean z) {
                    WalletRechargeFragment.this.f33848l.mo40618a((Collection<PayTypeBean>) (baseModel2 != null ? baseModel2.dataList : null));
                    if (!WalletRechargeFragment.this.f33848l.m40611d()) {
                        WalletRechargeFragment.this.m38230u();
                        return;
                    }
                    WalletRechargeFragment.this.f33843g.setText(C8607R.string.no_available_pay_channel);
                    WalletRechargeFragment.this.m38248b(false);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<PayTypeBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    WalletRechargeFragment.this.f33843g.setText(TextUtils.isEmpty(baseModel2.msg) ? WalletRechargeFragment.this.getString(C8607R.string.get_pay_channel_failed) : baseModel2.msg);
                    WalletRechargeFragment.this.m38248b(false);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m38230u() {
        C8940b.m41306a(C8915i.f29266cc, CoinRechargePackageBean.class).m41250a("type", Integer.valueOf(this.f33851o == 0 ? 1 : 2)).m41253a(new RequestCallback<CoinRechargePackageBean>() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletRechargeFragment.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CoinRechargePackageBean> baseModel2, boolean z) {
                if (baseModel2.dataList == null || baseModel2.dataList.isEmpty()) {
                    WalletRechargeFragment.this.f33843g.setText(C8607R.string.no_available_recharge_package);
                    return;
                }
                WalletRechargeFragment.this.f33850n = baseModel2.dataList.get(0);
                WalletRechargeFragment.this.f33846j.setVisibility(0);
                WalletRechargeFragment.this.f33847k.setVisibility(0);
                WalletRechargeFragment.this.m38229v();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<CoinRechargePackageBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                WalletRechargeFragment.this.f33843g.setText(TextUtils.isEmpty(baseModel2.msg) ? WalletRechargeFragment.this.getString(C8607R.string.get_recharge_package_failed) : baseModel2.msg);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                WalletRechargeFragment.this.m38248b(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38248b(boolean z) {
        if (z) {
            this.f33843g.setText("");
            this.f33842f.setVisibility(0);
            return;
        }
        this.f33842f.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m38229v() {
        PayTypeBean a = this.f33848l.m41816a();
        if (PayChannel.KFPAY.m38466is(a.getPayType())) {
            this.f33849m.mo40618a((Collection<VipPackageBean>) this.f33850n.getProxyLst());
        } else if (a.getFixed()) {
            this.f33849m.mo40618a((Collection<VipPackageBean>) a.getOnlineLst());
        } else {
            List<VipPackageBean> onlineLst = this.f33850n.getOnlineLst();
            if (onlineLst == null || onlineLst.isEmpty()) {
                this.f33849m.m40609e();
            } else {
                ArrayList arrayList = new ArrayList();
                for (VipPackageBean vipPackageBean : onlineLst) {
                    if (vipPackageBean.getOrignalPrice() >= a.getSmallestTransaction() && vipPackageBean.getOrignalPrice() <= a.getLargestTransaction()) {
                        arrayList.add(vipPackageBean);
                    }
                }
                this.f33849m.mo40618a((Collection<VipPackageBean>) arrayList);
            }
        }
        if (this.f33849m.m40611d()) {
            this.f33843g.setVisibility(0);
            this.f33843g.setText(C8607R.string.no_available_recharge_package_choose_other_channel);
        } else {
            this.f33843g.setVisibility(8);
        }
        mo38292y_();
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37953b(View view) {
        if (C10537c.m36867b(getContext())) {
            if (this.f33849m.m40611d()) {
                m38231t();
            }
            int id = view.getId();
            if (id == C8607R.C8610id.btn_account_order) {
                m38253a(m38295o(), 2);
            } else if (id == C8607R.C8610id.btn_game_order) {
                m38253a(m38294p(), 3);
            } else if (id == C8607R.C8610id.btn_account_recharge_feedback) {
                m38239g(2);
            } else if (id == C8607R.C8610id.btn_game_recharge_feedback) {
                m38239g(3);
            } else if (id == C8607R.C8610id.btn_recharge_help) {
                C8932e.m41311a("我的", C9025c.C9102z.C9116n.f30192a, "充值帮助");
                m41511a(VipRcgActivity.class);
            }
        }
    }

    /* renamed from: a */
    private void m38253a(boolean z, @C10001a.AbstractC10015d final int i) {
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(Html.fromHtml(getString(C8607R.string.f_red_tips, getString(C8607R.string.official_custom_service_order), getString(C8607R.string.you_have_incomplete_order))));
        } else {
            arrayList.add(getString(C8607R.string.official_custom_service_order));
        }
        arrayList.add(getString(C8607R.string.other_order));
        m41515a(DialogC8839c.m41552a(getContext(), arrayList, new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletRechargeFragment.4
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i2, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                if (i2 == 0) {
                    WalletRechargeFragment.this.m38241f(i);
                } else {
                    VipChooseOrderActivity.m36809a(WalletRechargeFragment.this.getContext(), false, WalletRechargeFragment.this.f33851o);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m38241f(@C10001a.AbstractC10015d int i) {
        m41503b();
        C10001a.m38465a().m38463a((Activity) Objects.requireNonNull(getActivity()), i, new C10001a.AbstractC10012a() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletRechargeFragment.5
            @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
            /* renamed from: a */
            public void mo38223a() {
                WalletRechargeFragment.this.m41498c();
            }

            @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
            /* renamed from: a */
            public void mo38222a(String str) {
                WalletRechargeFragment.this.m41498c();
                WalletRechargeFragment.this.m41509a(str);
            }
        });
    }

    /* renamed from: g */
    private void m38239g(@C10001a.AbstractC10015d final int i) {
        m41515a(DialogC8839c.m41552a(getContext(), Arrays.asList(getResources().getStringArray(C8607R.array.order_feedback_type)), new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletRechargeFragment.6
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i2, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                if (i2 == 0) {
                    C8932e.m41311a("我的", C9025c.C9102z.C9116n.f30192a, "充值反馈");
                }
                AgencyRechargeFeedbackActivity.startActivity(WalletRechargeFragment.this.getContext(), i, i2 + 1);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m38228w() {
        if (C10537c.m36867b(getContext()) || this.f33848l.m40611d() || this.f33849m.m40611d()) {
            m41516a(C8607R.string.generating_pay_order);
            new C10016b(getActivity(), new C10016b.AbstractC10021a() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletRechargeFragment.7
                @Override // com.one.cucumber.p292ui.pay.core.C10016b.AbstractC10021a
                /* renamed from: a */
                public void mo38221a(PaymentInfo paymentInfo) {
                    WalletRechargeFragment.this.m41498c();
                    WalletRechargeFragment.this.f33853q = paymentInfo.getOrderId();
                    WalletRechargeFragment.this.f33852p = true;
                }

                @Override // com.one.cucumber.p292ui.pay.core.C10016b.AbstractC10021a
                /* renamed from: a */
                public void mo38220a(PaymentInfo paymentInfo, int i, String str) {
                    WalletRechargeFragment.this.m41498c();
                    WalletRechargeFragment.this.m41509a(str);
                }
            }).m38441a(new PaymentInfo(this.f33851o == 0 ? 2 : 3, this.f33848l.m41816a(), this.f33849m.m41803a()));
        }
    }

    /* renamed from: x */
    private void m38227x() {
        if (this.f33852p) {
            this.f33852p = false;
            m41515a(new DialogC8835a(getContext()).m41574a(C8607R.string.warm_tips).m41568b(C8607R.string.confirm_payed_or_not).m41567b(C8607R.string.not_payed, (View.OnClickListener) null).m41561c(C8607R.string.had_payed, new View.OnClickListener() { // from class: com.one.cucumber.ui.pay.wallet.tab.-$$Lambda$WalletRechargeFragment$acKFqMPNaOdqfW8zu_3NI0zCgF8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletRechargeFragment.this.m38247c(view);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m38247c(View view) {
        m38226y();
    }

    /* renamed from: y */
    private void m38226y() {
        m38225z();
        this.f33854r = new DialogC10061a(getContext(), 20, new DialogC10061a.AbstractC10063a() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletRechargeFragment.8
            @Override // com.one.cucumber.p292ui.pay.wallet.DialogC10061a.AbstractC10063a
            /* renamed from: a */
            public void mo38218a(int i) {
                if (i != 20 && i % 2 == 0) {
                    WalletRechargeFragment.this.m38261A();
                }
            }

            @Override // com.one.cucumber.p292ui.pay.wallet.DialogC10061a.AbstractC10063a
            /* renamed from: a */
            public void mo38219a() {
                WalletRechargeFragment.this.m38225z();
                WalletRechargeFragment.this.m38296n();
                WalletRechargeFragment walletRechargeFragment = WalletRechargeFragment.this;
                walletRechargeFragment.m41515a(new DialogC8835a(walletRechargeFragment.getContext()).m41574a(C8607R.string.pay_handling).m41568b(C8607R.string.pay_handling_tips).m41572a((View.OnClickListener) null));
            }
        });
        m41515a(this.f33854r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public void m38225z() {
        DialogC10061a aVar = this.f33854r;
        if (aVar != null) {
            m41501b(aVar);
            this.f33854r = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void m38261A() {
        C8940b.m41304b(C8915i.f29186bB, PayRechargeStateBean.class).m41250a("orderId", this.f33853q).m41253a(new C100819());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.pay.wallet.tab.WalletRechargeFragment$9 */
    /* loaded from: classes4.dex */
    public class C100819 extends RequestCallback<PayRechargeStateBean> {
        C100819() {
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onSuccess(BaseModel2<PayRechargeStateBean> baseModel2, boolean z) {
            if (WalletRechargeFragment.this.f33854r != null && baseModel2.dataList != null && !baseModel2.dataList.isEmpty()) {
                PayRechargeStateBean payRechargeStateBean = baseModel2.dataList.get(0);
                if ("2.3".equals(payRechargeStateBean.getStateCode())) {
                    WalletRechargeFragment.this.m38225z();
                    WalletRechargeFragment.this.m38296n();
                    WalletRechargeFragment walletRechargeFragment = WalletRechargeFragment.this;
                    walletRechargeFragment.m41515a(new DialogC8835a(walletRechargeFragment.getContext()).m41574a(C8607R.string.pay_success).m41568b(WalletRechargeFragment.this.f33851o == 0 ? C8607R.string.account_recharge_success : C8607R.string.game_recharge_success).m41572a((View.OnClickListener) null));
                } else if ("2.2".equals(payRechargeStateBean.getStateCode())) {
                    WalletRechargeFragment.this.m38225z();
                    WalletRechargeFragment.this.m38296n();
                    WalletRechargeFragment walletRechargeFragment2 = WalletRechargeFragment.this;
                    walletRechargeFragment2.m41515a(new DialogC8835a(walletRechargeFragment2.getContext()).m41574a(C8607R.string.pay_failed).m41568b(C8607R.string.pay_failed_tips).m41561c(C8607R.string.repay, new View.OnClickListener() { // from class: com.one.cucumber.ui.pay.wallet.tab.-$$Lambda$WalletRechargeFragment$9$o7r-CPF-65cflQn83IZg1OOxpb4
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            WalletRechargeFragment.C100819.this.m38217a(view);
                        }
                    }));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38217a(View view) {
            WalletRechargeFragment.this.m38228w();
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onFail(BaseModel2<PayRechargeStateBean> baseModel2, Throwable th) {
            super.onFail(baseModel2, th);
        }
    }
}
