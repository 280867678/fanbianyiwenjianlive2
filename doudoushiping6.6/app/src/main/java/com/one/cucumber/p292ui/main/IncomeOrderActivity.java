package com.one.cucumber.p292ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.entity.CashWithdrawRecordBean;
import com.one.cucumber.p292ui.income.CashWithdrawalListFragment;

/* renamed from: com.one.cucumber.ui.main.IncomeOrderActivity */
/* loaded from: classes4.dex */
public class IncomeOrderActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f32459a = "result_data";

    /* renamed from: b */
    private TextView f32460b;

    /* renamed from: c */
    private CashWithdrawalListFragment f32461c;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32460b.setVisibility(0);
        this.f32460b.setText(getResources().getString(C8607R.string.txt_withdraw_order));
        this.f32461c = new CashWithdrawalListFragment();
        this.f32461c.setOnItemClickListener(new CashWithdrawalListFragment.AbstractC9536a() { // from class: com.one.cucumber.ui.main.IncomeOrderActivity.1
            @Override // com.one.cucumber.p292ui.income.CashWithdrawalListFragment.AbstractC9536a
            /* renamed from: a */
            public void mo39438a(CashWithdrawRecordBean cashWithdrawRecordBean) {
                Intent intent = new Intent();
                intent.putExtra(IncomeOrderActivity.f32459a, cashWithdrawRecordBean);
                IncomeOrderActivity.this.setResult(-1, intent);
                IncomeOrderActivity.this.finish();
            }
        });
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.fragment_container, this.f32461c).commit();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_income_help;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32460b = (TextView) findViewById(C8607R.C8610id.tv_title);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_back) {
            finish();
        }
    }
}
