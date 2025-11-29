package com.one.cucumber.p292ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.IncomeEvent;
import com.one.cucumber.entity.event.IncomePwdEvent;
import com.one.cucumber.entity.main.AmountBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p292ui.income.OrderDetailsActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10724x;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.main.IncomeActivity */
/* loaded from: classes3.dex */
public class IncomeActivity extends BaseActivity {

    /* renamed from: a */
    private Gloading.Holder f32412a;

    /* renamed from: b */
    private TextView f32413b;

    /* renamed from: c */
    private TextView f32414c;

    /* renamed from: d */
    private AmountBean f32415d;

    /* renamed from: e */
    private UserInfoBean f32416e;

    /* renamed from: f */
    private TextView f32417f;

    /* renamed from: g */
    private TextView f32418g;

    /* renamed from: h */
    private TextView f32419h;

    /* renamed from: i */
    private TextView f32420i;

    /* renamed from: j */
    private TextView f32421j;

    /* renamed from: k */
    private TextView f32422k;

    /* renamed from: l */
    private TextView f32423l;

    /* renamed from: m */
    private TextView f32424m;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32416e = C10633an.m36595a().m36558l();
        if (this.f32416e == null) {
            finish();
        }
        this.f32412a = Gloading.inject(this).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$IncomeActivity$V8EUndCRCF8XDMzK2t83-w1iKW4
            @Override // java.lang.Runnable
            public final void run() {
                IncomeActivity.this.m39467c();
            }
        });
        m39467c();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_income;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        TextView textView = (TextView) findViewById(C8607R.C8610id.tv_title);
        TextView textView2 = (TextView) findViewById(C8607R.C8610id.tv_feature);
        textView.setText(C8607R.string.txt_withdraw_total);
        textView.setVisibility(0);
        textView2.setVisibility(0);
        textView2.setText(C8607R.string.txt_withdraw_order);
        this.f32413b = (TextView) findViewById(C8607R.C8610id.tv_coin);
        this.f32414c = (TextView) findViewById(C8607R.C8610id.tv_money);
        this.f32417f = (TextView) findViewById(C8607R.C8610id.tv_alipay);
        this.f32418g = (TextView) findViewById(C8607R.C8610id.tv_pwd);
        this.f32424m = (TextView) findViewById(C8607R.C8610id.tv_game_balance);
        this.f32419h = (TextView) findViewById(C8607R.C8610id.tv_top_up);
        this.f32420i = (TextView) findViewById(C8607R.C8610id.tv_everybody);
        this.f32421j = (TextView) findViewById(C8607R.C8610id.tv_live);
        this.f32422k = (TextView) findViewById(C8607R.C8610id.tv_up);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.ll_feedback, C8607R.C8610id.ll_bank, C8607R.C8610id.ll_pwd, C8607R.C8610id.tv_withdraw, C8607R.C8610id.tv_feature, C8607R.C8610id.tv_top_up_withdraw, C8607R.C8610id.tv_everybody_withdraw, C8607R.C8610id.tv_live_withdraw, C8607R.C8610id.tv_top_up_withdraw, C8607R.C8610id.tv_up_withdraw, C8607R.C8610id.tv_game_balance_withdraw);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.ll_feedback) {
            startActivity(new Intent(this, IncomeFeedbackActivity.class));
        } else if (id == C8607R.C8610id.ll_bank) {
            startActivity(new Intent(this, BindBankActivity.class));
        } else if (id == C8607R.C8610id.ll_pwd) {
            startActivity(new Intent(this, IncomePwdActivity.class));
        } else if (id == C8607R.C8610id.tv_feature) {
            startActivity(new Intent(this, OrderDetailsActivity.class));
        } else if (id == C8607R.C8610id.tv_top_up_withdraw) {
            Bundle bundle = new Bundle();
            bundle.putInt("type", 2);
            Intent intent = new Intent(this, WithDrawActivity.class);
            intent.putExtras(bundle);
            startActivity(intent);
        } else if (id == C8607R.C8610id.tv_everybody_withdraw) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("type", 3);
            Intent intent2 = new Intent(this, WithDrawActivity.class);
            intent2.putExtras(bundle2);
            startActivity(intent2);
        } else if (id == C8607R.C8610id.tv_live_withdraw) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("type", 1);
            Intent intent3 = new Intent(this, WithDrawActivity.class);
            intent3.putExtras(bundle3);
            startActivity(intent3);
        } else if (id == C8607R.C8610id.tv_up_withdraw) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt("type", 4);
            Intent intent4 = new Intent(this, WithDrawActivity.class);
            intent4.putExtras(bundle4);
            startActivity(intent4);
        } else if (id == C8607R.C8610id.tv_game_balance_withdraw) {
            Bundle bundle5 = new Bundle();
            bundle5.putInt("type", 5);
            Intent intent5 = new Intent(this, WithDrawActivity.class);
            intent5.putExtras(bundle5);
            startActivity(intent5);
        }
    }

    public void onEventMainThread(IncomeEvent incomeEvent) {
        this.f32415d = incomeEvent.mAmountBean;
        m39469b();
    }

    public void onEventMainThread(IncomePwdEvent incomePwdEvent) {
        this.f32415d.setHasPass(true);
        this.f32418g.setText(getResources().getString(C8607R.string.txt_set_income_pwd_modify));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39467c() {
        this.f32412a.showLoading();
        C9314l.m40425a(this.mContext, C8915i.f29327dk, new TypeToken<HttpResult<ArrayList<AmountBean>>>() { // from class: com.one.cucumber.ui.main.IncomeActivity.2
        }.getType(), (Map<String, Object>) null, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<AmountBean>>() { // from class: com.one.cucumber.ui.main.IncomeActivity.1
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<AmountBean>> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<AmountBean>> httpResult) {
                IncomeActivity.this.f32412a.showLoadSuccess();
                if (httpResult.data != null && httpResult.data.size() != 0) {
                    IncomeActivity.this.f32415d = httpResult.data.get(0);
                    IncomeActivity.this.m39469b();
                }
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                IncomeActivity.this.f32412a.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39469b() {
        AmountBean amountBean = this.f32415d;
        if (amountBean != null) {
            this.f32414c.setText(C10724x.m35995b(amountBean.getTotalBalance() / 100.0f));
            this.f32419h.setText(C10724x.m35995b(this.f32415d.getRechargeBalance() / 100.0f));
            this.f32420i.setText(C10724x.m35995b(this.f32415d.getPopBalance() / 100.0f));
            this.f32421j.setText(C10724x.m35995b(this.f32415d.getAnchorBalance() / 100.0f));
            this.f32422k.setText(C10724x.m35995b(this.f32415d.getUperBalance() / 100.0f));
            this.f32424m.setText(C10724x.m35995b(this.f32415d.getGameBalance() / 100.0f));
            if (this.f32415d.isHasPass()) {
                this.f32418g.setText(getResources().getString(C8607R.string.txt_set_income_pwd_modify));
            } else {
                this.f32418g.setText(getResources().getString(C8607R.string.txt_set_income_pwd));
            }
        }
    }
}
