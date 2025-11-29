package com.one.cucumber.p292ui.income;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.p019v4.widget.NestedScrollView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CashWithdrawRecordDetailBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.utils.C10724x;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.income.CashWithdrawalDetailActivity */
/* loaded from: classes4.dex */
public class CashWithdrawalDetailActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f31801a = "RECORD_ID";

    /* renamed from: b */
    public static final String f31802b = "RECORD_FROM";

    /* renamed from: x */
    private static final int f31803x = 1;

    /* renamed from: A */
    private NestedScrollView f31804A;

    /* renamed from: B */
    private TextView f31805B;

    /* renamed from: C */
    private boolean f31806C;

    /* renamed from: c */
    private ImageView f31807c;

    /* renamed from: d */
    private ImageView f31808d;

    /* renamed from: e */
    private ImageView f31809e;

    /* renamed from: f */
    private ImageView f31810f;

    /* renamed from: g */
    private TextView f31811g;

    /* renamed from: h */
    private TextView f31812h;

    /* renamed from: i */
    private TextView f31813i;

    /* renamed from: j */
    private TextView f31814j;

    /* renamed from: k */
    private TextView f31815k;

    /* renamed from: l */
    private TextView f31816l;

    /* renamed from: m */
    private TextView f31817m;

    /* renamed from: n */
    private ImageView f31818n;

    /* renamed from: o */
    private TextView f31819o;

    /* renamed from: p */
    private TextView f31820p;

    /* renamed from: q */
    private TextView f31821q;

    /* renamed from: r */
    private TextView f31822r;

    /* renamed from: s */
    private TextView f31823s;

    /* renamed from: t */
    private TextView f31824t;

    /* renamed from: u */
    private TextView f31825u;

    /* renamed from: v */
    private TextView f31826v;

    /* renamed from: w */
    private TextView f31827w;

    /* renamed from: y */
    private Gloading.Holder f31828y;

    /* renamed from: z */
    private int f31829z;

    /* renamed from: a */
    public static void m39873a(Context context, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("RECORD_ID", i);
        bundle.putBoolean(f31802b, true);
        Intent intent = new Intent();
        intent.setClass(context, CashWithdrawalDetailActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m39872a(Context context, int i, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putInt("RECORD_ID", i);
        bundle.putBoolean(f31802b, z);
        Intent intent = new Intent();
        intent.setClass(context, CashWithdrawalDetailActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        this.f31829z = extras.getInt("RECORD_ID");
        this.f31806C = extras.getBoolean(f31802b);
        setStatusBarFullScreen();
        m39874a(this.f31829z);
        this.f31828y = Gloading.getDefault().wrap(this.f31804A).withRetry(new Runnable() { // from class: com.one.cucumber.ui.income.CashWithdrawalDetailActivity.1
            @Override // java.lang.Runnable
            public void run() {
                CashWithdrawalDetailActivity cashWithdrawalDetailActivity = CashWithdrawalDetailActivity.this;
                cashWithdrawalDetailActivity.m39874a(cashWithdrawalDetailActivity.f31829z);
            }
        });
        this.f31828y.showLoading();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_cash_withdrawal_detail;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.img_back);
        addClickListener(C8607R.C8610id.tv_complete);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31805B = (TextView) findViewById(C8607R.C8610id.tv_complete);
        this.f31804A = (NestedScrollView) findViewById(C8607R.C8610id.easy_common);
        this.f31807c = (ImageView) findViewById(C8607R.C8610id.img_income_steps1);
        this.f31808d = (ImageView) findViewById(C8607R.C8610id.img_income_steps2);
        this.f31809e = (ImageView) findViewById(C8607R.C8610id.img_income_steps3);
        this.f31810f = (ImageView) findViewById(C8607R.C8610id.img_income_steps4);
        this.f31811g = (TextView) findViewById(C8607R.C8610id.tv_income_steps1);
        this.f31812h = (TextView) findViewById(C8607R.C8610id.tv_income_steps2);
        this.f31813i = (TextView) findViewById(C8607R.C8610id.tv_income_steps3);
        this.f31814j = (TextView) findViewById(C8607R.C8610id.tv_income_tip1);
        this.f31815k = (TextView) findViewById(C8607R.C8610id.tv_income_tip2);
        this.f31816l = (TextView) findViewById(C8607R.C8610id.tv_income_tip3);
        this.f31817m = (TextView) findViewById(C8607R.C8610id.tv_income_tip4);
        this.f31819o = (TextView) findViewById(C8607R.C8610id.tv_pro_income_time);
        this.f31820p = (TextView) findViewById(C8607R.C8610id.tv_type_content);
        this.f31821q = (TextView) findViewById(C8607R.C8610id.tv_income_time_content);
        this.f31822r = (TextView) findViewById(C8607R.C8610id.tv_order_number_content);
        this.f31823s = (TextView) findViewById(C8607R.C8610id.tv_account_content);
        this.f31824t = (TextView) findViewById(C8607R.C8610id.tv_service_charge_content);
        this.f31825u = (TextView) findViewById(C8607R.C8610id.tv_income);
        this.f31826v = (TextView) findViewById(C8607R.C8610id.tv_withdraw_account);
        this.f31827w = (TextView) findViewById(C8607R.C8610id.tv_amount_account_payable_content);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.img_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_complete) {
            finish();
        }
    }

    /* renamed from: b */
    private void m39868b(int i) {
        if (i == -3 || i == -2) {
            this.f31808d.setBackground(getResources().getDrawable(C8607R.C8609drawable.success_limit));
            this.f31812h.setBackgroundColor(getResources().getColor(C8607R.color.color_56D978));
            this.f31809e.setBackground(getResources().getDrawable(C8607R.C8609drawable.success_limit));
            this.f31810f.setBackground(getResources().getDrawable(C8607R.C8609drawable.fail_limit));
            this.f31819o.setVisibility(0);
            this.f31814j.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31815k.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31816l.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31817m.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31817m.setText(getResources().getString(C8607R.string.cash_withdrawal_failure));
        } else if (i == -1) {
            this.f31808d.setBackground(getResources().getDrawable(C8607R.C8609drawable.fail_limit));
            this.f31814j.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31815k.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31815k.setText(getResources().getString(C8607R.string.order_approval_failed));
        } else if (i == 1) {
            this.f31808d.setBackground(getResources().getDrawable(C8607R.C8609drawable.success_limit));
            this.f31814j.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31815k.setTextColor(getResources().getColor(C8607R.color.title));
            if (i == 1) {
                this.f31815k.setText(getResources().getString(C8607R.string.order_under_review));
            }
        } else if (i == 2) {
            this.f31808d.setBackground(getResources().getDrawable(C8607R.C8609drawable.success_limit));
            this.f31814j.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31815k.setTextColor(getResources().getColor(C8607R.color.title));
            if (i == 1) {
                this.f31815k.setText(getResources().getString(C8607R.string.order_approval_passed));
            }
        } else if (i == 3) {
            this.f31808d.setBackground(getResources().getDrawable(C8607R.C8609drawable.success_limit));
            this.f31812h.setBackgroundColor(getResources().getColor(C8607R.color.color_56D978));
            this.f31809e.setBackground(getResources().getDrawable(C8607R.C8609drawable.success_limit));
            this.f31819o.setVisibility(0);
            this.f31814j.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31815k.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31816l.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31817m.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31816l.setText(getResources().getString(C8607R.string.payment_processing));
        } else if (i == 4) {
            this.f31808d.setBackground(getResources().getDrawable(C8607R.C8609drawable.success_limit));
            this.f31812h.setBackgroundColor(getResources().getColor(C8607R.color.color_56D978));
            this.f31809e.setBackground(getResources().getDrawable(C8607R.C8609drawable.success_limit));
            this.f31813i.setBackgroundColor(getResources().getColor(C8607R.color.color_56D978));
            this.f31810f.setBackground(getResources().getDrawable(C8607R.C8609drawable.success_limit));
            this.f31819o.setVisibility(0);
            this.f31814j.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31815k.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31816l.setTextColor(getResources().getColor(C8607R.color.title));
            this.f31817m.setTextColor(getResources().getColor(C8607R.color.title));
        }
    }

    /* renamed from: a */
    private void m39871a(CashWithdrawRecordDetailBean cashWithdrawRecordDetailBean) {
        this.f31821q.setText(cashWithdrawRecordDetailBean.getCreateTime());
        this.f31822r.setText(cashWithdrawRecordDetailBean.getOrderId());
        this.f31823s.setText(cashWithdrawRecordDetailBean.getWithdrawAccount());
        this.f31824t.setText(C10724x.m35998a(Double.valueOf(cashWithdrawRecordDetailBean.getFee())));
        TextView textView = this.f31825u;
        textView.setText(C10724x.m35998a(Double.valueOf(cashWithdrawRecordDetailBean.getOrderMoney())) + "");
        this.f31826v.setText(cashWithdrawRecordDetailBean.getWithdrawType());
        TextView textView2 = this.f31827w;
        textView2.setText(C10724x.m35998a(Double.valueOf(cashWithdrawRecordDetailBean.getRealOrderMoney())) + "");
        if (!TextUtils.isEmpty(cashWithdrawRecordDetailBean.getPredictDate())) {
            this.f31819o.setText(cashWithdrawRecordDetailBean.getPredictDate());
            this.f31819o.setVisibility(0);
        }
    }

    /* renamed from: a */
    public void m39874a(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29274ck);
        cucumberParams.addParameter("id", Integer.valueOf(i));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<CashWithdrawRecordDetailBean>>() { // from class: com.one.cucumber.ui.income.CashWithdrawalDetailActivity.2
        }.getType()));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            m39869a((ArrayList) baseModel.obj);
        }
    }

    /* renamed from: a */
    public void m39869a(ArrayList<CashWithdrawRecordDetailBean> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            this.f31828y.showEmpty();
            return;
        }
        this.f31828y.showLoadSuccess();
        m39871a(arrayList.get(0));
        if (this.f31806C) {
            this.f31805B.setVisibility(0);
            this.f31811g.setBackground(getResources().getDrawable(C8607R.color.color_EEEEEE));
            this.f31815k.setText(getResources().getString(C8607R.string.order_under_review));
            return;
        }
        m39868b(arrayList.get(0).getWithdrawStatus());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
