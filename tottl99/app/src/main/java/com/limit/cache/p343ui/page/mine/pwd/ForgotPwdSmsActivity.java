package com.limit.cache.p343ui.page.mine.pwd;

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
import com.basics.frame.widget.C3323f;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.bean.SmsCode;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p341h.C5528z;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6448am;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7238o;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity */
/* loaded from: classes.dex */
public final class ForgotPwdSmsActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private CountDownTimer f22014u;

    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$a */
    /* loaded from: classes.dex */
    public static final class C5942a extends AbstractC5445c<SmsCode> {

        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$a$a */
        /* loaded from: classes.dex */
        public static final class CountDownTimerC5943a extends CountDownTimer {

            /* renamed from: a */
            final /* synthetic */ ForgotPwdSmsActivity f22016a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            CountDownTimerC5943a(ForgotPwdSmsActivity forgotPwdSmsActivity, long j) {
                super(j, 1000L);
                this.f22016a = forgotPwdSmsActivity;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                ForgotPwdSmsActivity forgotPwdSmsActivity = this.f22016a;
                int i = R$id.tv_request_code;
                TextView textView = (TextView) forgotPwdSmsActivity.findViewById(i);
                C7234l.m30615c(textView);
                textView.setEnabled(true);
                TextView textView2 = (TextView) this.f22016a.findViewById(i);
                C7234l.m30615c(textView2);
                textView2.setText(this.f22016a.getResources().getString(R.string.re_request_code));
            }

            @Override // android.os.CountDownTimer
            @SuppressLint({"SetTextI18n"})
            public void onTick(long j) {
                TextView textView = (TextView) this.f22016a.findViewById(R$id.tv_request_code);
                if (textView == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(j / ((long) IjkMediaCodecInfo.RANK_MAX));
                sb.append('S');
                textView.setText(sb.toString());
            }
        }

        C5942a() {
            super(ForgotPwdSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            TextView textView = (TextView) ForgotPwdSmsActivity.this.findViewById(R$id.tv_request_code);
            C7234l.m30615c(textView);
            textView.setEnabled(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(SmsCode smsCode) {
            EditText editText = (EditText) ForgotPwdSmsActivity.this.findViewById(R$id.et_ver_code);
            C7234l.m30615c(editText);
            editText.setText(smsCode == null ? null : smsCode.getCode());
            ForgotPwdSmsActivity.this.f22014u = new CountDownTimerC5943a(ForgotPwdSmsActivity.this, 60000L);
            CountDownTimer countDownTimer = ForgotPwdSmsActivity.this.f22014u;
            if (countDownTimer != null) {
                countDownTimer.start();
            }
            C1465z.m7463e(ForgotPwdSmsActivity.this, "验证码已经发送,请注意查收");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$b */
    /* loaded from: classes.dex */
    public static final class C5944b extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C5945a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f22018b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5945a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f22018b = forgotPwdSmsActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21649d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21649d(Editable editable) {
                C7234l.m30617e(editable, "it");
                this.f22018b.m26122R0();
            }
        }

        C5944b() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21648d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21648d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5945a(ForgotPwdSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$c */
    /* loaded from: classes.dex */
    public static final class C5946c extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C5947a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f22020b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5947a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f22020b = forgotPwdSmsActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21651d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21651d(Editable editable) {
                C7234l.m30617e(editable, "it");
                this.f22020b.m26122R0();
            }
        }

        C5946c() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21650d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21650d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5947a(ForgotPwdSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$d */
    /* loaded from: classes.dex */
    public static final class C5948d extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C5949a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f22022b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5949a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f22022b = forgotPwdSmsActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21653d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21653d(Editable editable) {
                C7234l.m30617e(editable, "it");
                this.f22022b.m26122R0();
            }
        }

        C5948d() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21652d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21652d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5949a(ForgotPwdSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$e */
    /* loaded from: classes.dex */
    public static final class C5950e extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$e$a */
        /* loaded from: classes.dex */
        public static final class C5951a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f22024b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5951a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f22024b = forgotPwdSmsActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21655d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21655d(Editable editable) {
                C7234l.m30617e(editable, "it");
                this.f22024b.m26122R0();
            }
        }

        C5950e() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21654d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21654d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5951a(ForgotPwdSmsActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$f */
    /* loaded from: classes.dex */
    public static final class C5952f extends AbstractC5445c<Object> {
        C5952f() {
            super(ForgotPwdSmsActivity.this, true);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            C1465z.m7463e(ForgotPwdSmsActivity.this, "密码修改成功");
            C7759c.m32683c().mo26425l(new UpdateUserClearInfoEvent());
            C7759c.m32683c().mo26425l(EventType.EVENT_REFRESH_OB_AMOUNT);
            ForgotPwdSmsActivity.this.setResult(-1);
            ForgotPwdSmsActivity.this.finish();
        }
    }

    /* renamed from: J0 */
    private final void m26114J0(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C1465z.m7463e(this, "手机号不能为空");
        } else if (!C1444i.m7375h(str2)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5456i.m24297b().mo21058r(str, str2, 1).mo24599k(C1459v.m7424f(this)).mo24598d(new C5942a());
        }
    }

    /* renamed from: K0 */
    private final void m26115K0() {
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_request_code)).setOnClickListener(this);
        final C7238o c7238o = new C7238o();
        ((ImageView) findViewById(R$id.iv_forget_pwd_sms_new)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForgotPwdSmsActivity.m26116L0(C7238o.this, this, view);
            }
        });
        final C7238o c7238o2 = new C7238o();
        ((ImageView) findViewById(R$id.iv_forget_pwd_sms_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForgotPwdSmsActivity.m26117M0(C7238o.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public static final void m26116L0(C7238o c7238o, ForgotPwdSmsActivity forgotPwdSmsActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7234l.m30617e(c7238o, "$isEyeOpenNew");
        C7234l.m30617e(forgotPwdSmsActivity, "this$0");
        if (c7238o.f26351a) {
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
        c7238o.f26351a = !c7238o.f26351a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m26117M0(C7238o c7238o, ForgotPwdSmsActivity forgotPwdSmsActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7234l.m30617e(c7238o, "$isEyeOpenConfirm");
        C7234l.m30617e(forgotPwdSmsActivity, "this$0");
        if (c7238o.f26351a) {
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
        c7238o.f26351a = !c7238o.f26351a;
    }

    /* renamed from: N0 */
    private final void m26118N0() {
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7234l.m30616d(editText, "et_number");
        C5508k.m24452b(editText, new C5944b());
        EditText editText2 = (EditText) findViewById(R$id.et_ver_code);
        C7234l.m30616d(editText2, "et_ver_code");
        C5508k.m24452b(editText2, new C5946c());
        EditText editText3 = (EditText) findViewById(R$id.et_pwd_new);
        C7234l.m30616d(editText3, "et_pwd_new");
        C5508k.m24452b(editText3, new C5948d());
        EditText editText4 = (EditText) findViewById(R$id.et_pwd_confirm);
        C7234l.m30616d(editText4, "et_pwd_confirm");
        C5508k.m24452b(editText4, new C5950e());
    }

    /* renamed from: Q0 */
    private final void m26121Q0(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.login_phone_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.vercode_is_empty));
        } else if (!C1444i.m7375h(str)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.login_phone_incorrect));
        } else if (TextUtils.isEmpty(str3)) {
            C1465z.m7463e(this, "新密码不能为空");
        } else if (TextUtils.isEmpty(str4)) {
            C1465z.m7463e(this, "确认密码不能为空");
        } else if (str3.length() < 4) {
            C1465z.m7463e(this, getString(R.string.pwd_not_rule));
        } else if (str4.length() < 4) {
            C1465z.m7463e(this, getString(R.string.pwd_not_rule));
        } else if (!C7234l.m30613a(str3, str4)) {
            C1465z.m7463e(this, getString(R.string.pwd_inconsistent));
        } else {
            C5456i.m24297b().mo20981B0(str, str2, str3, str4).mo24599k(C1459v.m7424f(this)).mo24598d(new C5952f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public final void m26122R0() {
        Editable text = ((EditText) findViewById(R$id.et_number)).getText();
        C7234l.m30616d(text, "et_number.text");
        if (!(text.length() == 0)) {
            Editable text2 = ((EditText) findViewById(R$id.et_ver_code)).getText();
            C7234l.m30616d(text2, "et_ver_code.text");
            if (!(text2.length() == 0)) {
                Editable text3 = ((EditText) findViewById(R$id.et_pwd_new)).getText();
                C7234l.m30616d(text3, "et_pwd_new.text");
                if (!(text3.length() == 0)) {
                    Editable text4 = ((EditText) findViewById(R$id.et_pwd_confirm)).getText();
                    C7234l.m30616d(text4, "et_pwd_confirm.text");
                    if (!(text4.length() == 0)) {
                        int i = R$id.btn_login;
                        Button button = (Button) findViewById(i);
                        C7234l.m30615c(button);
                        button.setEnabled(true);
                        Button button2 = (Button) findViewById(i);
                        C7234l.m30615c(button2);
                        button2.setClickable(true);
                        return;
                    }
                }
            }
        }
        int i2 = R$id.btn_login;
        Button button3 = (Button) findViewById(i2);
        C7234l.m30615c(button3);
        button3.setEnabled(false);
        Button button4 = (Button) findViewById(i2);
        C7234l.m30615c(button4);
        button4.setClickable(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        if (!C3323f.m15249a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.btn_login) {
            m26121Q0(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_ver_code)).getText().toString(), ((EditText) findViewById(R$id.et_pwd_new)).getText().toString(), ((EditText) findViewById(R$id.et_pwd_confirm)).getText().toString());
        } else if (id != R.id.tv_request_code) {
        } else {
            TextView textView = (TextView) findViewById(R$id.tv_request_code);
            C7234l.m30615c(textView);
            if (!C7234l.m30613a(textView.getText(), "获取验证码")) {
                return;
            }
            EditText editText = (EditText) findViewById(R$id.et_number);
            C7234l.m30615c(editText);
            m26114J0("86", editText.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_forget_pwd_sms);
        mo12187B0(findViewById(R.id.toolbar));
        m26118N0();
        mo12190F0("忘记密码");
        m26115K0();
    }
}
