package com.limit.cache.p342ui.page.login;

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
import com.basics.frame.widget.C3341f;
import com.basics.frame.widget.DialogC3348k;
import com.gyf.immersionbar.C5087h;
import com.gyf.immersionbar.EnumC5079b;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.bean.SmsCode;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p340h.C5554z;
import com.limit.cache.p342ui.page.main.WebViewHtmlDataActivity;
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
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity */
/* loaded from: classes.dex */
public final class LoginKmSmsActivity extends PlayerBaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private CountDownTimer f23761u;

    /* renamed from: v */
    private UserInfo f23762v;

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$a */
    /* loaded from: classes.dex */
    public static final class C5764a extends AbstractC5471c<SmsCode> {

        /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$a$a */
        /* loaded from: classes.dex */
        public static final class CountDownTimerC5765a extends CountDownTimer {

            /* renamed from: a */
            final /* synthetic */ LoginKmSmsActivity f23764a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            CountDownTimerC5765a(LoginKmSmsActivity loginKmSmsActivity, long j) {
                super(j, 1000L);
                this.f23764a = loginKmSmsActivity;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                LoginKmSmsActivity loginKmSmsActivity = this.f23764a;
                int i = R$id.tv_request_code;
                TextView textView = (TextView) loginKmSmsActivity.findViewById(i);
                if (textView != null) {
                    textView.setEnabled(true);
                }
                TextView textView2 = (TextView) this.f23764a.findViewById(i);
                if (textView2 == null) {
                    return;
                }
                textView2.setText(this.f23764a.getResources().getString(R.string.re_request_code));
            }

            @Override // android.os.CountDownTimer
            @SuppressLint({"SetTextI18n"})
            public void onTick(long j) {
                TextView textView = (TextView) this.f23764a.findViewById(R$id.tv_request_code);
                if (textView == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(j / ((long) IjkMediaCodecInfo.RANK_MAX));
                sb.append('S');
                textView.setText(sb.toString());
            }
        }

        C5764a() {
            super(LoginKmSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            TextView textView = (TextView) LoginKmSmsActivity.this.findViewById(R$id.tv_request_code);
            if (textView == null) {
                return;
            }
            textView.setEnabled(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(SmsCode smsCode) {
            EditText editText = (EditText) LoginKmSmsActivity.this.findViewById(R$id.et_ver_code);
            if (editText != null) {
                editText.setText(smsCode == null ? null : smsCode.getCode());
            }
            LoginKmSmsActivity.this.f23761u = new CountDownTimerC5765a(LoginKmSmsActivity.this, 60000L);
            CountDownTimer countDownTimer = LoginKmSmsActivity.this.f23761u;
            if (countDownTimer == null) {
                return;
            }
            countDownTimer.start();
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$b */
    /* loaded from: classes.dex */
    public static final class C5766b extends AbstractC5471c<UserInfo> {

        /* renamed from: e */
        final /* synthetic */ Integer f23766e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5766b(Integer num) {
            super(LoginKmSmsActivity.this, true);
            this.f23766e = num;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(UserInfo userInfo) {
            LoginKmSmsActivity.this.f23762v = userInfo;
            Integer num = this.f23766e;
            if (num != null && num.intValue() == 1) {
                LoginKmSmsActivity.this.m6319Y0();
            } else {
                LoginKmSmsActivity.this.m6329O0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$c */
    /* loaded from: classes.dex */
    public static final class C5767c extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C5768a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmSmsActivity f23768b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5768a(LoginKmSmsActivity loginKmSmsActivity) {
                super(1);
                this.f23768b = loginKmSmsActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m6313d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m6313d(Editable editable) {
                C7261l.m1863e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f23768b.findViewById(R$id.et_ver_code)).getText();
                    C7261l.m1864d(text, "et_ver_code.text");
                    if (!(text.length() == 0)) {
                        LoginKmSmsActivity loginKmSmsActivity = this.f23768b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmSmsActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f23768b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmSmsActivity loginKmSmsActivity2 = this.f23768b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmSmsActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f23768b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        C5767c() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m6314d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m6314d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C5768a(LoginKmSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$d */
    /* loaded from: classes.dex */
    public static final class C5769d extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C5770a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmSmsActivity f23770b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5770a(LoginKmSmsActivity loginKmSmsActivity) {
                super(1);
                this.f23770b = loginKmSmsActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m6311d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m6311d(Editable editable) {
                C7261l.m1863e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f23770b.findViewById(R$id.et_number)).getText();
                    C7261l.m1864d(text, "et_number.text");
                    if (!(text.length() == 0)) {
                        LoginKmSmsActivity loginKmSmsActivity = this.f23770b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmSmsActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f23770b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmSmsActivity loginKmSmsActivity2 = this.f23770b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmSmsActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f23770b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        C5769d() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m6312d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m6312d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C5770a(LoginKmSmsActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$e */
    /* loaded from: classes.dex */
    public static final class C5771e extends AbstractC5471c<Auth> {
        C5771e() {
            super(LoginKmSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Auth auth) {
            LoginKmActivity m6345a = LoginKmActivity.f23748u.m6345a();
            if (m6345a != null) {
                m6345a.finish();
            }
            ApplicationC5344b.f22811h.m14594o(auth);
            LoginKmSmsActivity.this.m6330N0(auth == null ? null : Integer.valueOf(auth.getNew_vip()));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$f */
    /* loaded from: classes.dex */
    public static final class C5772f extends AbstractC5471c<HtmlEntiy> {
        C5772f() {
            super(LoginKmSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                LoginKmSmsActivity loginKmSmsActivity = LoginKmSmsActivity.this;
                WebViewHtmlDataActivity.m5911I0(loginKmSmsActivity, loginKmSmsActivity.getString(R.string.user_paper), C7261l.m1857k(htmlEntiy.getContent(), ""));
            }
        }
    }

    /* renamed from: M0 */
    private final void m6331M0(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C1483z.m20581e(this, "手机号不能为空");
        } else if (!C1462i.m20665h(str2)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5482i.m7101b().m7133r(str, str2, 1).m2454k(C1477v.m20621f(this)).mo2376d(new C5764a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public final void m6330N0(Integer num) {
        C5482i.m7101b().m7171W().m2454k(C1477v.m20621f(this)).mo2376d(new C5766b(num));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public final void m6329O0() {
        C5782e.f23785a.m6296a(this.f23762v, this);
        C7786c.m177c().m168l(new UpdateUserLocalDataEvent());
        setResult(-1);
        finish();
    }

    /* renamed from: P0 */
    private final void m6328P0() {
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.user_paper)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_request_code)).setOnClickListener(this);
        ((ImageView) findViewById(R$id.iv_finish)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_activity_login_km_sms_pwd)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginKmSmsActivity.m6327Q0(LoginKmSmsActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_register)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginKmSmsActivity.m6326R0(LoginKmSmsActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m6327Q0(LoginKmSmsActivity loginKmSmsActivity, View view) {
        C7261l.m1863e(loginKmSmsActivity, "this$0");
        loginKmSmsActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m6326R0(LoginKmSmsActivity loginKmSmsActivity, View view) {
        C7261l.m1863e(loginKmSmsActivity, "this$0");
        C5377i.m7524N(loginKmSmsActivity, RegisterKmActivity.class);
    }

    /* renamed from: S0 */
    private final void m6325S0() {
        C5087h.m8391q0(this).m8446D(EnumC5079b.FLAG_HIDE_STATUS_BAR).m8435O(R.color.white).m8433Q(true).m8445E();
    }

    /* renamed from: T0 */
    private final void m6324T0() {
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7261l.m1864d(editText, "et_number");
        C5534k.m6989b(editText, new C5767c());
        EditText editText2 = (EditText) findViewById(R$id.et_ver_code);
        C7261l.m1864d(editText2, "et_ver_code");
        C5534k.m6989b(editText2, new C5769d());
    }

    /* renamed from: X0 */
    private final void m6320X0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.login_phone_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.vercode_is_empty));
        } else if (!C1462i.m20665h(str)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5482i.m7101b().m7152h0(str, str2).m2454k(C1477v.m20621f(this)).mo2376d(new C5771e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public final void m6319Y0() {
        final DialogC3348k dialogC3348k = new DialogC3348k(this, "提示", "恭喜您获得一日VIP");
        dialogC3348k.show();
        dialogC3348k.setCancelable(false);
        dialogC3348k.setCanceledOnTouchOutside(false);
        dialogC3348k.m14528d("确定");
        dialogC3348k.m14527e(new DialogC3348k.AbstractC3349a() { // from class: com.limit.cache.ui.page.login.b
            @Override // com.basics.frame.widget.DialogC3348k.AbstractC3349a
            /* renamed from: a */
            public final void mo6297a() {
                LoginKmSmsActivity.m6318Z0(DialogC3348k.this, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public static final void m6318Z0(DialogC3348k dialogC3348k, LoginKmSmsActivity loginKmSmsActivity) {
        C7261l.m1863e(dialogC3348k, "$dialog");
        C7261l.m1863e(loginKmSmsActivity, "this$0");
        dialogC3348k.dismiss();
        loginKmSmsActivity.m6329O0();
    }

    /* renamed from: a1 */
    private final void m6317a1() {
        C5482i.m7101b().m7126u0().m2454k(C1477v.m20621f(this)).mo2376d(new C5772f());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        if (!C3341f.m14558a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.btn_login /* 2131361955 */:
                m6320X0(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_ver_code)).getText().toString());
                return;
            case R.id.iv_finish /* 2131362276 */:
                finish();
                return;
            case R.id.tv_request_code /* 2131362951 */:
                TextView textView = (TextView) findViewById(R$id.tv_request_code);
                Editable editable = null;
                if (!C7261l.m1867a(textView == null ? null : textView.getText(), "获取验证码")) {
                    return;
                }
                EditText editText = (EditText) findViewById(R$id.et_number);
                if (editText != null) {
                    editable = editText.getText();
                }
                m6331M0("86", String.valueOf(editable));
                return;
            case R.id.user_paper /* 2131362990 */:
                m6317a1();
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
        m6325S0();
        m6324T0();
        m6328P0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        setResult(-1);
    }
}
