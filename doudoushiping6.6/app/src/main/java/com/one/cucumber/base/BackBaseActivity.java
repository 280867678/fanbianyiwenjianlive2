package com.one.cucumber.base;

import android.os.Bundle;
import android.support.annotation.AbstractC0220ap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* loaded from: classes2.dex */
public abstract class BackBaseActivity extends BaseActivity {

    /* renamed from: a */
    protected TextView f28752a;

    /* renamed from: b */
    protected ImageView f28753b;

    /* renamed from: c */
    protected TextView f28754c;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38571a(View view) {
    }

    @AbstractC0220ap
    /* renamed from: b */
    public abstract int mo37851b();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f28752a = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f28753b = (ImageView) findViewById(C8607R.C8610id.iv_back);
        this.f28754c = (TextView) findViewById(C8607R.C8610id.tv_function);
        this.f28752a.setText(mo37851b() == -1 ? C8607R.string.more : mo37851b());
        this.f28753b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.base.-$$Lambda$BackBaseActivity$vhlWTMkZ_OwmR4Zm5pZaj-rKQtQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BackBaseActivity.this.m41542b(view);
            }
        });
        this.f28754c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.base.-$$Lambda$H9pW9r9lsHNUPsJBcvnqWM_JXBs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BackBaseActivity.this.mo38571a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m41542b(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c_ */
    public void m41541c_(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f28752a.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m41543a(boolean z) {
        this.f28754c.setVisibility(z ? 0 : 8);
    }

    /* renamed from: a */
    protected boolean m41544a() {
        return this.f28754c.getVisibility() == 0;
    }
}
