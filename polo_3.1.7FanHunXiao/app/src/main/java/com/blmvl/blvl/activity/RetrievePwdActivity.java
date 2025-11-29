package com.blmvl.blvl.activity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.RetrievePwdActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.event.ModPwdSuccessEvent;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p108f.GraphVerifyCodeDialog;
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
public class RetrievePwdActivity extends AbsActivity implements View.OnClickListener, TextWatcher {

    /* renamed from: b */
    public ImageView f718b;

    /* renamed from: c */
    public Dialog f719c;

    /* renamed from: d */
    public EditText f720d;

    /* renamed from: e */
    public TextView f721e;

    /* renamed from: f */
    public EditText f722f;

    /* renamed from: g */
    public EditText f723g;

    /* renamed from: h */
    public TextView f724h;

    /* renamed from: i */
    public String f725i;

    /* renamed from: k */
    public String f727k;

    /* renamed from: l */
    public String f728l;

    /* renamed from: n */
    public RoundedImageView f730n;

    /* renamed from: o */
    public TextView f731o;

    /* renamed from: j */
    public String f726j = "";

    /* renamed from: m */
    public int f729m = 60;
    @SuppressLint({"HandlerLeak"})

    /* renamed from: p */
    public Handler f732p = new HandlerC0661a();

    /* renamed from: q */
    public final HttpCallback f733q = new C0663c();

    /* renamed from: com.blmvl.blvl.activity.RetrievePwdActivity$a */
    /* loaded from: classes.dex */
    public class HandlerC0661a extends Handler {
        public HandlerC0661a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            RetrievePwdActivity.m20921b(RetrievePwdActivity.this);
            if (RetrievePwdActivity.this.f729m > 0) {
                RetrievePwdActivity.this.f721e.setText(String.format("%s(%ss)", RetrievePwdActivity.this.f728l, String.valueOf(RetrievePwdActivity.this.f729m)));
                if (RetrievePwdActivity.this.f732p != null) {
                    RetrievePwdActivity.this.f732p.sendEmptyMessageDelayed(0, 1000L);
                    return;
                }
                return;
            }
            RetrievePwdActivity.this.f721e.setText(RetrievePwdActivity.this.f727k);
            RetrievePwdActivity.this.f729m = 60;
            if (RetrievePwdActivity.this.f721e != null) {
                RetrievePwdActivity.this.f721e.setEnabled(true);
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.RetrievePwdActivity$b */
    /* loaded from: classes.dex */
    public class C0662b extends HttpCallback {
        public C0662b() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            DialogUtil.m9459a(RetrievePwdActivity.this.f719c);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(RetrievePwdActivity.this.f719c);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(RetrievePwdActivity.this, str);
            } else {
                ToastUtil.m9102c(RetrievePwdActivity.this, CustomWordUtil.m9463a((int) R.string.reset_fail));
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(RetrievePwdActivity.this.f719c);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            ToastUtil.m9102c(RetrievePwdActivity.this, CustomWordUtil.m9463a((int) R.string.reset_success));
            RetrievePwdActivity.this.finish();
            EventBus.m309d().m320a(new ModPwdSuccessEvent());
        }
    }

    /* renamed from: com.blmvl.blvl.activity.RetrievePwdActivity$c */
    /* loaded from: classes.dex */
    public class C0663c extends HttpCallback {
        public C0663c() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(RetrievePwdActivity.this.f719c);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(RetrievePwdActivity.this.f719c);
            if (i == 666) {
                RetrievePwdActivity.this.m20927U();
            } else if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(RetrievePwdActivity.this, str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(RetrievePwdActivity.this.f719c);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                DialogUtil.m9459a(RetrievePwdActivity.this.f719c);
                RetrievePwdActivity.this.f721e.setEnabled(false);
                if (RetrievePwdActivity.this.f732p != null) {
                    RetrievePwdActivity.this.f732p.sendEmptyMessage(0);
                }
                ToastUtil.m9102c(RetrievePwdActivity.this, RetrievePwdActivity.this.getString(R.string.get_code_success));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.RetrievePwdActivity$d */
    /* loaded from: classes.dex */
    public class C0664d implements GraphVerifyCodeDialog.AbstractC4132b {
        public C0664d() {
        }

        @Override // p067e.p103c.p104a.p108f.GraphVerifyCodeDialog.AbstractC4132b
        /* renamed from: a */
        public void mo9915a(String str) {
            HttpUtil.m9713c(RetrievePwdActivity.this.f726j, RetrievePwdActivity.this.f725i, str, RetrievePwdActivity.this.f733q);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ int m20921b(RetrievePwdActivity retrievePwdActivity) {
        int i = retrievePwdActivity.f729m;
        retrievePwdActivity.f729m = i - 1;
        return i;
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
    public final void m20931G() {
        this.f724h.setEnabled(!TextUtils.isEmpty(this.f720d.getText().toString().trim()) && !TextUtils.isEmpty(this.f722f.getText().toString().trim()) && !TextUtils.isEmpty(this.f723g.getText().toString().trim()));
    }

    /* renamed from: N */
    public final void m20930N() {
        this.f720d.requestFocus();
        this.f719c = DialogUtil.m9456a(this, CustomWordUtil.m9463a((int) R.string.getting));
        DialogUtil.m9457a(this, this.f719c);
        HttpUtil.m9713c(this.f726j, this.f725i, "", this.f733q);
    }

    /* renamed from: Q */
    public final void m20929Q() {
        try {
            this.f725i = getIntent().getStringExtra("phone_num");
            this.f726j = getIntent().getStringExtra("country_code");
            if (!TextUtils.isEmpty(this.f725i) && !TextUtils.isEmpty(this.f726j)) {
                this.f718b = (ImageView) findViewById(R.id.img_close);
                this.f718b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.v0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RetrievePwdActivity.this.m20925a(view);
                    }
                });
                this.f720d = (EditText) findViewById(R.id.edit_code);
                this.f720d.addTextChangedListener(this);
                this.f721e = (TextView) findViewById(R.id.btn_code);
                this.f721e.setEnabled(!TextUtils.isEmpty(this.f725i));
                this.f721e.setOnClickListener(this);
                this.f722f = (EditText) findViewById(R.id.et_pwd);
                this.f723g = (EditText) findViewById(R.id.et_confirm_pwd);
                this.f722f.addTextChangedListener(this);
                this.f723g.addTextChangedListener(this);
                this.f724h = (TextView) findViewById(R.id.btn_confirm_modify);
                this.f724h.setOnClickListener(this);
                this.f727k = CustomWordUtil.m9463a((int) R.string.reg_get_code);
                this.f728l = CustomWordUtil.m9463a((int) R.string.str_get_code_again);
                this.f730n = (RoundedImageView) findViewById(R.id.img_avatar);
                ImgLoader.m9426b(this, AppUser.getInstance().getUser().getAvatar_url(), this.f730n);
                this.f731o = (TextView) findViewById(R.id.tv_register_tips);
                this.f731o.setText("歡迎來到菠蘿視頻");
                return;
            }
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m20928R() {
        try {
            if (TextUtils.isEmpty(this.f725i)) {
                ToastUtil.m9102c(this, CustomWordUtil.m9463a((int) R.string.str_input_phone_hint));
                return;
            }
            String trim = this.f720d.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                this.f720d.setError(CustomWordUtil.m9463a((int) R.string.str_input_code_hint));
                this.f720d.requestFocus();
                return;
            }
            String trim2 = this.f722f.getText().toString().trim();
            if (TextUtils.isEmpty(trim2)) {
                this.f722f.setError(CustomWordUtil.m9463a((int) R.string.reg_input_pwd_1));
                this.f722f.requestFocus();
                return;
            }
            String trim3 = this.f723g.getText().toString().trim();
            if (TextUtils.isEmpty(trim3)) {
                this.f723g.setError(CustomWordUtil.m9463a((int) R.string.reg_input_pwd_2));
                this.f723g.requestFocus();
            } else if (!trim2.equals(trim3)) {
                ToastUtil.m9102c(this, CustomWordUtil.m9463a((int) R.string.pwd_not_same));
            } else {
                this.f719c = DialogUtil.m9456a(this, CustomWordUtil.m9463a((int) R.string.resetting));
                DialogUtil.m9457a(this, this.f719c);
                m20922a(this.f725i, trim, trim3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: U */
    public final void m20927U() {
        DialogUtil.m9457a(this, new GraphVerifyCodeDialog(this, new C0664d()));
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_code) {
            m20930N();
        } else if (id == R.id.btn_confirm_modify) {
            m20928R();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.f732p;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f732p = null;
        }
        HttpUtil.m9735b("getRegisterCode");
        HttpUtil.m9735b("getBaseInfo");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        m20931G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_retrieve_pwd;
    }

    /* renamed from: a */
    public static void m20926a(Context context, String str, String str2) {
        Intent intent = new Intent(context, RetrievePwdActivity.class);
        intent.putExtra("phone_num", str2);
        intent.putExtra("country_code", str);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20929Q();
        LogUtil.m9410a("BL_RETRIEVE_PWD_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m20925a(View view) {
        finish();
    }

    /* renamed from: a */
    public final void m20922a(String str, String str2, String str3) {
        HttpUtil.m9752a(str, str3, str2, new C0662b());
    }
}
