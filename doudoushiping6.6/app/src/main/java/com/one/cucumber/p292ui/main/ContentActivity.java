package com.one.cucumber.p292ui.main;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BackBaseActivity;

/* renamed from: com.one.cucumber.ui.main.ContentActivity */
/* loaded from: classes4.dex */
public class ContentActivity extends BackBaseActivity {

    /* renamed from: d */
    private static Fragment f32319d = null;

    /* renamed from: e */
    private static final String f32320e = "key_title";

    /* renamed from: f */
    private RelativeLayout f32321f;

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return -1;
    }

    /* renamed from: a */
    public static void m39570a(Context context, String str, Fragment fragment) {
        f32319d = fragment;
        Intent intent = new Intent(context, ContentActivity.class);
        intent.putExtra(f32320e, str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m44000a(this, getResources().getColor(C8607R.color.layer_background), 0);
        if (f32319d == null) {
            finish();
            return;
        }
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra(f32320e);
        if (TextUtils.isEmpty(stringExtra)) {
            this.f32321f.setVisibility(8);
        } else {
            m41541c_(stringExtra);
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(C8607R.C8610id.content, f32319d);
        beginTransaction.commit();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_content;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32321f = (RelativeLayout) findViewById(C8607R.C8610id.rl_title);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f32319d = null;
    }
}
