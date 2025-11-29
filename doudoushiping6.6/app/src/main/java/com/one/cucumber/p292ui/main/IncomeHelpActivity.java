package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;

/* renamed from: com.one.cucumber.ui.main.IncomeHelpActivity */
/* loaded from: classes4.dex */
public class IncomeHelpActivity extends BaseActivity {

    /* renamed from: a */
    private TextView f32446a;

    /* renamed from: b */
    private IncomeHelpFragment f32447b;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32446a.setVisibility(0);
        this.f32446a.setText(getResources().getString(C8607R.string.txt_withdraw_help));
        this.f32447b = new IncomeHelpFragment();
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.fragment_container, this.f32447b).commit();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_income_help;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32446a = (TextView) findViewById(C8607R.C8610id.tv_title);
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
