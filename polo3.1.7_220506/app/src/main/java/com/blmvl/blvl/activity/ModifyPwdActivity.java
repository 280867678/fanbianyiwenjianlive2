package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class ModifyPwdActivity extends AbsActivity implements View.OnClickListener, TextWatcher {

    /* renamed from: b */
    public EditText f609b;

    /* renamed from: c */
    public EditText f610c;

    /* renamed from: d */
    public EditText f611d;

    /* renamed from: e */
    public Dialog f612e;

    /* renamed from: f */
    public TextView f613f;

    /* renamed from: com.blmvl.blvl.activity.ModifyPwdActivity$a */
    /* loaded from: classes.dex */
    public class C0643a extends HttpCallback {
        public C0643a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(ModifyPwdActivity.this.f612e);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(ModifyPwdActivity.this.f612e);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(ModifyPwdActivity.this, str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(ModifyPwdActivity.this.f612e);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            DialogUtil.m9459a(ModifyPwdActivity.this.f612e);
            ModifyPwdActivity.this.finish();
            ModifyPwdActivity modifyPwdActivity = ModifyPwdActivity.this;
            ToastUtil.m9102c(modifyPwdActivity, modifyPwdActivity.getResources().getString(R.string.modify_pwd_success));
        }
    }

    /* renamed from: G */
    public final void m21024G() {
        this.f609b.addTextChangedListener(this);
        this.f610c.addTextChangedListener(this);
        this.f611d.addTextChangedListener(this);
    }

    /* renamed from: N */
    public final void m21023N() {
        String trim = this.f609b.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            this.f609b.setError(CustomWordUtil.m9463a((int) R.string.modify_pwd_old_1));
            return;
        }
        String trim2 = this.f610c.getText().toString().trim();
        if (TextUtils.isEmpty(trim2)) {
            this.f610c.setError(CustomWordUtil.m9463a((int) R.string.modify_pwd_new_1));
            return;
        }
        String trim3 = this.f611d.getText().toString().trim();
        if (TextUtils.isEmpty(trim3)) {
            this.f611d.setError(CustomWordUtil.m9463a((int) R.string.modify_pwd_confirm_1));
        } else if (!trim2.equals(trim3)) {
            this.f611d.setError(CustomWordUtil.m9463a((int) R.string.reg_pwd_error));
        } else {
            DialogUtil.m9457a(this, this.f612e);
            HttpUtil.m9715c(trim, trim3, new C0643a());
        }
    }

    /* renamed from: Q */
    public final void m21022Q() {
        this.f613f.setEnabled(!TextUtils.isEmpty(this.f609b.getText().toString().trim()) && !TextUtils.isEmpty(this.f610c.getText().toString().trim()) && !TextUtils.isEmpty(this.f611d.getText().toString().trim()));
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m21023N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        HttpUtil.m9735b("modPwd");
        super.onDestroy();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        m21022Q();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_modify_pwd;
    }

    /* renamed from: a */
    public static void m21021a(Context context) {
        IntentUtil.m9081a(context, ModifyPwdActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(CustomWordUtil.m9463a((int) R.string.modify_pwd));
        this.f609b = (EditText) findViewById(R.id.edit_old);
        this.f610c = (EditText) findViewById(R.id.edit_new);
        this.f611d = (EditText) findViewById(R.id.edit_confirm);
        this.f613f = (TextView) findViewById(R.id.btn_confirm);
        this.f613f.setOnClickListener(this);
        this.f612e = DialogUtil.m9456a(this, getString(R.string.modify_pwd_img));
        m21024G();
        LogUtil.m9410a("BL_MOD_PWD_PAGE");
    }
}
