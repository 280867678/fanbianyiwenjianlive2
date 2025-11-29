package com.one.cucumber.main;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.app.FragmentTransaction;
import android.view.View;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.p292ui.main.RankFragment;

/* loaded from: classes4.dex */
public class RankActivity extends BaseActivity {

    /* renamed from: a */
    public static String f30436a = "index";

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static void m40920a(Context context, int i) {
        Intent intent = new Intent(context, RankActivity.class);
        intent.putExtra(f30436a, i);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m43974d(this, (View) null);
        initView();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        int intExtra = getIntent().getIntExtra(f30436a, 0);
        RankFragment a = RankFragment.m39326a();
        Bundle bundle = new Bundle();
        bundle.putInt(f30436a, intExtra);
        a.setArguments(bundle);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(C8607R.C8610id.content, a);
        beginTransaction.commit();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_rank;
    }
}
