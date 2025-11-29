package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;

/* renamed from: com.one.cucumber.ui.main.WithdrawRuleDetailActivity */
/* loaded from: classes4.dex */
public class WithdrawRuleDetailActivity extends BaseActivity {

    /* renamed from: a */
    private TextView f32803a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.container, WithdrawRuleDetailFragment.m39155k()).commit();
        this.f32803a.setText(C8607R.string.txt_withdraw_rule_detail);
        this.f32803a.setVisibility(0);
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

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_withdraw_rule_detail;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32803a = (TextView) findViewById(C8607R.C8610id.tv_title);
    }
}
