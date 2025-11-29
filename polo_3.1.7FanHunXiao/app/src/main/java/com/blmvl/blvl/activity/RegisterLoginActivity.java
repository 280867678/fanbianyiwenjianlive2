package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.RegisterLoginActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.event.RegSuccessEvent;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.C4326m;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p131a.p135d.WordUtil;
import p067e.p248k.p249a.ImmersionBar;
import p522h.p523a.p524a.EventBus;

/* loaded from: classes.dex */
public class RegisterLoginActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b */
    public Dialog f685b;

    /* renamed from: c */
    public ImageView f686c;

    /* renamed from: d */
    public RoundedImageView f687d;

    /* renamed from: e */
    public TextView f688e;

    /* renamed from: f */
    public EditText f689f;

    /* renamed from: g */
    public EditText f690g;

    /* renamed from: h */
    public TextView f691h;

    /* renamed from: i */
    public TextView f692i;

    /* renamed from: com.blmvl.blvl.activity.RegisterLoginActivity$a */
    /* loaded from: classes.dex */
    public class C0653a extends HttpCallback {
        public C0653a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            C4326m.m9110a(RegisterLoginActivity.this.f685b);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (TextUtils.isEmpty(str)) {
                str = WordUtil.m9085a((int) R.string.str_register_fail);
            }
            ToastUtil.m9104a(str);
            C4326m.m9110a(RegisterLoginActivity.this.f685b);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            ToastUtil.m9104a(WordUtil.m9085a((int) R.string.str_register_success));
            C4326m.m9110a(RegisterLoginActivity.this.f685b);
            EventBus.m309d().m320a(new RegSuccessEvent());
            RegisterLoginActivity.this.finish();
        }
    }

    /* renamed from: com.blmvl.blvl.activity.RegisterLoginActivity$b */
    /* loaded from: classes.dex */
    public class C0654b extends HttpCallback {
        public C0654b() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            C4326m.m9110a(RegisterLoginActivity.this.f685b);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (TextUtils.isEmpty(str)) {
                str = WordUtil.m9085a((int) R.string.str_login_fail);
            }
            ToastUtil.m9104a(str);
            C4326m.m9110a(RegisterLoginActivity.this.f685b);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            ToastUtil.m9104a(WordUtil.m9085a((int) R.string.str_login_success));
            C4326m.m9110a(RegisterLoginActivity.this.f685b);
            EventBus.m309d().m320a(new RegSuccessEvent());
            RegisterLoginActivity.this.finish();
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
    public final void m20957G() {
        this.f686c = (ImageView) findViewById(R.id.img_close);
        this.f686c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterLoginActivity.this.m20955a(view);
            }
        });
        this.f687d = (RoundedImageView) findViewById(R.id.img_avatar);
        ImgLoader.m9428a(AppUser.getInstance().getUser().getAvatar_url(), this.f687d);
        this.f688e = (TextView) findViewById(R.id.tv_register_tips);
        this.f688e.setText("歡迎來到菠蘿視頻");
        this.f689f = (EditText) findViewById(R.id.et_phone);
        this.f690g = (EditText) findViewById(R.id.et_password);
        this.f691h = (TextView) findViewById(R.id.btn_register);
        this.f692i = (TextView) findViewById(R.id.btn_login);
        this.f691h.setOnClickListener(this);
        this.f692i.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String trim = this.f689f.getText().toString().trim();
        String trim2 = this.f690g.getText().toString().trim();
        if (view.getId() == R.id.btn_register) {
            if (trim.equals("")) {
                ToastUtil.m9104a(WordUtil.m9085a((int) R.string.str_input_phone_hint));
            } else if (trim2.equals("")) {
                ToastUtil.m9104a(WordUtil.m9085a((int) R.string.input_password_hint));
            } else {
                C4326m.m9108a(this, this.f685b);
                HttpUtil.m9703d(trim, trim2, new C0653a());
            }
        } else if (view.getId() != R.id.btn_login) {
        } else {
            if (trim.equals("")) {
                ToastUtil.m9104a(WordUtil.m9085a((int) R.string.str_input_phone_hint));
            } else if (trim2.equals("")) {
                ToastUtil.m9104a(WordUtil.m9085a((int) R.string.input_password_hint));
            } else {
                C4326m.m9108a(this, this.f685b);
                HttpUtil.m9729b(trim, trim2, new C0654b());
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_registr_login;
    }

    /* renamed from: a */
    public static void m20956a(Context context) {
        context.startActivity(new Intent(context, RegisterLoginActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20957G();
        this.f685b = C4326m.m9107a(this, WordUtil.m9085a((int) R.string.loading));
        LogUtil.m9410a("BL_REGISTER_LOGIN_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m20955a(View view) {
        finish();
    }
}
