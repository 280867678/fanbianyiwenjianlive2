package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.VerifyPhoneNumberActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.event.RegSuccessEvent;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p248k.p249a.ImmersionBar;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class VerifyPhoneNumberActivity extends AbsActivity implements View.OnClickListener, TextWatcher {

    /* renamed from: b */
    public ImageView f845b;

    /* renamed from: c */
    public TextView f846c;

    /* renamed from: d */
    public EditText f847d;

    /* renamed from: e */
    public TextView f848e;

    /* renamed from: f */
    public String f849f = "86";

    /* renamed from: g */
    public Dialog f850g;

    /* renamed from: h */
    public RoundedImageView f851h;

    /* renamed from: i */
    public TextView f852i;

    /* renamed from: com.blmvl.blvl.activity.VerifyPhoneNumberActivity$a */
    /* loaded from: classes.dex */
    public class C0687a extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ String f853a;

        public C0687a(String str) {
            this.f853a = str;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(VerifyPhoneNumberActivity.this.f850g);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(VerifyPhoneNumberActivity.this.f850g);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VerifyPhoneNumberActivity.this, str);
            } else {
                ToastUtil.m9102c(VerifyPhoneNumberActivity.this, CustomWordUtil.m9463a((int) R.string.verify_fail));
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(VerifyPhoneNumberActivity.this.f850g);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            if (!JSON.parseObject(str).getBooleanValue("has")) {
                VerifyPhoneNumberActivity verifyPhoneNumberActivity = VerifyPhoneNumberActivity.this;
                RegisterOrLoginActivity.m20948a(verifyPhoneNumberActivity, verifyPhoneNumberActivity.f849f, this.f853a);
            } else {
                VerifyPhoneNumberActivity verifyPhoneNumberActivity2 = VerifyPhoneNumberActivity.this;
                SwitchAccountActivity.m20808a(verifyPhoneNumberActivity2, verifyPhoneNumberActivity2.f849f, this.f853a);
            }
            DialogUtil.m9459a(VerifyPhoneNumberActivity.this.f850g);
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
    public final void m20778G() {
        try {
            this.f845b = (ImageView) findViewById(R.id.img_close);
            this.f845b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.v1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VerifyPhoneNumberActivity.this.m20775a(view);
                }
            });
            this.f846c = (TextView) findViewById(R.id.tv_country_code);
            this.f846c.setOnClickListener(this);
            this.f847d = (EditText) findViewById(R.id.et_phone);
            this.f847d.addTextChangedListener(this);
            this.f848e = (TextView) findViewById(R.id.btn_next);
            this.f848e.setOnClickListener(this);
            this.f851h = (RoundedImageView) findViewById(R.id.img_avatar);
            ImgLoader.m9426b(this, AppUser.getInstance().getUser().getAvatar_url(), this.f851h);
            this.f852i = (TextView) findViewById(R.id.tv_register_tips);
            this.f852i.setText("歡迎來到菠蘿視頻");
            EventBus.m309d().m310c(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m20777N() {
        this.f848e.setEnabled(!TextUtils.isEmpty(this.f847d.getText().toString().trim()));
    }

    /* renamed from: Q */
    public final void m20776Q() {
        String trim = this.f847d.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            this.f847d.setError(CustomWordUtil.m9463a((int) R.string.str_input_phone_hint));
            this.f847d.requestFocus();
            return;
        }
        m20772h(trim);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* renamed from: h */
    public final void m20772h(String str) {
        try {
            this.f850g = DialogUtil.m9456a(this, CustomWordUtil.m9463a((int) R.string.verifying));
            DialogUtil.m9457a(this, this.f850g);
            HttpUtil.m9676h(this.f849f, str, new C0687a(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1 && intent != null && intent.getExtras() != null) {
            this.f849f = intent.getExtras().getString("country_code");
            this.f846c.setText(String.format("+%s", this.f849f));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_country_code) {
            SelectCountryCodeActivity.m20893a(this, this.f849f, 1);
        } else if (view.getId() == R.id.btn_next) {
            m20776Q();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onRegSuccessEvent(RegSuccessEvent regSuccessEvent) {
        finish();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        m20777N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_verify_phone_number;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20778G();
        LogUtil.m9410a("BL_VERIFY_PHONE_NUMBER_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m20775a(View view) {
        finish();
    }
}
