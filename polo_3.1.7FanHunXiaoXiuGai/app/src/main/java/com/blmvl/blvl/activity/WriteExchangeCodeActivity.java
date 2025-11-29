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
import com.blmvl.blvl.activity.WriteExchangeCodeActivity;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ToastUtil;

/* loaded from: classes.dex */
public class WriteExchangeCodeActivity extends AbsActivity implements TextWatcher {

    /* renamed from: b */
    public EditText f1011b;

    /* renamed from: c */
    public TextView f1012c;

    /* renamed from: d */
    public Dialog f1013d;

    /* renamed from: com.blmvl.blvl.activity.WriteExchangeCodeActivity$a */
    /* loaded from: classes.dex */
    public class C0712a extends HttpCallback {
        public C0712a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(WriteExchangeCodeActivity.this.f1013d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(WriteExchangeCodeActivity.this.f1013d);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(WriteExchangeCodeActivity.this, str);
            } else {
                ToastUtil.m9102c(WriteExchangeCodeActivity.this, CustomWordUtil.m9463a((int) R.string.exchange_fail));
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(WriteExchangeCodeActivity.this.f1013d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            DialogUtil.m9459a(WriteExchangeCodeActivity.this.f1013d);
            WriteExchangeCodeActivity.this.finish();
            ToastUtil.m9102c(WriteExchangeCodeActivity.this, CustomWordUtil.m9463a((int) R.string.exchange_success));
        }
    }

    /* renamed from: G */
    public final void m20603G() {
        this.f1011b = (EditText) findViewById(R.id.edit_code);
        this.f1012c = (TextView) findViewById(R.id.btn_confirm);
        m21291d(getResources().getString(R.string.write_exchange_code));
        this.f1011b.addTextChangedListener(this);
        this.f1012c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.n2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WriteExchangeCodeActivity.this.m20599a(view);
            }
        });
        this.f1013d = DialogUtil.m9456a(this, getResources().getString(R.string.exchange_ing));
        LogUtil.m9410a("BL_WRITE_EXCHANGE_CODE_PAGE");
    }

    /* renamed from: N */
    public final void m20602N() {
        this.f1012c.setEnabled(!TextUtils.isEmpty(this.f1011b.getText().toString().trim()));
    }

    /* renamed from: Q */
    public final void m20601Q() {
        try {
            String trim = this.f1011b.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                ToastUtil.m9102c(this, getResources().getString(R.string.write_exchange_code));
                return;
            }
            DialogUtil.m9457a(this, this.f1013d);
            HttpUtil.m9717c(trim, new C0712a());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HttpUtil.m9735b("writeExchangeCode");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        m20602N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_write_exchange_code;
    }

    /* renamed from: a */
    public static void m20600a(Context context) {
        IntentUtil.m9081a(context, WriteExchangeCodeActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20603G();
    }

    /* renamed from: a */
    public /* synthetic */ void m20599a(View view) {
        m20601Q();
    }
}
