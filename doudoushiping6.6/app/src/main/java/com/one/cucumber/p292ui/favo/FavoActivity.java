package com.one.cucumber.p292ui.favo;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.p290i.C9025c;

/* renamed from: com.one.cucumber.ui.favo.FavoActivity */
/* loaded from: classes4.dex */
public class FavoActivity extends BaseActivity {

    /* renamed from: a */
    TextView f31713a;

    /* renamed from: b */
    LinearLayout f31714b;

    /* renamed from: c */
    TextView f31715c;

    /* renamed from: d */
    public boolean f31716d = false;

    /* renamed from: e */
    public boolean f31717e = false;

    /* renamed from: f */
    private FavoFragment f31718f;

    /* renamed from: a */
    public static void m39946a(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, FavoActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f31718f = new FavoFragment();
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.fragment_container, this.f31718f).commit();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_favo;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.ic_back, C8607R.C8610id.tv_edit, C8607R.C8610id.tv_check_all, C8607R.C8610id.tv_delete);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31713a = (TextView) findViewById(C8607R.C8610id.tv_edit);
        this.f31714b = (LinearLayout) findViewById(C8607R.C8610id.ll_edit);
        this.f31715c = (TextView) findViewById(C8607R.C8610id.tv_check_all);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.ic_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_edit) {
            if (!this.f31718f.m39933d()) {
                this.f31716d = !this.f31716d;
                m39944b();
            }
        } else if (id == C8607R.C8610id.tv_check_all) {
            this.f31717e = !this.f31717e;
            this.f31718f.m39938a(this.f31717e);
            if (this.f31717e) {
                this.f31715c.setText(C8607R.string.txt_cancel_check_all);
                C8932e.m41311a("我的", "我的喜欢", C9025c.C9102z.C9107e.f30101d);
                return;
            }
            this.f31715c.setText(C8607R.string.txt_check_all);
        } else if (id == C8607R.C8610id.tv_delete) {
            this.f31718f.m39935c();
            C8932e.m41311a("我的", "我的喜欢", C9025c.C9102z.C9107e.f30102e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    /* renamed from: b */
    private void m39944b() {
        if (this.f31716d) {
            this.f31713a.setText(C8607R.string.txt_complete);
            this.f31714b.setVisibility(0);
            C8932e.m41311a("我的", "我的喜欢", C9025c.C9102z.C9107e.f30099b);
        } else {
            this.f31713a.setText(C8607R.string.txt_edit);
            this.f31714b.setVisibility(8);
            C8932e.m41311a("我的", "我的喜欢", C9025c.C9102z.C9107e.f30103f);
        }
        FavoFragment favoFragment = this.f31718f;
        favoFragment.f31724d = this.f31716d;
        favoFragment.m39937b();
        this.f31717e = false;
        this.f31715c.setText(C8607R.string.txt_check_all);
        this.f31718f.m39938a(false);
    }

    /* renamed from: a */
    public void m39947a() {
        this.f31716d = false;
        this.f31718f.f31724d = false;
        this.f31715c.setText(C8607R.string.txt_check_all);
        this.f31713a.setText(C8607R.string.txt_edit);
        this.f31713a.setVisibility(4);
        this.f31714b.setVisibility(8);
    }

    /* renamed from: a */
    public void m39945a(boolean z) {
        this.f31717e = z;
        if (z) {
            this.f31715c.setText(C8607R.string.txt_cancel_check_all);
        } else {
            this.f31715c.setText(C8607R.string.txt_check_all);
        }
    }
}
