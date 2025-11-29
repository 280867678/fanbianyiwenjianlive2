package com.limit.cache.p343ui.page.login;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.basics.frame.widget.C3323f;
import com.basics.frame.widget.DialogC3330k;
import com.gyf.immersionbar.C5062h;
import com.gyf.immersionbar.EnumC5054b;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.bean.SmsCode;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p341h.C5528z;
import com.limit.cache.p343ui.page.main.WebViewHtmlDataActivity;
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
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity */
/* loaded from: classes.dex */
public final class LoginKmSmsActivity extends PlayerBaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private CountDownTimer f21609u;

    /* renamed from: v */
    private UserInfo f21610v;

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$a */
    /* loaded from: classes.dex */
    public static final class C5738a extends AbstractC5445c<SmsCode> {

        /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$a$a */
        /* loaded from: classes.dex */
        public static final class CountDownTimerC5739a extends CountDownTimer {

            /* renamed from: a */
            final /* synthetic */ LoginKmSmsActivity f21612a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            CountDownTimerC5739a(LoginKmSmsActivity loginKmSmsActivity, long j) {
                super(j, 1000L);
                this.f21612a = loginKmSmsActivity;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                LoginKmSmsActivity loginKmSmsActivity = this.f21612a;
                int i = R$id.tv_request_code;
                TextView textView = (TextView) loginKmSmsActivity.findViewById(i);
                if (textView != null) {
                    textView.setEnabled(true);
                }
                TextView textView2 = (TextView) this.f21612a.findViewById(i);
                if (textView2 == null) {
                    return;
                }
                textView2.setText(this.f21612a.getResources().getString(R.string.re_request_code));
            }

            @Override // android.os.CountDownTimer
            @SuppressLint({"SetTextI18n"})
            public void onTick(long j) {
                TextView textView = (TextView) this.f21612a.findViewById(R$id.tv_request_code);
                if (textView == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(j / ((long) IjkMediaCodecInfo.RANK_MAX));
                sb.append('S');
                textView.setText(sb.toString());
            }
        }

        C5738a() {
            super(LoginKmSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            TextView textView = (TextView) LoginKmSmsActivity.this.findViewById(R$id.tv_request_code);
            if (textView == null) {
                return;
            }
            textView.setEnabled(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(SmsCode smsCode) {
            EditText editText = (EditText) LoginKmSmsActivity.this.findViewById(R$id.et_ver_code);
            if (editText != null) {
                editText.setText(smsCode == null ? null : smsCode.getCode());
            }
            LoginKmSmsActivity.this.f21609u = new CountDownTimerC5739a(LoginKmSmsActivity.this, 60000L);
            CountDownTimer countDownTimer = LoginKmSmsActivity.this.f21609u;
            if (countDownTimer == null) {
                return;
            }
            countDownTimer.start();
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$b */
    /* loaded from: classes.dex */
    public static final class C5740b extends AbstractC5445c<UserInfo> {

        /* renamed from: e */
        final /* synthetic */ Integer f21614e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5740b(Integer num) {
            super(LoginKmSmsActivity.this, true);
            this.f21614e = num;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(UserInfo userInfo) {
            LoginKmSmsActivity.this.f21610v = userInfo;
            Integer num = this.f21614e;
            if (num != null && num.intValue() == 1) {
                LoginKmSmsActivity.this.m25365Y0();
            } else {
                LoginKmSmsActivity.this.m25355O0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$c */
    /* loaded from: classes.dex */
    public static final class C5741c extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C5742a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmSmsActivity f21616b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5742a(LoginKmSmsActivity loginKmSmsActivity) {
                super(1);
                this.f21616b = loginKmSmsActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21432d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21432d(Editable editable) {
                C7234l.m30617e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f21616b.findViewById(R$id.et_ver_code)).getText();
                    C7234l.m30616d(text, "et_ver_code.text");
                    if (!(text.length() == 0)) {
                        LoginKmSmsActivity loginKmSmsActivity = this.f21616b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmSmsActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f21616b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmSmsActivity loginKmSmsActivity2 = this.f21616b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmSmsActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f21616b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        C5741c() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21431d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21431d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5742a(LoginKmSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$d */
    /* loaded from: classes.dex */
    public static final class C5743d extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C5744a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmSmsActivity f21618b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5744a(LoginKmSmsActivity loginKmSmsActivity) {
                super(1);
                this.f21618b = loginKmSmsActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21434d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21434d(Editable editable) {
                C7234l.m30617e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f21618b.findViewById(R$id.et_number)).getText();
                    C7234l.m30616d(text, "et_number.text");
                    if (!(text.length() == 0)) {
                        LoginKmSmsActivity loginKmSmsActivity = this.f21618b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmSmsActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f21618b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmSmsActivity loginKmSmsActivity2 = this.f21618b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmSmsActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f21618b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        C5743d() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21433d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21433d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5744a(LoginKmSmsActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$e */
    /* loaded from: classes.dex */
    public static final class C5745e extends AbstractC5445c<Auth> {
        C5745e() {
            super(LoginKmSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Auth auth) {
            LoginKmActivity mo21418a = LoginKmActivity.f21596u.mo21418a();
            if (mo21418a != null) {
                mo21418a.finish();
            }
            ApplicationC5319b.f20658h.mo12212o(auth);
            LoginKmSmsActivity.this.m25354N0(auth == null ? null : Integer.valueOf(auth.getNew_vip()));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$f */
    /* loaded from: classes.dex */
    public static final class C5746f extends AbstractC5445c<HtmlEntiy> {
        C5746f() {
            super(LoginKmSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                LoginKmSmsActivity loginKmSmsActivity = LoginKmSmsActivity.this;
                WebViewHtmlDataActivity.m25855I0(loginKmSmsActivity, loginKmSmsActivity.getString(R.string.user_paper), C7234l.m30623k(htmlEntiy.getContent(), ""));
            }
        }
    }

    /* renamed from: M0 */
    private final void m25353M0(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C1465z.m7463e(this, "手机号不能为空");
        } else if (!C1444i.m7375h(str2)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5456i.m24297b().mo21058r(str, str2, 1).mo24599k(C1459v.m7424f(this)).mo24598d(new C5738a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public final void m25354N0(Integer num) {
        C5456i.m24297b().mo21020W().mo24599k(C1459v.m7424f(this)).mo24598d(new C5740b(num));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public final void m25355O0() {
        C5756e.f21633a.mo21450a(this.f21610v, this);
        C7759c.m32683c().mo26425l(new UpdateUserLocalDataEvent());
        setResult(-1);
        finish();
    }

    /* renamed from: P0 */
    private final void m25356P0() {
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.user_paper)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_request_code)).setOnClickListener(this);
        ((ImageView) findViewById(R$id.iv_finish)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_activity_login_km_sms_pwd)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginKmSmsActivity.m25357Q0(LoginKmSmsActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_register)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginKmSmsActivity.m25358R0(LoginKmSmsActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m25357Q0(LoginKmSmsActivity loginKmSmsActivity, View view) {
        C7234l.m30617e(loginKmSmsActivity, "this$0");
        loginKmSmsActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m25358R0(LoginKmSmsActivity loginKmSmsActivity, View view) {
        C7234l.m30617e(loginKmSmsActivity, "this$0");
        C5352i.m23812N(loginKmSmsActivity, RegisterKmActivity.class);
    }

    /* renamed from: S0 */
    private final void m25359S0() {
        C5062h.m22686q0(this).mo18431D(EnumC5054b.FLAG_HIDE_STATUS_BAR).mo18437O(R.color.white).mo18439Q(true).mo18432E();
    }

    /* renamed from: T0 */
    private final void m25360T0() {
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7234l.m30616d(editText, "et_number");
        C5508k.m24452b(editText, new C5741c());
        EditText editText2 = (EditText) findViewById(R$id.et_ver_code);
        C7234l.m30616d(editText2, "et_ver_code");
        C5508k.m24452b(editText2, new C5743d());
    }

    /* renamed from: X0 */
    private final void m25364X0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.login_phone_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.vercode_is_empty));
        } else if (!C1444i.m7375h(str)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5456i.m24297b().mo21039h0(str, str2).mo24599k(C1459v.m7424f(this)).mo24598d(new C5745e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public final void m25365Y0() {
        final DialogC3330k dialogC3330k = new DialogC3330k(this, "提示", "恭喜您获得一日VIP");
        dialogC3330k.show();
        dialogC3330k.setCancelable(false);
        dialogC3330k.setCanceledOnTouchOutside(false);
        dialogC3330k.mo12575d("确定");
        dialogC3330k.mo12576e(new DialogC3330k.AbstractC3331a() { // from class: com.limit.cache.ui.page.login.b
            @Override // com.basics.frame.widget.DialogC3330k.AbstractC3331a
            /* renamed from: a */
            public final void mo12578a() {
                LoginKmSmsActivity.m25366Z0(DialogC3330k.this, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public static final void m25366Z0(DialogC3330k dialogC3330k, LoginKmSmsActivity loginKmSmsActivity) {
        C7234l.m30617e(dialogC3330k, "$dialog");
        C7234l.m30617e(loginKmSmsActivity, "this$0");
        dialogC3330k.dismiss();
        loginKmSmsActivity.m25355O0();
    }

    /* renamed from: a1 */
    private final void m25367a1() {
        C5456i.m24297b().mo21065u0().mo24599k(C1459v.m7424f(this)).mo24598d(new C5746f());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        if (!C3323f.m15249a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.btn_login /* 2131361955 */:
                m25364X0(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_ver_code)).getText().toString());
                return;
            case R.id.iv_finish /* 2131362276 */:
                finish();
                return;
            case R.id.tv_request_code /* 2131362952 */:
                TextView textView = (TextView) findViewById(R$id.tv_request_code);
                Editable editable = null;
                if (!C7234l.m30613a(textView == null ? null : textView.getText(), "获取验证码")) {
                    return;
                }
                EditText editText = (EditText) findViewById(R$id.et_number);
                if (editText != null) {
                    editable = editText.getText();
                }
                m25353M0("86", String.valueOf(editable));
                return;
            case R.id.user_paper /* 2131362992 */:
                m25367a1();
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_login_km_sms);
        m25359S0();
        m25360T0();
        m25356P0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        setResult(-1);
    }
}
