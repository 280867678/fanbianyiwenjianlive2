package com.one.cucumber.p292ui.income;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.p019v4.widget.NestedScrollView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.IncomeRecordDetailBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.income.IncomeRecordDetailActivity */
/* loaded from: classes4.dex */
public class IncomeRecordDetailActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f31847a = "RECORD_ID";

    /* renamed from: j */
    private static final int f31848j = 1;

    /* renamed from: b */
    private ImageView f31849b;

    /* renamed from: c */
    private TextView f31850c;

    /* renamed from: d */
    private TextView f31851d;

    /* renamed from: e */
    private TextView f31852e;

    /* renamed from: f */
    private TextView f31853f;

    /* renamed from: g */
    private TextView f31854g;

    /* renamed from: h */
    private TextView f31855h;

    /* renamed from: i */
    private Gloading.Holder f31856i;

    /* renamed from: k */
    private int f31857k;

    /* renamed from: l */
    private NestedScrollView f31858l;

    /* renamed from: a */
    public static void m39858a(Context context, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("RECORD_ID", i);
        Intent intent = new Intent();
        intent.setClass(context, IncomeRecordDetailActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f31857k = getIntent().getExtras().getInt("RECORD_ID");
        m39859a(this.f31857k);
        this.f31856i = Gloading.getDefault().wrap(this.f31858l).withRetry(new Runnable() { // from class: com.one.cucumber.ui.income.IncomeRecordDetailActivity.1
            @Override // java.lang.Runnable
            public void run() {
                IncomeRecordDetailActivity incomeRecordDetailActivity = IncomeRecordDetailActivity.this;
                incomeRecordDetailActivity.m39859a(incomeRecordDetailActivity.f31857k);
            }
        });
        this.f31856i.showLoading();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_income_record_detail;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.img_back);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31858l = (NestedScrollView) findViewById(C8607R.C8610id.easy_common);
        this.f31849b = (ImageView) findViewById(C8607R.C8610id.img_back);
        this.f31850c = (TextView) findViewById(C8607R.C8610id.tv_type_content);
        this.f31851d = (TextView) findViewById(C8607R.C8610id.tv_income_time_content);
        this.f31852e = (TextView) findViewById(C8607R.C8610id.tv_order_number_content);
        this.f31853f = (TextView) findViewById(C8607R.C8610id.tv_coin_balance_content);
        this.f31855h = (TextView) findViewById(C8607R.C8610id.tv_coin);
        this.f31854g = (TextView) findViewById(C8607R.C8610id.tv_income_title);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.img_back) {
            finish();
        }
    }

    /* renamed from: a */
    private void m39857a(IncomeRecordDetailBean incomeRecordDetailBean) {
        this.f31854g.setText(incomeRecordDetailBean.getTitle());
        this.f31850c.setText(incomeRecordDetailBean.getContent());
        this.f31851d.setText(incomeRecordDetailBean.getCreateTime());
        this.f31852e.setText(incomeRecordDetailBean.getOrderNo());
        TextView textView = this.f31853f;
        textView.setText(incomeRecordDetailBean.getUserCoin() + "");
        this.f31855h.setText(incomeRecordDetailBean.getHgCoin());
    }

    /* renamed from: a */
    public void m39859a(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29275cl);
        cucumberParams.addParameter("id", Integer.valueOf(i));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<IncomeRecordDetailBean>>() { // from class: com.one.cucumber.ui.income.IncomeRecordDetailActivity.2
        }.getType()));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            m39855a((ArrayList) baseModel.obj);
        }
    }

    /* renamed from: a */
    public void m39855a(ArrayList<IncomeRecordDetailBean> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            this.f31856i.showEmpty();
            return;
        }
        this.f31856i.showLoadSuccess();
        m39857a(arrayList.get(0));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
