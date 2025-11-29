package com.one.cucumber.p292ui.pay.wallet.tab;

import android.graphics.Rect;
import android.os.Build;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.GameExchangeAdapter2;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.GameExchangeListBean;
import com.one.cucumber.entity.GameTransferResultBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p277b.DialogC8835a;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.one.cucumber.ui.pay.wallet.tab.WalletGameExchangeFragment */
/* loaded from: classes4.dex */
public class WalletGameExchangeFragment extends BaseWalletFragment {

    /* renamed from: a */
    private static final int f33814a = 1;

    /* renamed from: b */
    private static final int f33815b = 2;

    /* renamed from: c */
    private LottieAnimationView f33816c;

    /* renamed from: d */
    private TextView f33817d;

    /* renamed from: e */
    private TextView f33818e;

    /* renamed from: f */
    private TextView f33819f;

    /* renamed from: g */
    private EditText f33820g;

    /* renamed from: h */
    private TextView f33821h;

    /* renamed from: i */
    private GameExchangeAdapter2 f33822i = new GameExchangeAdapter2();

    /* renamed from: j */
    private int f33823j = -1;

    /* renamed from: k */
    private int f33824k = 0;

    /* renamed from: l */
    private int f33825l = 0;

    /* renamed from: m */
    private int f33826m = 0;

    /* renamed from: n */
    private AtomicInteger f33827n = new AtomicInteger(0);

    /* renamed from: o */
    private boolean f33828o = false;

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_wallet_tab_game_exchange;
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.tab.BaseWalletFragment
    /* renamed from: r */
    protected int mo38233r() {
        return C8607R.string.exchange_now;
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.tab.BaseWalletFragment
    /* renamed from: s */
    protected boolean mo38232s() {
        return !this.f33822i.m40611d() && this.f33826m > 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        this.f33817d = (TextView) m41497c(C8607R.C8610id.tv_message);
        this.f33818e = (TextView) m41497c(C8607R.C8610id.tv_exchange_from);
        this.f33819f = (TextView) m41497c(C8607R.C8610id.tv_exchange_to);
        this.f33820g = (EditText) m41497c(C8607R.C8610id.et_amount);
        this.f33821h = (TextView) m41497c(C8607R.C8610id.tv_account_amount);
        this.f33816c = (LottieAnimationView) m41497c(C8607R.C8610id.lottie_loading);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f33820g.setNestedScrollingEnabled(false);
        }
        RecyclerView recyclerView = (RecyclerView) m41497c(C8607R.C8610id.recycler_game);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletGameExchangeFragment.1

            /* renamed from: b */
            private final int f33830b;

            {
                this.f33830b = WalletGameExchangeFragment.this.getResources().getDimensionPixelOffset(C8607R.dimen.dp_5);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                int i = this.f33830b;
                rect.set(i, i, i, i);
            }
        });
        recyclerView.setAdapter(this.f33822i);
        m38274e(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    public void mo37948h() {
        m41505a(C8607R.C8610id.btn_recycle, C8607R.C8610id.btn_switch_exchange, C8607R.C8610id.btn_exchange_all);
        this.f33822i.setOnItemClickListener(new ListRecyclerAdapter.AbstractC9262b() { // from class: com.one.cucumber.ui.pay.wallet.tab.-$$Lambda$WalletGameExchangeFragment$VCBX7tfyFiw084HQF1PHHNJvIhA
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9262b
            public final void onItemClick(View view, int i, ListRecyclerAdapter listRecyclerAdapter) {
                WalletGameExchangeFragment.this.m38290a(view, i, listRecyclerAdapter);
            }
        });
        this.f33820g.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletGameExchangeFragment.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String obj = editable.toString();
                if (obj.startsWith("0")) {
                    editable.delete(0, 1);
                    return;
                }
                try {
                    WalletGameExchangeFragment.this.f33826m = Integer.parseInt(obj) * 100;
                } catch (Exception unused) {
                    WalletGameExchangeFragment.this.f33826m = 0;
                }
                WalletGameExchangeFragment.this.m38267u();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38290a(View view, int i, ListRecyclerAdapter listRecyclerAdapter) {
        this.f33822i.m41873a(i);
        m38266v();
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.tab.BaseWalletFragment, com.one.cucumber.base.BaseLazyFragment
    /* renamed from: k */
    public void mo37947k() {
        super.mo37947k();
        m38280b(false);
        m38265w();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37953b(View view) {
        if (C10537c.m36867b(getContext())) {
            if (this.f33822i.m40611d()) {
                m38280b(false);
                return;
            }
            int id = view.getId();
            if (id == C8607R.C8610id.btn_recycle) {
                m38263y();
            } else if (id == C8607R.C8610id.btn_switch_exchange) {
                if (this.f33823j == 1) {
                    m38274e(2);
                } else {
                    m38274e(1);
                }
            } else if (id != C8607R.C8610id.btn_exchange_all) {
            } else {
                if (!this.f33820g.isEnabled()) {
                    m41509a(this.f33820g.getHint().toString());
                    return;
                }
                this.f33826m = Integer.MAX_VALUE;
                m38267u();
            }
        }
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10064a
    /* renamed from: A_ */
    public void mo38260A_() {
        m38264x();
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.tab.BaseWalletFragment, com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10064a
    /* renamed from: a */
    public void mo38289a(AmountBalanceBean amountBalanceBean) {
        super.mo38289a(amountBalanceBean);
        this.f33825l = amountBalanceBean.getGameBalance();
        if (this.f33823j == 1) {
            m38268t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38280b(boolean z) {
        if (z || (this.f33822i.m40611d() && this.f33816c.getVisibility() != 0)) {
            m38276c(true);
            C8940b.m41306a(C8915i.f29312dV, GameExchangeListBean.class).m41253a(new RequestCallback<GameExchangeListBean>() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletGameExchangeFragment.3
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<GameExchangeListBean> baseModel2, boolean z2) {
                    WalletGameExchangeFragment.this.f33822i.mo40618a((Collection<GameExchangeListBean>) baseModel2.dataList);
                    if (WalletGameExchangeFragment.this.f33822i.m40611d()) {
                        WalletGameExchangeFragment.this.f33817d.setText(C8607R.string.no_game_for_exchange);
                    }
                    WalletGameExchangeFragment.this.m38266v();
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<GameExchangeListBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    if (WalletGameExchangeFragment.this.f33822i.m40611d()) {
                        WalletGameExchangeFragment.this.f33817d.setText(TextUtils.isEmpty(baseModel2.msg) ? WalletGameExchangeFragment.this.getString(C8607R.string.get_game_list_failed) : baseModel2.msg);
                    } else {
                        WalletGameExchangeFragment.this.m41508a(baseModel2.msg, C8607R.string.get_game_list_failed);
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    WalletGameExchangeFragment.this.m38276c(false);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m38276c(boolean z) {
        if (z) {
            this.f33817d.setText("");
            this.f33816c.setVisibility(0);
            return;
        }
        this.f33816c.setVisibility(8);
    }

    /* renamed from: e */
    private void m38274e(int i) {
        if (this.f33823j != i) {
            this.f33823j = i;
            m38268t();
            this.f33820g.setText("");
        }
    }

    /* renamed from: t */
    private void m38268t() {
        if (this.f33823j == 1) {
            this.f33818e.setText(C8607R.string.game_balance);
            this.f33819f.setText(C8607R.string.game_coin);
            if (this.f33825l > 0) {
                this.f33820g.setEnabled(true);
                this.f33820g.requestFocus();
                this.f33820g.setHint(C8607R.string.game_balance_to_coin);
            } else {
                this.f33820g.setEnabled(false);
                this.f33820g.setHint(C8607R.string.game_balance_not_enough);
            }
        } else {
            this.f33819f.setText(C8607R.string.game_balance);
            this.f33818e.setText(C8607R.string.game_coin);
            this.f33820g.setHint(C8607R.string.game_coin_to_balance);
            if (this.f33824k > 0) {
                this.f33820g.setEnabled(true);
                this.f33820g.requestFocus();
                this.f33820g.setHint(C8607R.string.game_balance_to_coin);
            } else {
                this.f33820g.setEnabled(false);
                this.f33820g.setHint(C8607R.string.game_balance_not_enough);
            }
        }
        m38267u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m38267u() {
        if (this.f33823j == 1) {
            int i = this.f33826m;
            int i2 = this.f33825l;
            if (i > i2) {
                String valueOf = String.valueOf(i2 / 100);
                this.f33820g.setText(valueOf);
                this.f33820g.setSelection(valueOf.length());
            } else {
                this.f33821h.setText(getString(C8607R.string.f_account_coin, String.valueOf(this.f33826m / 100)));
            }
        } else {
            int i3 = this.f33826m;
            int i4 = this.f33824k;
            if (i3 > i4) {
                String valueOf2 = String.valueOf(i4 / 100);
                this.f33820g.setText(valueOf2);
                this.f33820g.setSelection(valueOf2.length());
            } else {
                this.f33821h.setText(getString(C8607R.string.f_account_balance, String.valueOf(this.f33826m / 100)));
            }
        }
        mo38292y_();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m38266v() {
        if (this.f33822i.m40611d()) {
            this.f33824k = 0;
        } else {
            this.f33824k = this.f33822i.m41874a().getBalance();
        }
        if (this.f33823j == 2) {
            m38268t();
        }
    }

    /* renamed from: w */
    private void m38265w() {
        AmountBalanceBean q = m38293q();
        if (q != null) {
            this.f33825l = q.getGameBalance();
            if (this.f33823j == 1) {
                m38268t();
            }
        }
    }

    /* renamed from: x */
    private void m38264x() {
        String str;
        if (!this.f33822i.m40611d()) {
            if (this.f33826m == 0) {
                m41494d(C8607R.string.exchange_amount_cant_be_zero);
                return;
            }
            GameExchangeListBean a = this.f33822i.m41874a();
            if (this.f33823j == 1) {
                str = getString(C8607R.string.f_game_exchange_confirm1, String.valueOf(this.f33826m / 100), a.getGameName());
            } else {
                str = getString(C8607R.string.f_game_exchange_confirm2, a.getGameName(), String.valueOf(this.f33826m / 100));
            }
            m41515a(new DialogC8835a(getContext()).m41574a(C8607R.string.warm_tips).m41564b(Html.fromHtml(str)).m41560c(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletGameExchangeFragment.4
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    WalletGameExchangeFragment.this.m38291A();
                }
            }));
        }
    }

    /* renamed from: y */
    private void m38263y() {
        if (!this.f33822i.m40611d()) {
            int i = 0;
            for (GameExchangeListBean gameExchangeListBean : this.f33822i.m40612c()) {
                i += gameExchangeListBean.getBalance();
            }
            if (i <= 0) {
                m41494d(C8607R.string.no_game_coins_can_exchange);
            } else {
                m41515a(new DialogC8835a(getContext()).m41574a(C8607R.string.warm_tips).m41568b(C8607R.string.recycle_all_game_coins_tips).m41561c(C8607R.string.recycle_now, new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletGameExchangeFragment.5
                    @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                    public void onSafeClick(View view) {
                        WalletGameExchangeFragment.this.m38262z();
                    }
                }));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public void m38262z() {
        this.f33822i.m41873a(0);
        this.f33828o = false;
        this.f33827n.set(0);
        this.f33820g.setText("");
        m41516a(C8607R.string.recycling);
        for (GameExchangeListBean gameExchangeListBean : this.f33822i.m40612c()) {
            if (gameExchangeListBean.getBalance() > 0) {
                C8940b.m41302c(C8915i.f29311dU, GameTransferResultBean.class).m41250a("gameCorp", Integer.valueOf(gameExchangeListBean.getGameCorp())).m41250a("exchange", (Object) 2).m41250a("amount", Integer.valueOf(gameExchangeListBean.getBalance())).m41253a(new RequestCallback<GameTransferResultBean>() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletGameExchangeFragment.6
                    @Override // com.one.cucumber.net.net2.RequestCallback
                    public void onSuccess(BaseModel2<GameTransferResultBean> baseModel2, boolean z) {
                        WalletGameExchangeFragment.this.f33828o = true;
                    }

                    @Override // com.one.cucumber.net.net2.RequestCallback
                    public void onFinish() {
                        super.onFinish();
                        if (WalletGameExchangeFragment.this.f33827n.decrementAndGet() <= 0) {
                            WalletGameExchangeFragment.this.m41498c();
                            WalletGameExchangeFragment walletGameExchangeFragment = WalletGameExchangeFragment.this;
                            walletGameExchangeFragment.m41494d(walletGameExchangeFragment.f33828o ? C8607R.string.recycle_success : C8607R.string.recycle_failed);
                            WalletGameExchangeFragment.this.m38296n();
                            WalletGameExchangeFragment.this.m38280b(true);
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void m38291A() {
        m41516a(C8607R.string.exchanging);
        C8940b.m41302c(C8915i.f29311dU, GameTransferResultBean.class).m41250a("gameCorp", Integer.valueOf(this.f33822i.m41874a().getGameCorp())).m41250a("exchange", Integer.valueOf(this.f33823j)).m41250a("amount", Integer.valueOf(this.f33826m)).m41253a(new RequestCallback<GameTransferResultBean>() { // from class: com.one.cucumber.ui.pay.wallet.tab.WalletGameExchangeFragment.7
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameTransferResultBean> baseModel2, boolean z) {
                WalletGameExchangeFragment.this.m41494d(C8607R.string.exchange_success);
                WalletGameExchangeFragment.this.f33820g.setText("");
                WalletGameExchangeFragment.this.m38296n();
                WalletGameExchangeFragment.this.m38280b(true);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GameTransferResultBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                WalletGameExchangeFragment.this.m41508a(baseModel2.msg, C8607R.string.exchange_failed);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                WalletGameExchangeFragment.this.m41498c();
            }
        });
    }
}
