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
import com.blmvl.blvl.activity.WriteInviteCodeActivity;
import com.blmvl.blvl.bean.UserBean;
import p067e.p103c.p104a.p110h.CommonCallback;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class WriteInviteCodeActivity extends AbsActivity implements TextWatcher {

    /* renamed from: b */
    public EditText f1015b;

    /* renamed from: c */
    public TextView f1016c;

    /* renamed from: d */
    public Dialog f1017d;

    /* renamed from: com.blmvl.blvl.activity.WriteInviteCodeActivity$a */
    /* loaded from: classes.dex */
    public class C0713a extends HttpCallback {
        public C0713a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(WriteInviteCodeActivity.this.f1017d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(WriteInviteCodeActivity.this.f1017d);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(WriteInviteCodeActivity.this, str);
            } else {
                ToastUtil.m9102c(WriteInviteCodeActivity.this, CustomWordUtil.m9463a((int) R.string.write_fail));
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(WriteInviteCodeActivity.this.f1017d);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                DialogUtil.m9459a(WriteInviteCodeActivity.this.f1017d);
                if (!TextUtils.isEmpty(str2)) {
                    ToastUtil.m9102c(WriteInviteCodeActivity.this, str2);
                } else {
                    ToastUtil.m9102c(WriteInviteCodeActivity.this, CustomWordUtil.m9463a((int) R.string.write_success));
                }
                WriteInviteCodeActivity.this.m20597G();
                WriteInviteCodeActivity.this.finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.WriteInviteCodeActivity$b */
    /* loaded from: classes.dex */
    public class C0714b extends CommonCallback<UserBean> {
        public C0714b(WriteInviteCodeActivity writeInviteCodeActivity) {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(UserBean userBean) {
        }
    }

    /* renamed from: G */
    public final void m20597G() {
        HttpUtil.m9737b(new C0714b(this));
    }

    /* renamed from: N */
    public final void m20596N() {
        this.f1015b = (EditText) findViewById(R.id.edit_code);
        this.f1016c = (TextView) findViewById(R.id.btn_confirm);
        m21291d(getResources().getString(R.string.write_invite_code));
        this.f1015b.addTextChangedListener(this);
        this.f1016c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.o2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WriteInviteCodeActivity.this.m20591a(view);
            }
        });
        this.f1017d = DialogUtil.m9456a(this, getResources().getString(R.string.loading));
        LogUtil.m9410a("BL_WRITE_INVITE_CODE_PAGE");
    }

    /* renamed from: Q */
    public final void m20595Q() {
        this.f1016c.setEnabled(!TextUtils.isEmpty(this.f1015b.getText().toString().trim()));
    }

    /* renamed from: R */
    public final void m20594R() {
        try {
            String trim = this.f1015b.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                ToastUtil.m9102c(this, getResources().getString(R.string.write_invite_code));
                return;
            }
            DialogUtil.m9457a(this, this.f1017d);
            HttpUtil.m9705d(trim, new C0713a());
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

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        m20595Q();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_write_invite_code;
    }

    /* renamed from: a */
    public static void m20593a(Context context) {
        IntentUtil.m9081a(context, WriteInviteCodeActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20596N();
    }

    /* renamed from: a */
    public /* synthetic */ void m20591a(View view) {
        m20594R();
    }
}
