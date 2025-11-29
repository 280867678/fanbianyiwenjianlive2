package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.view.ViewPager;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.GameRechargeActivity;
import com.blmvl.blvl.adapter.GameHintAdapter;
import com.blmvl.blvl.bean.GameHintBean;
import com.blmvl.blvl.bean.GameProductBean;
import com.blmvl.blvl.bean.GameProductInfoBean;
import com.blmvl.blvl.fragment.GameRechargeProductFragment;
import com.comod.baselib.util.SpacesItemDecoration;
import com.comod.baselib.view.CustomTextView;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p108f.AgentBalanceInsufficientDialog;
import p067e.p103c.p104a.p108f.GameBalanceTransferDialog;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomMagicIndicatorUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p135d.ComViewPagerHelper;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ListUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.WordUtil;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class GameRechargeActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b */
    public RecyclerView f483b;

    /* renamed from: c */
    public GameHintAdapter f484c;

    /* renamed from: d */
    public FrameLayout f485d;

    /* renamed from: e */
    public TextView f486e;

    /* renamed from: f */
    public TextView f487f;

    /* renamed from: g */
    public ImageView f488g;

    /* renamed from: h */
    public CustomTextView f489h;

    /* renamed from: i */
    public ImageView f490i;

    /* renamed from: j */
    public CustomTextView f491j;

    /* renamed from: k */
    public ImageView f492k;

    /* renamed from: l */
    public CustomTextView f493l;

    /* renamed from: m */
    public ImageView f494m;

    /* renamed from: n */
    public GameProductInfoBean f495n;

    /* renamed from: o */
    public LinearLayout f496o;

    /* renamed from: com.blmvl.blvl.activity.GameRechargeActivity$a */
    /* loaded from: classes.dex */
    public class C0617a extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ boolean f497a;

        public C0617a(boolean z) {
            this.f497a = z;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            GameRechargeActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            GameRechargeActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            GameRechargeActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                GameRechargeActivity.this.f485d.setVisibility(8);
                if (!TextUtils.isEmpty(str)) {
                    GameRechargeActivity.this.f495n = (GameProductInfoBean) JSON.parseObject(str, GameProductInfoBean.class);
                    if (ObjUtil.m9224a(GameRechargeActivity.this.f495n)) {
                        GameRechargeActivity.this.m21133b(GameRechargeActivity.this.f495n);
                        if (this.f497a) {
                            GameRechargeActivity.this.m21137a(GameRechargeActivity.this.f495n);
                        }
                        GameRechargeActivity.this.m21131c(GameRechargeActivity.this.f495n);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.GameRechargeActivity$b */
    /* loaded from: classes.dex */
    public class C0618b extends ComViewPagerHelper {
        public C0618b(Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
            super(context, activity, list, list2, list3, fragmentManager);
        }

        @Override // p067e.p130f.p131a.p135d.ComViewPagerHelper
        /* renamed from: a */
        public IPagerTitleView mo9153a(Context context, int i, ViewPager viewPager, List<String> list, List<Integer> list2) {
            return CustomMagicIndicatorUtil.m9466a(context, i, list, viewPager, 16, GameRechargeActivity.this.getResources().getColor(R.color.color_333), GameRechargeActivity.this.getResources().getColor(R.color.color_1a));
        }

        @Override // p067e.p130f.p131a.p135d.ComViewPagerHelper
        /* renamed from: c */
        public IPagerIndicator mo9144c(Context context) {
            return CustomMagicIndicatorUtil.m9470a(context);
        }
    }

    /* renamed from: G */
    public final void m21144G() {
        this.f483b = (RecyclerView) findViewById(R.id.hintRecyclerView);
        this.f483b.setNestedScrollingEnabled(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f483b.setLayoutManager(linearLayoutManager);
        this.f483b.addItemDecoration(new SpacesItemDecoration(DpUtil.m9101a(this, 12)));
        this.f484c = new GameHintAdapter();
        this.f483b.setAdapter(this.f484c);
        this.f485d = (FrameLayout) findViewById(R.id.layout_loading);
        this.f486e = (TextView) findViewById(R.id.tv_hint);
        this.f487f = (TextView) findViewById(R.id.tv_recharge_record);
        this.f487f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameRechargeActivity.this.m21140a(view);
            }
        });
        this.f488g = (ImageView) findViewById(R.id.img_float_customer_service);
        this.f488g.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameRechargeActivity.this.m21136b(view);
            }
        });
        this.f489h = (CustomTextView) findViewById(R.id.tv_balance);
        this.f490i = (ImageView) findViewById(R.id.img_game_balance_transfer);
        this.f490i.setOnClickListener(this);
        this.f491j = (CustomTextView) findViewById(R.id.tv_app_balance);
        this.f492k = (ImageView) findViewById(R.id.img_app_balance_transfer);
        this.f492k.setOnClickListener(this);
        this.f493l = (CustomTextView) findViewById(R.id.tv_agent_balance);
        this.f494m = (ImageView) findViewById(R.id.img_agent_balance_transfer);
        this.f494m.setOnClickListener(this);
        this.f496o = (LinearLayout) findViewById(R.id.layout_agent_balance);
    }

    /* renamed from: N */
    public /* synthetic */ void m21143N() {
        m21129f(false);
    }

    /* renamed from: Q */
    public /* synthetic */ void m21142Q() {
        m21129f(false);
    }

    /* renamed from: R */
    public /* synthetic */ void m21141R() {
        m21129f(false);
    }

    /* renamed from: f */
    public final void m21129f(boolean z) {
        HttpUtil.m9673i(new C0617a(z));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_game_balance_transfer) {
            GameBalanceTransferDialog d0Var = new GameBalanceTransferDialog(this, "from_game_balance");
            d0Var.m9932a(new GameBalanceTransferDialog.AbstractC4126c() { // from class: e.c.a.c.u
                @Override // p067e.p103c.p104a.p108f.GameBalanceTransferDialog.AbstractC4126c
                /* renamed from: a */
                public final void mo9926a() {
                    GameRechargeActivity.this.m21143N();
                }
            });
            d0Var.show();
        } else if (view.getId() == R.id.img_app_balance_transfer) {
            GameBalanceTransferDialog d0Var2 = new GameBalanceTransferDialog(this, "from_coin_balance");
            d0Var2.m9932a(new GameBalanceTransferDialog.AbstractC4126c() { // from class: e.c.a.c.t
                @Override // p067e.p103c.p104a.p108f.GameBalanceTransferDialog.AbstractC4126c
                /* renamed from: a */
                public final void mo9926a() {
                    GameRechargeActivity.this.m21142Q();
                }
            });
            d0Var2.show();
        } else if (view.getId() == R.id.img_agent_balance_transfer && ObjUtil.m9224a(this.f495n) && !TextUtils.isEmpty(this.f495n.getInvite_money())) {
            if (Double.parseDouble(this.f495n.getInvite_money()) >= 1.0d) {
                GameBalanceTransferDialog d0Var3 = new GameBalanceTransferDialog(this, "from_agent_balance");
                d0Var3.m9932a(new GameBalanceTransferDialog.AbstractC4126c() { // from class: e.c.a.c.r
                    @Override // p067e.p103c.p104a.p108f.GameBalanceTransferDialog.AbstractC4126c
                    /* renamed from: a */
                    public final void mo9926a() {
                        GameRechargeActivity.this.m21141R();
                    }
                });
                d0Var3.show();
                return;
            }
            new AgentBalanceInsufficientDialog(this, WordUtil.m9083a(this.f495n.getPop_text(), "复制推广码、推广APP、用户充值即可获得分成收益")).show();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_game_recharge;
    }

    /* renamed from: c */
    public final void m21131c(GameProductInfoBean gameProductInfoBean) {
        if (ListUtil.m9075b(gameProductInfoBean.getQuestions())) {
            this.f486e.setVisibility(0);
            this.f483b.setVisibility(0);
            List<String> questions = gameProductInfoBean.getQuestions();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < questions.size(); i++) {
                GameHintBean gameHintBean = new GameHintBean();
                gameHintBean.setTips(questions.get(i));
                arrayList.add(gameHintBean);
            }
            this.f484c.refreshAddItems(arrayList);
            return;
        }
        this.f486e.setVisibility(8);
        this.f483b.setVisibility(8);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_recharge));
        m21144G();
        m21129f(true);
    }

    /* renamed from: b */
    public final void m21133b(GameProductInfoBean gameProductInfoBean) {
        this.f489h.setText(CustomWordUtil.m9462a(gameProductInfoBean.getBalance()));
        this.f491j.setText(CustomWordUtil.m9462a(gameProductInfoBean.getCoins()));
        if (!TextUtils.isEmpty(gameProductInfoBean.getInvite_money())) {
            this.f493l.setText(CustomWordUtil.m9462a(gameProductInfoBean.getInvite_money()));
        } else {
            this.f496o.setVisibility(8);
        }
        if (gameProductInfoBean.isGame_balance_can_trans()) {
            this.f490i.setVisibility(0);
        } else {
            this.f490i.setVisibility(8);
        }
        if (gameProductInfoBean.isApp_coins_can_trans()) {
            this.f492k.setVisibility(0);
        } else {
            this.f492k.setVisibility(8);
        }
        if (gameProductInfoBean.isApp_invite_money_can_trans()) {
            this.f494m.setVisibility(0);
        } else {
            this.f494m.setVisibility(8);
        }
        if (gameProductInfoBean.isShow_invite_money()) {
            this.f496o.setVisibility(0);
        } else {
            this.f496o.setVisibility(8);
        }
    }

    /* renamed from: a */
    public final void m21137a(GameProductInfoBean gameProductInfoBean) {
        if (ListUtil.m9075b(gameProductInfoBean.getProduct()) || ListUtil.m9075b(gameProductInfoBean.getProduct_agent())) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (ListUtil.m9075b(gameProductInfoBean.getProduct())) {
                arrayList.add(getResources().getString(R.string.str_online_recharge));
                arrayList2.add(GameRechargeProductFragment.m20454a((ArrayList) gameProductInfoBean.getProduct()));
            }
            if (ListUtil.m9075b(gameProductInfoBean.getProduct_agent())) {
                arrayList.add(getResources().getString(R.string.str_agent_recharge));
                List<GameProductBean> product_agent = gameProductInfoBean.getProduct_agent();
                for (GameProductBean gameProductBean : product_agent) {
                    gameProductBean.setType("agent");
                }
                arrayList2.add(GameRechargeProductFragment.m20454a((ArrayList) product_agent));
            }
            new C0618b(this, this, arrayList, arrayList2, null, getSupportFragmentManager());
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m21140a(View view) {
        IntentUtil.m9081a(this, GameRechargeRecordActivity.class);
    }

    /* renamed from: b */
    public /* synthetic */ void m21136b(View view) {
        HelpCenterActivity.m21108a(this);
    }
}
