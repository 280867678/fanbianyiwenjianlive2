package com.one.cucumber.p292ui.pay.game;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.GameExchangeAdapter;
import com.one.cucumber.base.BaseCommonActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.GameExchangeListBean;
import com.one.cucumber.entity.GameTransferResultBean;
import com.one.cucumber.loading.PageStatus;
import com.one.cucumber.net.NetUtils;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.pay.game.DialogC10032a;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.vip.UserConsumptionRecordActivity;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.CommonTitleBar;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.one.cucumber.ui.pay.game.GameExchangeActivity */
/* loaded from: classes4.dex */
public class GameExchangeActivity extends BaseCommonActivity {

    /* renamed from: a */
    private SmartRefreshLayout f33689a;

    /* renamed from: b */
    private TextView f33690b;

    /* renamed from: c */
    private GameExchangeAdapter f33691c = new GameExchangeAdapter();

    /* renamed from: d */
    private int f33692d = -1;

    /* renamed from: e */
    private AtomicInteger f33693e = new AtomicInteger(0);

    /* renamed from: f */
    private boolean f33694f = false;

    /* renamed from: g */
    private boolean f33695g = false;

    /* renamed from: h */
    private DialogC10032a f33696h;

    /* renamed from: i */
    private PageStatus f33697i;

    /* renamed from: com.one.cucumber.ui.pay.game.GameExchangeActivity$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC10031a {

        /* renamed from: a */
        public static final int f33706a = 1;

        /* renamed from: b */
        public static final int f33707b = 2;
    }

    /* renamed from: a */
    public static void m38424a(Context context) {
        Intent intent = new Intent(context, GameExchangeActivity.class);
        intent.addFlags(C16398a.f51297ad);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected int mo38011a() {
        return C8607R.C8611layout.activity_game_exchange;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    public void mo38006a(@AbstractC0209ag Bundle bundle) {
        super.mo38006a(bundle);
        m41517m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: b */
    public void mo38003b() {
        super.mo38003b();
        this.f33689a = (SmartRefreshLayout) findViewById(C8607R.C8610id.refresh_layout);
        this.f33689a.mo33353f(false);
        this.f33690b = (TextView) findViewById(C8607R.C8610id.tv_balance);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8607R.C8610id.recycler_list);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.ui.pay.game.GameExchangeActivity.1

            /* renamed from: b */
            private final int f33699b;

            {
                this.f33699b = GameExchangeActivity.this.getResources().getDimensionPixelOffset(C8607R.dimen.dp_5);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                int i = this.f33699b;
                rect.set(i, i, i, i);
            }
        });
        recyclerView.setAdapter(this.f33691c);
        TextView a = CommonTitleBar.m35505a(this, C8607R.string.detailed, C8607R.color.dd_desc, C8607R.dimen.textSize_14);
        a.setId(C8607R.C8610id.btn_detailed);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(C8607R.dimen.dp_12);
        a.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        ((CommonTitleBar) findViewById(C8607R.C8610id.title_bar)).m35500d(a);
        this.f33697i = PageStatus.with(this).loadingHeight(-2).statusHeight(-2).retry(new Runnable() { // from class: com.one.cucumber.ui.pay.game.-$$Lambda$GameExchangeActivity$OL5Gn2t7OhjQBfScgXBOBPSJ-dU
            @Override // java.lang.Runnable
            public final void run() {
                GameExchangeActivity.this.m38401u();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public /* synthetic */ void m38401u() {
        this.f33697i.showLoading();
        m38405q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: c */
    public void mo38320c() {
        super.mo38320c();
        m41529a(C8607R.C8610id.btn_recharge, C8607R.C8610id.btn_recycle, C8607R.C8610id.btn_detailed);
        this.f33689a.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.pay.game.-$$Lambda$GameExchangeActivity$gS6JVIbXPY39UCPXbZCODldAalI
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                GameExchangeActivity.this.m38416a(jVar);
            }
        });
        this.f33691c.setOnChildItemClickListener(new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.ui.pay.game.GameExchangeActivity.2
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                if (C10537c.m36867b(GameExchangeActivity.this) && !GameExchangeActivity.this.m38407o()) {
                    if (view.getId() == C8607R.C8610id.btn_transfer_in) {
                        GameExchangeActivity gameExchangeActivity = GameExchangeActivity.this;
                        gameExchangeActivity.m38425a(1, gameExchangeActivity.f33691c.mo40616b(i));
                        return;
                    }
                    GameExchangeActivity gameExchangeActivity2 = GameExchangeActivity.this;
                    gameExchangeActivity2.m38425a(2, gameExchangeActivity2.f33691c.mo40616b(i));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38416a(AbstractC11536j jVar) {
        m38405q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: d */
    public void mo37999d() {
        super.mo37999d();
        this.f33697i.showLoading();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m38405q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    public void mo38328a(View view) {
        if (m41520h() && !m38407o()) {
            int id = view.getId();
            if (id == C8607R.C8610id.btn_recharge) {
                WalletActivity.m38329a((Context) this, 1);
            } else if (id == C8607R.C8610id.btn_recycle) {
                m38406p();
            } else if (id == C8607R.C8610id.btn_detailed) {
                C8932e.m41311a("我的", C9025c.C9102z.C9116n.f30192a, "充值记录");
                UserConsumptionRecordActivity.m36812a(this, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public boolean m38407o() {
        if (this.f33693e.get() > 0) {
            return true;
        }
        if (this.f33694f) {
            return false;
        }
        this.f33697i.showLoading();
        m38405q();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38425a(@AbstractC10031a int i, GameExchangeListBean gameExchangeListBean) {
        if (this.f33696h == null) {
            this.f33696h = new DialogC10032a(this, new DialogC10032a.AbstractC10038a() { // from class: com.one.cucumber.ui.pay.game.GameExchangeActivity.3
                @Override // com.one.cucumber.p292ui.pay.game.DialogC10032a.AbstractC10038a
                /* renamed from: a */
                public void mo38391a(int i2, GameExchangeListBean gameExchangeListBean2, int i3) {
                    GameExchangeActivity.this.m38426a(i2, gameExchangeListBean2.getGameCorp(), i3);
                }

                @Override // com.one.cucumber.p292ui.pay.game.DialogC10032a.AbstractC10038a
                /* renamed from: a */
                public void mo38392a() {
                    WalletActivity.m38329a((Context) GameExchangeActivity.this, 1);
                }
            });
        }
        this.f33696h.m38400a(i, this.f33692d, gameExchangeListBean);
        m41537a(this.f33696h);
    }

    /* renamed from: p */
    private void m38406p() {
        if (!m38407o()) {
            this.f33695g = false;
            List<GameExchangeListBean> c = this.f33691c.m40612c();
            this.f33693e.set(0);
            for (GameExchangeListBean gameExchangeListBean : c) {
                if (gameExchangeListBean.getBalance() >= 100) {
                    this.f33693e.incrementAndGet();
                    m38423a(gameExchangeListBean);
                }
            }
            if (this.f33693e.get() > 0) {
                m41539a(C8607R.string.recycling);
            } else {
                m41527b(C8607R.string.game_not_enough_to_recycler);
            }
        }
    }

    /* renamed from: n */
    public void m38408n() {
        if (this.f33693e.decrementAndGet() <= 0) {
            m41521g();
            if (this.f33695g) {
                m41527b(C8607R.string.recycle_success);
                m38405q();
            } else if (NetUtils.isNetConnected(this)) {
                m41527b(C8607R.string.recycle_failed);
            } else {
                m41527b(C8607R.string.network_not_work);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m38405q() {
        this.f33694f = true;
        this.f33693e.set(2);
        m38403s();
        m38402t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m38404r() {
        if (this.f33693e.decrementAndGet() <= 0) {
            this.f33689a.mo33366c();
            this.f33697i.hide();
            if (this.f33691c.m40611d() || this.f33692d < 0) {
                this.f33697i.showLoadFailed();
            }
        }
    }

    /* renamed from: s */
    private void m38403s() {
        C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.ui.pay.game.GameExchangeActivity.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                    AmountBalanceBean amountBalanceBean = baseModel2.dataList.get(0);
                    GameExchangeActivity.this.f33692d = amountBalanceBean.getGameBalance();
                    GameExchangeActivity.this.f33690b.setText(C10724x.m35990c(amountBalanceBean.getGameBalance()));
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AmountBalanceBean> baseModel2, Throwable th) {
                GameExchangeActivity.this.f33694f = false;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                GameExchangeActivity.this.m38404r();
            }
        });
    }

    /* renamed from: t */
    private void m38402t() {
        C8940b.m41306a(C8915i.f29312dV, GameExchangeListBean.class).m41253a(new RequestCallback<GameExchangeListBean>() { // from class: com.one.cucumber.ui.pay.game.GameExchangeActivity.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameExchangeListBean> baseModel2, boolean z) {
                GameExchangeActivity.this.f33691c.mo40618a((Collection) baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GameExchangeListBean> baseModel2, Throwable th) {
                GameExchangeActivity.this.f33694f = false;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                GameExchangeActivity.this.m38404r();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38426a(@AbstractC10031a int i, int i2, int i3) {
        m41539a(C8607R.string.exchanging);
        C8940b.m41302c(C8915i.f29311dU, GameTransferResultBean.class).m41250a("gameCorp", Integer.valueOf(i2)).m41250a("exchange", Integer.valueOf(i)).m41250a("amount", Integer.valueOf(i3)).m41253a(new RequestCallback<GameTransferResultBean>() { // from class: com.one.cucumber.ui.pay.game.GameExchangeActivity.6
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameTransferResultBean> baseModel2, boolean z) {
                GameExchangeActivity.this.m41531a(baseModel2.msg, C8607R.string.exchange_success);
                GameExchangeActivity.this.m38405q();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GameTransferResultBean> baseModel2, Throwable th) {
                if (NetUtils.isNetConnected(GameExchangeActivity.this)) {
                    GameExchangeActivity.this.m41531a(baseModel2.msg, C8607R.string.exchange_failed);
                } else {
                    GameExchangeActivity.this.m41527b(C8607R.string.network_not_work);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                GameExchangeActivity.this.m41521g();
            }
        });
    }

    /* renamed from: a */
    private void m38423a(GameExchangeListBean gameExchangeListBean) {
        C8940b.m41302c(C8915i.f29311dU, GameTransferResultBean.class).m41250a("gameCorp", Integer.valueOf(gameExchangeListBean.getGameCorp())).m41250a("exchange", (Object) 2).m41250a("amount", Integer.valueOf(gameExchangeListBean.getBalance())).m41253a(new RequestCallback<GameTransferResultBean>() { // from class: com.one.cucumber.ui.pay.game.GameExchangeActivity.7
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameTransferResultBean> baseModel2, boolean z) {
                GameExchangeActivity.this.f33695g = true;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                GameExchangeActivity.this.m38408n();
            }
        });
    }
}
