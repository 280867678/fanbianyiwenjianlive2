package com.slzhibo.library.p018ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.p018ui.activity.mylive.MyAccountActivity;
import com.slzhibo.library.p018ui.activity.noble.NobilityOpenRecordActivity;
import com.slzhibo.library.p018ui.view.dialog.NobilityGoldUseDescDialog;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import p067e.p304t.p305a.p316h.p327e.MyAccountPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IMyAccountView;
import p067e.p304t.p305a.p432i.LogEventUtils;
import p067e.p304t.p305a.p432i.RxViewUtils;

/* renamed from: com.slzhibo.library.ui.activity.mylive.MyAccountActivity */
/* loaded from: classes2.dex */
public class MyAccountActivity extends BaseActivity<MyAccountPresenter> implements IMyAccountView {

    /* renamed from: n */
    public TextView f5333n;

    /* renamed from: o */
    public TextView f5334o;

    /* renamed from: p */
    public TextView f5335p;

    /* renamed from: q */
    public TextView f5336q;

    /* renamed from: r */
    public boolean f5337r = false;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyAccountActivity$a */
    /* loaded from: classes2.dex */
    public class C2144a implements RxViewUtils.AbstractC6055c {
        public C2144a() {
        }

        @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
        /* renamed from: a */
        public void mo1118a(Object obj) {
            MyAccountActivity.this.m18410a(NobilityOpenRecordActivity.class);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyAccountActivity$b */
    /* loaded from: classes2.dex */
    public class C2145b implements RxViewUtils.AbstractC6055c {
        public C2145b() {
        }

        @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
        /* renamed from: a */
        public void mo1118a(Object obj) {
            Intent intent = new Intent(MyAccountActivity.this.f4601c, IncomeRecordActivity.class);
            intent.putExtra(ConstantUtils.IS_AUTH, MyAccountActivity.this.f5337r);
            MyAccountActivity.this.startActivity(intent);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyAccountActivity$c */
    /* loaded from: classes2.dex */
    public class C2146c implements RxViewUtils.AbstractC6055c {
        public C2146c() {
        }

        @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
        /* renamed from: a */
        public void mo1118a(Object obj) {
            AppUtils.onRechargeListener(MyAccountActivity.this.f4601c);
            LogEventUtils.m1158d(MyAccountActivity.this.getString(R$string.fq_my_account_recharge_entrance));
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyAccountActivity$d */
    /* loaded from: classes2.dex */
    public class C2147d implements RxViewUtils.AbstractC6055c {
        public C2147d() {
        }

        @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
        /* renamed from: a */
        public void mo1118a(Object obj) {
            NobilityGoldUseDescDialog.m15299a("typeGold").show(MyAccountActivity.this.getSupportFragmentManager());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_my_account;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.h1
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                MyAccountActivity.this.m17453h0();
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_nobility_open), 500, new C2144a());
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_income_record), 500, new C2145b());
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_recharge), 500, new C2146c());
        RxViewUtils.m1121a().m1120a(findViewById(R$id.iv_help), 500, new C2147d());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyAccountView
    /* renamed from: b */
    public void mo3154b() {
    }

    /* renamed from: h0 */
    public /* synthetic */ void m17453h0() {
        ((MyAccountPresenter) this.f4602d).m3875a(this.f4604f);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5337r = getIntent().getBooleanExtra(ConstantUtils.IS_AUTH, false);
        this.f5333n = (TextView) findViewById(R$id.tv_gold);
        this.f5334o = (TextView) findViewById(R$id.tv_gold_general);
        this.f5335p = (TextView) findViewById(R$id.tv_gold_nobility);
        this.f5336q = (TextView) findViewById(R$id.tv_frozen);
        m18401d(getString(R$string.fq_my_account));
        ((MyAccountPresenter) this.f4602d).m3875a(this.f4604f);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof UpdateBalanceEvent) {
            ((MyAccountPresenter) this.f4602d).m3875a(this.f4604f);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyAccountView
    /* renamed from: a */
    public void mo3155a(MyAccountEntity myAccountEntity) {
        this.f5336q.setVisibility(myAccountEntity.isFrozen() ? 0 : 4);
        this.f5333n.setText(AppUtils.formatDisplayPrice(myAccountEntity.getAccountBalance(), true));
        this.f5334o.setText(Html.fromHtml(getString(R$string.fq_my_account_virtual_currency_general, new Object[]{AppUtils.formatDisplayPrice(myAccountEntity.price, true)})));
        this.f5335p.setText(Html.fromHtml(getString(R$string.fq_my_account_virtual_currency_nobility, new Object[]{AppUtils.formatDisplayPrice(myAccountEntity.nobilityPrice, true)})));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public MyAccountPresenter mo17085z() {
        return new MyAccountPresenter(this.f4601c, this);
    }
}
