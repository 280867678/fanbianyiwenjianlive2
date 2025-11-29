package com.limit.cache.p348ui.page.mine.pwd;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.EventType;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.widget.C3412i;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.bean.SmsCode;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5658e0;
import com.limit.cache.p346h.C5677p;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7607o;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity */
/* loaded from: classes.dex */
public final class ForgotPwdSmsActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private CountDownTimer f24814u;

    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$a */
    /* loaded from: classes.dex */
    public static final class C6262a extends AbstractC5583c<SmsCode> {

        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$a$a */
        /* loaded from: classes.dex */
        public static final class CountDownTimerC6263a extends CountDownTimer {

            /* renamed from: a */
            final /* synthetic */ ForgotPwdSmsActivity f24816a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            CountDownTimerC6263a(ForgotPwdSmsActivity forgotPwdSmsActivity, long j) {
                super(j, 1000L);
                this.f24816a = forgotPwdSmsActivity;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                ForgotPwdSmsActivity forgotPwdSmsActivity = this.f24816a;
                int i = R$id.tv_request_code;
                TextView textView = (TextView) forgotPwdSmsActivity.findViewById(i);
                C7603l.m1982c(textView);
                textView.setEnabled(true);
                TextView textView2 = (TextView) this.f24816a.findViewById(i);
                C7603l.m1982c(textView2);
                textView2.setText(this.f24816a.getResources().getString(R.string.re_request_code));
            }

            @Override // android.os.CountDownTimer
            @SuppressLint({"SetTextI18n"})
            public void onTick(long j) {
                TextView textView = (TextView) this.f24816a.findViewById(R$id.tv_request_code);
                if (textView == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(j / ((long) IjkMediaCodecInfo.RANK_MAX));
                sb.append('S');
                textView.setText(sb.toString());
            }
        }

        C6262a() {
            super(ForgotPwdSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            TextView textView = (TextView) ForgotPwdSmsActivity.this.findViewById(R$id.tv_request_code);
            C7603l.m1982c(textView);
            textView.setEnabled(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(SmsCode smsCode) {
            EditText editText = (EditText) ForgotPwdSmsActivity.this.findViewById(R$id.et_ver_code);
            C7603l.m1982c(editText);
            editText.setText(smsCode == null ? null : smsCode.getCode());
            ForgotPwdSmsActivity.this.f24814u = new CountDownTimerC6263a(ForgotPwdSmsActivity.this, 60000L);
            CountDownTimer countDownTimer = ForgotPwdSmsActivity.this.f24814u;
            if (countDownTimer != null) {
                countDownTimer.start();
            }
            C1467b0.m21713e(ForgotPwdSmsActivity.this, "验证码已经发送,请注意查收");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$b */
    /* loaded from: classes.dex */
    public static final class C6264b extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C6265a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f24818b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6265a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f24818b = forgotPwdSmsActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m5959d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m5959d(Editable editable) {
                C7603l.m1980e(editable, "it");
                this.f24818b.m5962b1();
            }
        }

        C6264b() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m5960d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m5960d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6265a(ForgotPwdSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$c */
    /* loaded from: classes.dex */
    public static final class C6266c extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C6267a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f24820b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6267a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f24820b = forgotPwdSmsActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m5957d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m5957d(Editable editable) {
                C7603l.m1980e(editable, "it");
                this.f24820b.m5962b1();
            }
        }

        C6266c() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m5958d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m5958d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6267a(ForgotPwdSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$d */
    /* loaded from: classes.dex */
    public static final class C6268d extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C6269a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f24822b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6269a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f24822b = forgotPwdSmsActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m5955d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m5955d(Editable editable) {
                C7603l.m1980e(editable, "it");
                this.f24822b.m5962b1();
            }
        }

        C6268d() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m5956d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m5956d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6269a(ForgotPwdSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$e */
    /* loaded from: classes.dex */
    public static final class C6270e extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$e$a */
        /* loaded from: classes.dex */
        public static final class C6271a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f24824b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6271a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f24824b = forgotPwdSmsActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m5953d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m5953d(Editable editable) {
                C7603l.m1980e(editable, "it");
                this.f24824b.m5962b1();
            }
        }

        C6270e() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m5954d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m5954d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6271a(ForgotPwdSmsActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$f */
    /* loaded from: classes.dex */
    public static final class C6272f extends AbstractC5583c<Object> {
        C6272f() {
            super(ForgotPwdSmsActivity.this, true);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C1467b0.m21713e(ForgotPwdSmsActivity.this, "密码修改成功");
            C8162c.m177c().m168l(new UpdateUserClearInfoEvent());
            C8162c.m177c().m168l(EventType.EVENT_REFRESH_OB_AMOUNT);
            ForgotPwdSmsActivity.this.setResult(-1);
            ForgotPwdSmsActivity.this.finish();
        }
    }

    /* renamed from: T0 */
    private final void m5970T0(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C1467b0.m21713e(this, "手机号不能为空");
        } else if (!C1478j.m21682l(str2)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5594i.m7839b().m7865u(str, str2, 1).m2583k(C1493w.m21634f(this)).mo2505d(new C6262a());
        }
    }

    /* renamed from: U0 */
    private final void m5969U0() {
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_request_code)).setOnClickListener(this);
        final C7607o c7607o = new C7607o();
        ((ImageView) findViewById(R$id.iv_forget_pwd_sms_new)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForgotPwdSmsActivity.m5968V0(C7607o.this, this, view);
            }
        });
        final C7607o c7607o2 = new C7607o();
        ((ImageView) findViewById(R$id.iv_forget_pwd_sms_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForgotPwdSmsActivity.m5967W0(C7607o.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final void m5968V0(C7607o c7607o, ForgotPwdSmsActivity forgotPwdSmsActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7603l.m1980e(c7607o, "$isEyeOpenNew");
        C7603l.m1980e(forgotPwdSmsActivity, "this$0");
        if (c7607o.f29958a) {
            ((ImageView) forgotPwdSmsActivity.findViewById(R$id.iv_forget_pwd_sms_new)).setImageResource(R.drawable.icon_eye_close);
            editText = (EditText) forgotPwdSmsActivity.findViewById(R$id.et_pwd_new);
            hideReturnsTransformationMethod = PasswordTransformationMethod.getInstance();
        } else {
            ((ImageView) forgotPwdSmsActivity.findViewById(R$id.iv_forget_pwd_sms_new)).setImageResource(R.drawable.icon_eye);
            editText = (EditText) forgotPwdSmsActivity.findViewById(R$id.et_pwd_new);
            hideReturnsTransformationMethod = HideReturnsTransformationMethod.getInstance();
        }
        editText.setTransformationMethod(hideReturnsTransformationMethod);
        int i = R$id.et_pwd_new;
        ((EditText) forgotPwdSmsActivity.findViewById(i)).setSelection(((EditText) forgotPwdSmsActivity.findViewById(i)).length());
        c7607o.f29958a = !c7607o.f29958a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public static final void m5967W0(C7607o c7607o, ForgotPwdSmsActivity forgotPwdSmsActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7603l.m1980e(c7607o, "$isEyeOpenConfirm");
        C7603l.m1980e(forgotPwdSmsActivity, "this$0");
        if (c7607o.f29958a) {
            ((ImageView) forgotPwdSmsActivity.findViewById(R$id.iv_forget_pwd_sms_confirm)).setImageResource(R.drawable.icon_eye_close);
            editText = (EditText) forgotPwdSmsActivity.findViewById(R$id.et_pwd_confirm);
            hideReturnsTransformationMethod = PasswordTransformationMethod.getInstance();
        } else {
            ((ImageView) forgotPwdSmsActivity.findViewById(R$id.iv_forget_pwd_sms_confirm)).setImageResource(R.drawable.icon_eye);
            editText = (EditText) forgotPwdSmsActivity.findViewById(R$id.et_pwd_confirm);
            hideReturnsTransformationMethod = HideReturnsTransformationMethod.getInstance();
        }
        editText.setTransformationMethod(hideReturnsTransformationMethod);
        int i = R$id.et_pwd_confirm;
        ((EditText) forgotPwdSmsActivity.findViewById(i)).setSelection(((EditText) forgotPwdSmsActivity.findViewById(i)).length());
        c7607o.f29958a = !c7607o.f29958a;
    }

    /* renamed from: X0 */
    private final void m5966X0() {
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7603l.m1981d(editText, "et_number");
        C5677p.m7644b(editText, new C6264b());
        EditText editText2 = (EditText) findViewById(R$id.et_ver_code);
        C7603l.m1981d(editText2, "et_ver_code");
        C5677p.m7644b(editText2, new C6266c());
        EditText editText3 = (EditText) findViewById(R$id.et_pwd_new);
        C7603l.m1981d(editText3, "et_pwd_new");
        C5677p.m7644b(editText3, new C6268d());
        EditText editText4 = (EditText) findViewById(R$id.et_pwd_confirm);
        C7603l.m1981d(editText4, "et_pwd_confirm");
        C5677p.m7644b(editText4, new C6270e());
    }

    /* renamed from: a1 */
    private final void m5963a1(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.login_phone_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.vercode_is_empty));
        } else if (!C1478j.m21682l(str)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.login_phone_incorrect));
        } else if (TextUtils.isEmpty(str3)) {
            C1467b0.m21713e(this, "新密码不能为空");
        } else if (TextUtils.isEmpty(str4)) {
            C1467b0.m21713e(this, "确认密码不能为空");
        } else if (str3.length() < 4) {
            C1467b0.m21713e(this, getString(R.string.pwd_not_rule));
        } else if (str4.length() < 4) {
            C1467b0.m21713e(this, getString(R.string.pwd_not_rule));
        } else if (!C7603l.m1984a(str3, str4)) {
            C1467b0.m21713e(this, getString(R.string.pwd_inconsistent));
        } else {
            C5594i.m7839b().m7927X0(str, str2, str3, str4).m2583k(C1493w.m21634f(this)).mo2505d(new C6272f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public final void m5962b1() {
        Editable text = ((EditText) findViewById(R$id.et_number)).getText();
        C7603l.m1981d(text, "et_number.text");
        if (!(text.length() == 0)) {
            Editable text2 = ((EditText) findViewById(R$id.et_ver_code)).getText();
            C7603l.m1981d(text2, "et_ver_code.text");
            if (!(text2.length() == 0)) {
                Editable text3 = ((EditText) findViewById(R$id.et_pwd_new)).getText();
                C7603l.m1981d(text3, "et_pwd_new.text");
                if (!(text3.length() == 0)) {
                    Editable text4 = ((EditText) findViewById(R$id.et_pwd_confirm)).getText();
                    C7603l.m1981d(text4, "et_pwd_confirm.text");
                    if (!(text4.length() == 0)) {
                        int i = R$id.btn_login;
                        Button button = (Button) findViewById(i);
                        C7603l.m1982c(button);
                        button.setEnabled(true);
                        Button button2 = (Button) findViewById(i);
                        C7603l.m1982c(button2);
                        button2.setClickable(true);
                        return;
                    }
                }
            }
        }
        int i2 = R$id.btn_login;
        Button button3 = (Button) findViewById(i2);
        C7603l.m1982c(button3);
        button3.setEnabled(false);
        Button button4 = (Button) findViewById(i2);
        C7603l.m1982c(button4);
        button4.setClickable(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        if (!C3412i.m15482a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.btn_login) {
            m5963a1(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_ver_code)).getText().toString(), ((EditText) findViewById(R$id.et_pwd_new)).getText().toString(), ((EditText) findViewById(R$id.et_pwd_confirm)).getText().toString());
        } else if (id != R.id.tv_request_code) {
        } else {
            TextView textView = (TextView) findViewById(R$id.tv_request_code);
            C7603l.m1982c(textView);
            if (!C7603l.m1984a(textView.getText(), "获取验证码")) {
                return;
            }
            EditText editText = (EditText) findViewById(R$id.et_number);
            C7603l.m1982c(editText);
            m5970T0("86", editText.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_forget_pwd_sms);
        m15552L0(findViewById(R.id.toolbar));
        m5966X0();
        m15548P0("忘记密码");
        m5969U0();
    }
}
