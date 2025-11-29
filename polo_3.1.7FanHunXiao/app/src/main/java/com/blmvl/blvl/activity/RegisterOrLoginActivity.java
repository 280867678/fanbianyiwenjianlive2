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
import com.blmvl.blvl.activity.RegisterOrLoginActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.RegSuccessEvent;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p108f.GraphVerifyCodeDialog;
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
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class RegisterOrLoginActivity extends AbsActivity {

    /* renamed from: b */
    public EditText f695b;

    /* renamed from: c */
    public EditText f696c;

    /* renamed from: d */
    public EditText f697d;

    /* renamed from: e */
    public TextView f698e;

    /* renamed from: f */
    public View f699f;

    /* renamed from: h */
    public String f701h;

    /* renamed from: i */
    public String f702i;

    /* renamed from: j */
    public Dialog f703j;

    /* renamed from: k */
    public ImageView f704k;

    /* renamed from: m */
    public String f706m;

    /* renamed from: n */
    public RoundedImageView f707n;

    /* renamed from: o */
    public TextView f708o;

    /* renamed from: g */
    public int f700g = 60;

    /* renamed from: l */
    public String f705l = "";
    @SuppressLint({"HandlerLeak"})

    /* renamed from: p */
    public Handler f709p = new HandlerC0655a();

    /* renamed from: q */
    public TextWatcher f710q = new C0656b();

    /* renamed from: r */
    public final HttpCallback f711r = new C0657c();

    /* renamed from: com.blmvl.blvl.activity.RegisterOrLoginActivity$a */
    /* loaded from: classes.dex */
    public class HandlerC0655a extends Handler {
        public HandlerC0655a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                RegisterOrLoginActivity.m20943b(RegisterOrLoginActivity.this);
                if (RegisterOrLoginActivity.this.f700g > 0) {
                    RegisterOrLoginActivity.this.f698e.setText(String.format("%s(%ss)", RegisterOrLoginActivity.this.f702i, String.valueOf(RegisterOrLoginActivity.this.f700g)));
                    if (RegisterOrLoginActivity.this.f709p != null) {
                        RegisterOrLoginActivity.this.f709p.sendEmptyMessageDelayed(0, 1000L);
                    }
                } else {
                    RegisterOrLoginActivity.this.f698e.setText(RegisterOrLoginActivity.this.f701h);
                    RegisterOrLoginActivity.this.f700g = 60;
                    if (RegisterOrLoginActivity.this.f698e != null) {
                        RegisterOrLoginActivity.this.f698e.setEnabled(true);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.RegisterOrLoginActivity$b */
    /* loaded from: classes.dex */
    public class C0656b implements TextWatcher {
        public C0656b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            RegisterOrLoginActivity.this.m20953G();
        }
    }

    /* renamed from: com.blmvl.blvl.activity.RegisterOrLoginActivity$c */
    /* loaded from: classes.dex */
    public class C0657c extends HttpCallback {
        public C0657c() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(RegisterOrLoginActivity.this.f703j);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(RegisterOrLoginActivity.this.f703j);
            if (i == 666) {
                RegisterOrLoginActivity.this.m20949U();
            } else if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(RegisterOrLoginActivity.this, str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(RegisterOrLoginActivity.this.f703j);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                DialogUtil.m9459a(RegisterOrLoginActivity.this.f703j);
                RegisterOrLoginActivity.this.f698e.setEnabled(false);
                if (RegisterOrLoginActivity.this.f709p != null) {
                    RegisterOrLoginActivity.this.f709p.sendEmptyMessage(0);
                }
                ToastUtil.m9102c(RegisterOrLoginActivity.this, RegisterOrLoginActivity.this.getString(R.string.str_get_code_success));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.RegisterOrLoginActivity$d */
    /* loaded from: classes.dex */
    public class C0658d implements GraphVerifyCodeDialog.AbstractC4132b {
        public C0658d() {
        }

        @Override // p067e.p103c.p104a.p108f.GraphVerifyCodeDialog.AbstractC4132b
        /* renamed from: a */
        public void mo9915a(String str) {
            HttpUtil.m9701d(RegisterOrLoginActivity.this.f705l, RegisterOrLoginActivity.this.f706m, str, RegisterOrLoginActivity.this.f711r);
        }
    }

    /* renamed from: com.blmvl.blvl.activity.RegisterOrLoginActivity$e */
    /* loaded from: classes.dex */
    public class C0659e extends HttpCallback {
        public C0659e() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            DialogUtil.m9459a(RegisterOrLoginActivity.this.f703j);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(RegisterOrLoginActivity.this.f703j);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(RegisterOrLoginActivity.this, str);
            } else {
                ToastUtil.m9102c(RegisterOrLoginActivity.this, CustomWordUtil.m9463a((int) R.string.login_fail));
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(RegisterOrLoginActivity.this.f703j);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            RegisterOrLoginActivity.this.m20952N();
        }
    }

    /* renamed from: com.blmvl.blvl.activity.RegisterOrLoginActivity$f */
    /* loaded from: classes.dex */
    public class C0660f extends CommonCallback<UserBean> {
        public C0660f() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(UserBean userBean) {
            DialogUtil.m9459a(RegisterOrLoginActivity.this.f703j);
            if (userBean != null) {
                EventBus.m309d().m320a(new RegSuccessEvent());
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ int m20943b(RegisterOrLoginActivity registerOrLoginActivity) {
        int i = registerOrLoginActivity.f700g;
        registerOrLoginActivity.f700g = i - 1;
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
    public final void m20953G() {
        this.f699f.setEnabled(!TextUtils.isEmpty(this.f695b.getText().toString().trim()) && !TextUtils.isEmpty(this.f696c.getText().toString().trim()));
    }

    /* renamed from: N */
    public final void m20952N() {
        HttpUtil.m9737b(new C0660f());
    }

    /* renamed from: Q */
    public final void m20951Q() {
        this.f695b.requestFocus();
        this.f703j = DialogUtil.m9456a(this, CustomWordUtil.m9463a((int) R.string.str_getting));
        DialogUtil.m9457a(this, this.f703j);
        HttpUtil.m9701d(this.f705l, this.f706m, "", this.f711r);
    }

    /* renamed from: R */
    public final void m20950R() {
        try {
            if (TextUtils.isEmpty(this.f706m)) {
                ToastUtil.m9102c(this, CustomWordUtil.m9463a((int) R.string.str_input_phone_hint));
                return;
            }
            String trim = this.f695b.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                this.f695b.setError(CustomWordUtil.m9463a((int) R.string.str_input_code_hint));
                this.f695b.requestFocus();
                return;
            }
            String trim2 = this.f696c.getText().toString().trim();
            if (TextUtils.isEmpty(trim2)) {
                this.f696c.setError(CustomWordUtil.m9463a((int) R.string.reg_input_pwd_1));
                this.f696c.requestFocus();
                return;
            }
            String trim3 = this.f697d.getText().toString().trim();
            this.f703j = DialogUtil.m9456a(this, CustomWordUtil.m9463a((int) R.string.login_ing));
            DialogUtil.m9457a(this, this.f703j);
            m20944a(this.f705l, this.f706m, trim, trim2, trim3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: U */
    public final void m20949U() {
        DialogUtil.m9457a(this, new GraphVerifyCodeDialog(this, new C0658d()));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.m309d().m308d(this);
        HttpUtil.m9735b("getRegisterCode");
        HttpUtil.m9735b("register");
        HttpUtil.m9735b("getBaseInfo");
        Handler handler = this.f709p;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f709p = null;
        }
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onRegSuccessEvent(RegSuccessEvent regSuccessEvent) {
        ToastUtil.m9102c(this, getResources().getString(R.string.login_success));
        finish();
    }

    public void registerClick(View view) {
        if (view.getId() == R.id.btn_code) {
            m20951Q();
        } else if (view.getId() == R.id.btn_register) {
            m20950R();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_register_or_login;
    }

    /* renamed from: a */
    public static void m20948a(Context context, String str, String str2) {
        Intent intent = new Intent(context, RegisterOrLoginActivity.class);
        intent.putExtra("phone_num", str2);
        intent.putExtra("country_code", str);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        this.f706m = getIntent().getStringExtra("phone_num");
        this.f705l = getIntent().getStringExtra("country_code");
        if (TextUtils.isEmpty(this.f706m) || TextUtils.isEmpty(this.f705l)) {
            finish();
            return;
        }
        this.f695b = (EditText) findViewById(R.id.edit_code);
        this.f696c = (EditText) findViewById(R.id.edit_password);
        this.f697d = (EditText) findViewById(R.id.edit_invite_code);
        this.f698e = (TextView) findViewById(R.id.btn_code);
        this.f698e.setEnabled(!TextUtils.isEmpty(this.f706m));
        this.f699f = findViewById(R.id.btn_register);
        this.f701h = CustomWordUtil.m9463a((int) R.string.reg_get_code);
        this.f702i = CustomWordUtil.m9463a((int) R.string.str_get_code_again);
        this.f695b.addTextChangedListener(this.f710q);
        this.f696c.addTextChangedListener(this.f710q);
        this.f704k = (ImageView) findViewById(R.id.img_close);
        this.f704k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterOrLoginActivity.this.m20947a(view);
            }
        });
        this.f707n = (RoundedImageView) findViewById(R.id.img_avatar);
        ImgLoader.m9426b(this, AppUser.getInstance().getUser().getAvatar_url(), this.f707n);
        this.f708o = (TextView) findViewById(R.id.tv_register_tips);
        this.f708o.setText("歡迎來到菠蘿視頻");
        EventBus.m309d().m310c(this);
        LogUtil.m9410a("BL_REGISTER_OR_LOGIN_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m20947a(View view) {
        finish();
    }

    /* renamed from: a */
    public final void m20944a(String str, String str2, String str3, String str4, String str5) {
        HttpUtil.m9746a(str, str2, str3, str4, str5, new C0659e());
    }
}
