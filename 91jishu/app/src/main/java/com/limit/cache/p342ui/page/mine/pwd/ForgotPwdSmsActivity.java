package com.limit.cache.p342ui.page.mine.pwd;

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
import com.basics.frame.widget.C3341f;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.bean.SmsCode;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p340h.C5554z;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6475am;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7265o;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity */
/* loaded from: classes.dex */
public final class ForgotPwdSmsActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private CountDownTimer f24166u;

    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$a */
    /* loaded from: classes.dex */
    public static final class C5969a extends AbstractC5471c<SmsCode> {

        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$a$a */
        /* loaded from: classes.dex */
        public static final class CountDownTimerC5970a extends CountDownTimer {

            /* renamed from: a */
            final /* synthetic */ ForgotPwdSmsActivity f24168a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            CountDownTimerC5970a(ForgotPwdSmsActivity forgotPwdSmsActivity, long j) {
                super(j, 1000L);
                this.f24168a = forgotPwdSmsActivity;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                ForgotPwdSmsActivity forgotPwdSmsActivity = this.f24168a;
                int i = R$id.tv_request_code;
                TextView textView = (TextView) forgotPwdSmsActivity.findViewById(i);
                C7261l.m1865c(textView);
                textView.setEnabled(true);
                TextView textView2 = (TextView) this.f24168a.findViewById(i);
                C7261l.m1865c(textView2);
                textView2.setText(this.f24168a.getResources().getString(R.string.re_request_code));
            }

            @Override // android.os.CountDownTimer
            @SuppressLint({"SetTextI18n"})
            public void onTick(long j) {
                TextView textView = (TextView) this.f24168a.findViewById(R$id.tv_request_code);
                if (textView == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(j / ((long) IjkMediaCodecInfo.RANK_MAX));
                sb.append('S');
                textView.setText(sb.toString());
            }
        }

        C5969a() {
            super(ForgotPwdSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            TextView textView = (TextView) ForgotPwdSmsActivity.this.findViewById(R$id.tv_request_code);
            C7261l.m1865c(textView);
            textView.setEnabled(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(SmsCode smsCode) {
            EditText editText = (EditText) ForgotPwdSmsActivity.this.findViewById(R$id.et_ver_code);
            C7261l.m1865c(editText);
            editText.setText(smsCode == null ? null : smsCode.getCode());
            ForgotPwdSmsActivity.this.f24166u = new CountDownTimerC5970a(ForgotPwdSmsActivity.this, 60000L);
            CountDownTimer countDownTimer = ForgotPwdSmsActivity.this.f24166u;
            if (countDownTimer != null) {
                countDownTimer.start();
            }
            C1483z.m20581e(ForgotPwdSmsActivity.this, "验证码已经发送,请注意查收");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$b */
    /* loaded from: classes.dex */
    public static final class C5971b extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C5972a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f24170b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5972a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f24170b = forgotPwdSmsActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m5693d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m5693d(Editable editable) {
                C7261l.m1863e(editable, "it");
                this.f24170b.m5696R0();
            }
        }

        C5971b() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m5694d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m5694d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C5972a(ForgotPwdSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$c */
    /* loaded from: classes.dex */
    public static final class C5973c extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C5974a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f24172b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5974a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f24172b = forgotPwdSmsActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m5691d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m5691d(Editable editable) {
                C7261l.m1863e(editable, "it");
                this.f24172b.m5696R0();
            }
        }

        C5973c() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m5692d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m5692d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C5974a(ForgotPwdSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$d */
    /* loaded from: classes.dex */
    public static final class C5975d extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C5976a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f24174b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5976a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f24174b = forgotPwdSmsActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m5689d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m5689d(Editable editable) {
                C7261l.m1863e(editable, "it");
                this.f24174b.m5696R0();
            }
        }

        C5975d() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m5690d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m5690d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C5976a(ForgotPwdSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$e */
    /* loaded from: classes.dex */
    public static final class C5977e extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$e$a */
        /* loaded from: classes.dex */
        public static final class C5978a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ ForgotPwdSmsActivity f24176b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5978a(ForgotPwdSmsActivity forgotPwdSmsActivity) {
                super(1);
                this.f24176b = forgotPwdSmsActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m5687d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m5687d(Editable editable) {
                C7261l.m1863e(editable, "it");
                this.f24176b.m5696R0();
            }
        }

        C5977e() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m5688d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m5688d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C5978a(ForgotPwdSmsActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.pwd.ForgotPwdSmsActivity$f */
    /* loaded from: classes.dex */
    public static final class C5979f extends AbstractC5471c<Object> {
        C5979f() {
            super(ForgotPwdSmsActivity.this, true);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            C1483z.m20581e(ForgotPwdSmsActivity.this, "密码修改成功");
            C7786c.m177c().m168l(new UpdateUserClearInfoEvent());
            C7786c.m177c().m168l(EventType.EVENT_REFRESH_OB_AMOUNT);
            ForgotPwdSmsActivity.this.setResult(-1);
            ForgotPwdSmsActivity.this.finish();
        }
    }

    /* renamed from: J0 */
    private final void m5704J0(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C1483z.m20581e(this, "手机号不能为空");
        } else if (!C1462i.m20665h(str2)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5482i.m7101b().m7133r(str, str2, 1).m2454k(C1477v.m20621f(this)).mo2376d(new C5969a());
        }
    }

    /* renamed from: K0 */
    private final void m5703K0() {
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_request_code)).setOnClickListener(this);
        final C7265o c7265o = new C7265o();
        ((ImageView) findViewById(R$id.iv_forget_pwd_sms_new)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForgotPwdSmsActivity.m5702L0(C7265o.this, this, view);
            }
        });
        final C7265o c7265o2 = new C7265o();
        ((ImageView) findViewById(R$id.iv_forget_pwd_sms_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForgotPwdSmsActivity.m5701M0(C7265o.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public static final void m5702L0(C7265o c7265o, ForgotPwdSmsActivity forgotPwdSmsActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7261l.m1863e(c7265o, "$isEyeOpenNew");
        C7261l.m1863e(forgotPwdSmsActivity, "this$0");
        if (c7265o.f29200a) {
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
        c7265o.f29200a = !c7265o.f29200a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m5701M0(C7265o c7265o, ForgotPwdSmsActivity forgotPwdSmsActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7261l.m1863e(c7265o, "$isEyeOpenConfirm");
        C7261l.m1863e(forgotPwdSmsActivity, "this$0");
        if (c7265o.f29200a) {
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
        c7265o.f29200a = !c7265o.f29200a;
    }

    /* renamed from: N0 */
    private final void m5700N0() {
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7261l.m1864d(editText, "et_number");
        C5534k.m6989b(editText, new C5971b());
        EditText editText2 = (EditText) findViewById(R$id.et_ver_code);
        C7261l.m1864d(editText2, "et_ver_code");
        C5534k.m6989b(editText2, new C5973c());
        EditText editText3 = (EditText) findViewById(R$id.et_pwd_new);
        C7261l.m1864d(editText3, "et_pwd_new");
        C5534k.m6989b(editText3, new C5975d());
        EditText editText4 = (EditText) findViewById(R$id.et_pwd_confirm);
        C7261l.m1864d(editText4, "et_pwd_confirm");
        C5534k.m6989b(editText4, new C5977e());
    }

    /* renamed from: Q0 */
    private final void m5697Q0(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.login_phone_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.vercode_is_empty));
        } else if (!C1462i.m20665h(str)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.login_phone_incorrect));
        } else if (TextUtils.isEmpty(str3)) {
            C1483z.m20581e(this, "新密码不能为空");
        } else if (TextUtils.isEmpty(str4)) {
            C1483z.m20581e(this, "确认密码不能为空");
        } else if (str3.length() < 4) {
            C1483z.m20581e(this, getString(R.string.pwd_not_rule));
        } else if (str4.length() < 4) {
            C1483z.m20581e(this, getString(R.string.pwd_not_rule));
        } else if (!C7261l.m1867a(str3, str4)) {
            C1483z.m20581e(this, getString(R.string.pwd_inconsistent));
        } else {
            C5482i.m7101b().m7210B0(str, str2, str3, str4).m2454k(C1477v.m20621f(this)).mo2376d(new C5979f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public final void m5696R0() {
        Editable text = ((EditText) findViewById(R$id.et_number)).getText();
        C7261l.m1864d(text, "et_number.text");
        if (!(text.length() == 0)) {
            Editable text2 = ((EditText) findViewById(R$id.et_ver_code)).getText();
            C7261l.m1864d(text2, "et_ver_code.text");
            if (!(text2.length() == 0)) {
                Editable text3 = ((EditText) findViewById(R$id.et_pwd_new)).getText();
                C7261l.m1864d(text3, "et_pwd_new.text");
                if (!(text3.length() == 0)) {
                    Editable text4 = ((EditText) findViewById(R$id.et_pwd_confirm)).getText();
                    C7261l.m1864d(text4, "et_pwd_confirm.text");
                    if (!(text4.length() == 0)) {
                        int i = R$id.btn_login;
                        Button button = (Button) findViewById(i);
                        C7261l.m1865c(button);
                        button.setEnabled(true);
                        Button button2 = (Button) findViewById(i);
                        C7261l.m1865c(button2);
                        button2.setClickable(true);
                        return;
                    }
                }
            }
        }
        int i2 = R$id.btn_login;
        Button button3 = (Button) findViewById(i2);
        C7261l.m1865c(button3);
        button3.setEnabled(false);
        Button button4 = (Button) findViewById(i2);
        C7261l.m1865c(button4);
        button4.setClickable(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        if (!C3341f.m14558a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.btn_login) {
            m5697Q0(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_ver_code)).getText().toString(), ((EditText) findViewById(R$id.et_pwd_new)).getText().toString(), ((EditText) findViewById(R$id.et_pwd_confirm)).getText().toString());
        } else if (id != R.id.tv_request_code) {
        } else {
            TextView textView = (TextView) findViewById(R$id.tv_request_code);
            C7261l.m1865c(textView);
            if (!C7261l.m1867a(textView.getText(), "获取验证码")) {
                return;
            }
            EditText editText = (EditText) findViewById(R$id.et_number);
            C7261l.m1865c(editText);
            m5704J0("86", editText.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_forget_pwd_sms);
        m14616B0(findViewById(R.id.toolbar));
        m5700N0();
        m14612F0("忘记密码");
        m5703K0();
    }
}
