package com.one.cucumber.main;

import android.os.Bundle;
import android.support.p019v4.app.FragmentTransaction;
import android.view.View;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;

/* loaded from: classes4.dex */
public class TabClassifyActivity extends BaseActivity {

    /* renamed from: a */
    private TextView f30545a;

    /* renamed from: b */
    private int f30546b;

    /* renamed from: c */
    private int f30547c;

    /* renamed from: d */
    private boolean f30548d;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_tab_classify;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30545a = (TextView) findViewById(C8607R.C8610id.tv_title);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.iv_back) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        Bundle extras = getIntent().getExtras();
        this.f30545a.setText(extras.getString("title"));
        this.f30545a.setVisibility(0);
        this.f30546b = extras.getInt("classifyId", -1);
        this.f30547c = extras.getInt("moduleId", -1);
        this.f30548d = extras.getBoolean("isClassify", true);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.replace(C8607R.C8610id.content, TabClassifyMoreFragment.m40802a(this.f30547c, this.f30546b, this.f30548d));
        beginTransaction.commit();
    }
}
