package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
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
import com.blmvl.blvl.activity.RetrievePwdVerifyActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.event.ModPwdSuccessEvent;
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
public class RetrievePwdVerifyActivity extends AbsActivity implements View.OnClickListener, TextWatcher {

    /* renamed from: b */
    public ImageView f738b;

    /* renamed from: c */
    public TextView f739c;

    /* renamed from: d */
    public EditText f740d;

    /* renamed from: e */
    public TextView f741e;

    /* renamed from: f */
    public String f742f = "86";

    /* renamed from: g */
    public Dialog f743g;

    /* renamed from: h */
    public RoundedImageView f744h;

    /* renamed from: i */
    public TextView f745i;

    /* renamed from: com.blmvl.blvl.activity.RetrievePwdVerifyActivity$a */
    /* loaded from: classes.dex */
    public class C0665a extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ String f746a;

        public C0665a(String str) {
            this.f746a = str;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(RetrievePwdVerifyActivity.this.f743g);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(RetrievePwdVerifyActivity.this.f743g);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(RetrievePwdVerifyActivity.this, str);
            } else {
                ToastUtil.m9102c(RetrievePwdVerifyActivity.this, CustomWordUtil.m9463a((int) R.string.verify_fail));
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(RetrievePwdVerifyActivity.this.f743g);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!JSON.parseObject(str).getBooleanValue("has")) {
                    RegisterOrLoginActivity.m20948a(RetrievePwdVerifyActivity.this, RetrievePwdVerifyActivity.this.f742f, this.f746a);
                } else {
                    RetrievePwdActivity.m20926a(RetrievePwdVerifyActivity.this, RetrievePwdVerifyActivity.this.f742f, this.f746a);
                }
                DialogUtil.m9459a(RetrievePwdVerifyActivity.this.f743g);
            } catch (Exception e) {
                e.printStackTrace();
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
    public final void m20911G() {
        try {
            EventBus.m309d().m310c(this);
            this.f738b = (ImageView) findViewById(R.id.img_close);
            this.f738b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.w0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RetrievePwdVerifyActivity.this.m20907a(view);
                }
            });
            this.f739c = (TextView) findViewById(R.id.tv_country_code);
            this.f739c.setOnClickListener(this);
            this.f740d = (EditText) findViewById(R.id.et_phone);
            this.f740d.addTextChangedListener(this);
            this.f741e = (TextView) findViewById(R.id.btn_next);
            this.f741e.setOnClickListener(this);
            this.f744h = (RoundedImageView) findViewById(R.id.img_avatar);
            ImgLoader.m9426b(this, AppUser.getInstance().getUser().getAvatar_url(), this.f744h);
            this.f745i = (TextView) findViewById(R.id.tv_register_tips);
            this.f745i.setText("歡迎來到菠蘿視頻");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m20910N() {
        String trim = this.f740d.getText().toString().trim();
        this.f741e.setEnabled(!TextUtils.isEmpty(trim) && trim.length() == 11);
    }

    /* renamed from: Q */
    public final void m20909Q() {
        String trim = this.f740d.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            this.f740d.setError(CustomWordUtil.m9463a((int) R.string.str_input_phone_hint));
            this.f740d.requestFocus();
            return;
        }
        m20904h(trim);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* renamed from: h */
    public final void m20904h(String str) {
        this.f743g = DialogUtil.m9456a(this, CustomWordUtil.m9463a((int) R.string.verifying));
        DialogUtil.m9457a(this, this.f743g);
        HttpUtil.m9676h(this.f742f, str, new C0665a(str));
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1 && intent != null) {
            try {
                if (intent.getExtras() != null) {
                    this.f742f = intent.getExtras().getString("country_code");
                    this.f739c.setText(String.format("+%s", this.f742f));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_country_code) {
            SelectCountryCodeActivity.m20893a(this, this.f742f, 2);
        } else if (view.getId() == R.id.btn_next) {
            m20909Q();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModPwdSuccessEvent(ModPwdSuccessEvent modPwdSuccessEvent) {
        finish();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        m20910N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_retrieve_pwd_verify;
    }

    /* renamed from: a */
    public static void m20908a(Context context) {
        context.startActivity(new Intent(context, RetrievePwdVerifyActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20911G();
        LogUtil.m9410a("BL_RETRIEVE_PWD_VERIFY_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m20907a(View view) {
        finish();
    }
}
