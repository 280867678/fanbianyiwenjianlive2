package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.SwitchAccountActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.RegSuccessEvent;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p110h.CommonCallback;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p248k.p249a.ImmersionBar;
import p522h.p523a.p524a.EventBus;

/* loaded from: classes.dex */
public class SwitchAccountActivity extends AbsActivity implements TextWatcher, View.OnClickListener {

    /* renamed from: b */
    public ImageView f815b;

    /* renamed from: c */
    public EditText f816c;

    /* renamed from: d */
    public TextView f817d;

    /* renamed from: e */
    public String f818e = "";

    /* renamed from: f */
    public String f819f;

    /* renamed from: g */
    public Dialog f820g;

    /* renamed from: h */
    public TextView f821h;

    /* renamed from: i */
    public RoundedImageView f822i;

    /* renamed from: j */
    public TextView f823j;

    /* renamed from: com.blmvl.blvl.activity.SwitchAccountActivity$a */
    /* loaded from: classes.dex */
    public class C0681a extends HttpCallback {
        public C0681a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(SwitchAccountActivity.this.f820g);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(SwitchAccountActivity.this.f820g);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(SwitchAccountActivity.this, str);
            } else {
                ToastUtil.m9102c(SwitchAccountActivity.this, CustomWordUtil.m9463a((int) R.string.login_fail));
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(SwitchAccountActivity.this.f820g);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                SwitchAccountActivity.this.m20812G();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.SwitchAccountActivity$b */
    /* loaded from: classes.dex */
    public class C0682b extends CommonCallback<UserBean> {
        public C0682b() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(UserBean userBean) {
            DialogUtil.m9459a(SwitchAccountActivity.this.f820g);
            if (userBean != null) {
                SwitchAccountActivity switchAccountActivity = SwitchAccountActivity.this;
                ToastUtil.m9102c(switchAccountActivity, switchAccountActivity.getResources().getString(R.string.login_success));
                SwitchAccountActivity.this.finish();
                EventBus.m309d().m320a(new RegSuccessEvent());
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        super.mo20620B();
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5070c(true);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m20812G() {
        HttpUtil.m9737b(new C0682b());
    }

    /* renamed from: N */
    public final void m20811N() {
        try {
            this.f819f = getIntent().getStringExtra("phone_num");
            this.f818e = getIntent().getStringExtra("country_code");
            if (!TextUtils.isEmpty(this.f819f) && !TextUtils.isEmpty(this.f818e)) {
                this.f815b = (ImageView) findViewById(R.id.img_close);
                this.f815b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.n1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SwitchAccountActivity.this.m20807a(view);
                    }
                });
                this.f816c = (EditText) findViewById(R.id.edit_password);
                this.f816c.addTextChangedListener(this);
                this.f817d = (TextView) findViewById(R.id.btn_switch);
                this.f817d.setOnClickListener(this);
                this.f821h = (TextView) findViewById(R.id.tv_find_pwd);
                this.f821h.setOnClickListener(this);
                this.f822i = (RoundedImageView) findViewById(R.id.img_avatar);
                ImgLoader.m9426b(this, AppUser.getInstance().getUser().getAvatar_url(), this.f822i);
                this.f823j = (TextView) findViewById(R.id.tv_register_tips);
                this.f823j.setText("歡迎來到菠蘿視頻");
                return;
            }
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: Q */
    public final void m20810Q() {
        try {
            String trim = this.f816c.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                this.f816c.setError(CustomWordUtil.m9463a((int) R.string.reg_input_pwd_1));
                this.f816c.requestFocus();
                return;
            }
            this.f820g = DialogUtil.m9456a(this, CustomWordUtil.m9463a((int) R.string.login_ing));
            DialogUtil.m9457a(this, this.f820g);
            m20804h(trim);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m20809R() {
        this.f817d.setEnabled(!TextUtils.isEmpty(this.f816c.getText().toString().trim()));
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* renamed from: h */
    public final void m20804h(String str) {
        try {
            HttpUtil.m9686f(this.f819f, str, new C0681a());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_switch) {
            m20810Q();
        } else if (view.getId() == R.id.tv_find_pwd) {
            RetrievePwdVerifyActivity.m20908a(this);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        m20809R();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_switch_account;
    }

    /* renamed from: a */
    public static void m20808a(Context context, String str, String str2) {
        Intent intent = new Intent(context, SwitchAccountActivity.class);
        intent.putExtra("phone_num", str2);
        intent.putExtra("country_code", str);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20811N();
        LogUtil.m9410a("BL_SWITCH_ACCOUNT_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m20807a(View view) {
        finish();
    }
}
