package com.limit.cache.p348ui.page.login;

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
import com.basics.frame.widget.C3412i;
import com.basics.frame.widget.DialogC3421o;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.bean.SmsCode;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5658e0;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.page.main.WebViewHtmlDataActivity;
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
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity */
/* loaded from: classes.dex */
public final class LoginKmSmsActivity extends PlayerBaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private CountDownTimer f24344u;

    /* renamed from: v */
    private UserInfo f24345v;

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$a */
    /* loaded from: classes.dex */
    public static final class C6020a extends AbstractC5583c<SmsCode> {

        /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$a$a */
        /* loaded from: classes.dex */
        public static final class CountDownTimerC6021a extends CountDownTimer {

            /* renamed from: a */
            final /* synthetic */ LoginKmSmsActivity f24347a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            CountDownTimerC6021a(LoginKmSmsActivity loginKmSmsActivity, long j) {
                super(j, 1000L);
                this.f24347a = loginKmSmsActivity;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                LoginKmSmsActivity loginKmSmsActivity = this.f24347a;
                int i = R$id.tv_request_code;
                TextView textView = (TextView) loginKmSmsActivity.findViewById(i);
                if (textView != null) {
                    textView.setEnabled(true);
                }
                TextView textView2 = (TextView) this.f24347a.findViewById(i);
                if (textView2 == null) {
                    return;
                }
                textView2.setText(this.f24347a.getResources().getString(R.string.re_request_code));
            }

            @Override // android.os.CountDownTimer
            @SuppressLint({"SetTextI18n"})
            public void onTick(long j) {
                TextView textView = (TextView) this.f24347a.findViewById(R$id.tv_request_code);
                if (textView == null) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(j / ((long) IjkMediaCodecInfo.RANK_MAX));
                sb.append('S');
                textView.setText(sb.toString());
            }
        }

        C6020a() {
            super(LoginKmSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            TextView textView = (TextView) LoginKmSmsActivity.this.findViewById(R$id.tv_request_code);
            if (textView == null) {
                return;
            }
            textView.setEnabled(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(SmsCode smsCode) {
            EditText editText = (EditText) LoginKmSmsActivity.this.findViewById(R$id.et_ver_code);
            if (editText != null) {
                editText.setText(smsCode == null ? null : smsCode.getCode());
            }
            LoginKmSmsActivity.this.f24344u = new CountDownTimerC6021a(LoginKmSmsActivity.this, 60000L);
            CountDownTimer countDownTimer = LoginKmSmsActivity.this.f24344u;
            if (countDownTimer == null) {
                return;
            }
            countDownTimer.start();
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$b */
    /* loaded from: classes.dex */
    public static final class C6022b extends AbstractC5583c<UserInfo> {

        /* renamed from: e */
        final /* synthetic */ Integer f24349e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6022b(Integer num) {
            super(LoginKmSmsActivity.this, true);
            this.f24349e = num;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(UserInfo userInfo) {
            LoginKmSmsActivity.this.f24345v = userInfo;
            Integer num = this.f24349e;
            if (num != null && num.intValue() == 1) {
                LoginKmSmsActivity.this.m6670i1();
            } else {
                LoginKmSmsActivity.this.m6680Y0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$c */
    /* loaded from: classes.dex */
    public static final class C6023c extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C6024a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmSmsActivity f24351b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6024a(LoginKmSmsActivity loginKmSmsActivity) {
                super(1);
                this.f24351b = loginKmSmsActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m6664d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6664d(Editable editable) {
                C7603l.m1980e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f24351b.findViewById(R$id.et_ver_code)).getText();
                    C7603l.m1981d(text, "et_ver_code.text");
                    if (!(text.length() == 0)) {
                        LoginKmSmsActivity loginKmSmsActivity = this.f24351b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmSmsActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f24351b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmSmsActivity loginKmSmsActivity2 = this.f24351b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmSmsActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f24351b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        C6023c() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m6665d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6665d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6024a(LoginKmSmsActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$d */
    /* loaded from: classes.dex */
    public static final class C6025d extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C6026a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmSmsActivity f24353b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6026a(LoginKmSmsActivity loginKmSmsActivity) {
                super(1);
                this.f24353b = loginKmSmsActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m6662d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6662d(Editable editable) {
                C7603l.m1980e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f24353b.findViewById(R$id.et_number)).getText();
                    C7603l.m1981d(text, "et_number.text");
                    if (!(text.length() == 0)) {
                        LoginKmSmsActivity loginKmSmsActivity = this.f24353b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmSmsActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f24353b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmSmsActivity loginKmSmsActivity2 = this.f24353b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmSmsActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f24353b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        C6025d() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m6663d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6663d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6026a(LoginKmSmsActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$e */
    /* loaded from: classes.dex */
    public static final class C6027e extends AbstractC5583c<Auth> {
        C6027e() {
            super(LoginKmSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Auth auth) {
            LoginKmActivity m6696a = LoginKmActivity.f24331u.m6696a();
            if (m6696a != null) {
                m6696a.finish();
            }
            ApplicationC5437b.f23061h.m15531o(auth);
            LoginKmSmsActivity.this.m6681X0(auth == null ? null : Integer.valueOf(auth.getNew_vip()));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmSmsActivity$f */
    /* loaded from: classes.dex */
    public static final class C6028f extends AbstractC5583c<HtmlEntiy> {
        C6028f() {
            super(LoginKmSmsActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                LoginKmSmsActivity loginKmSmsActivity = LoginKmSmsActivity.this;
                WebViewHtmlDataActivity.m6186S0(loginKmSmsActivity, loginKmSmsActivity.getString(R.string.user_paper), C7603l.m1974k(htmlEntiy.getContent(), ""));
            }
        }
    }

    /* renamed from: W0 */
    private final void m6682W0(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C1467b0.m21713e(this, "手机号不能为空");
        } else if (!C1478j.m21682l(str2)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5594i.m7839b().m7865u(str, str2, 1).m2583k(C1493w.m21634f(this)).mo2505d(new C6020a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public final void m6681X0(Integer num) {
        C5594i.m7839b().m7891k0().m2583k(C1493w.m21634f(this)).mo2505d(new C6022b(num));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public final void m6680Y0() {
        C6057j.f24392a.m6619a(this.f24345v, this);
        C8162c.m177c().m168l(new UpdateUserLocalDataEvent());
        setResult(-1);
        finish();
    }

    /* renamed from: Z0 */
    private final void m6679Z0() {
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.user_paper)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_request_code)).setOnClickListener(this);
        ((ImageView) findViewById(R$id.iv_finish)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_activity_login_km_sms_pwd)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginKmSmsActivity.m6678a1(LoginKmSmsActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_register)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginKmSmsActivity.m6677b1(LoginKmSmsActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public static final void m6678a1(LoginKmSmsActivity loginKmSmsActivity, View view) {
        C7603l.m1980e(loginKmSmsActivity, "this$0");
        loginKmSmsActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public static final void m6677b1(LoginKmSmsActivity loginKmSmsActivity, View view) {
        C7603l.m1980e(loginKmSmsActivity, "this$0");
        C5477j.m8322U(loginKmSmsActivity, RegisterKmActivity.class);
    }

    /* renamed from: c1 */
    private final void m6676c1() {
        C5160h.m9301q0(this).m9356D(EnumC5152b.FLAG_HIDE_STATUS_BAR).m9345O(R.color.white).m9343Q(true).m9355E();
    }

    /* renamed from: d1 */
    private final void m6675d1() {
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7603l.m1981d(editText, "et_number");
        C5677p.m7644b(editText, new C6023c());
        EditText editText2 = (EditText) findViewById(R$id.et_ver_code);
        C7603l.m1981d(editText2, "et_ver_code");
        C5677p.m7644b(editText2, new C6025d());
    }

    /* renamed from: h1 */
    private final void m6671h1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.login_phone_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.vercode_is_empty));
        } else if (!C1478j.m21682l(str)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.login_phone_incorrect));
        } else {
            C5594i.m7839b().m7860w0(str, str2).m2583k(C1493w.m21634f(this)).mo2505d(new C6027e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i1 */
    public final void m6670i1() {
        final DialogC3421o dialogC3421o = new DialogC3421o(this, "提示", "恭喜您获得一日VIP");
        dialogC3421o.show();
        dialogC3421o.setCancelable(false);
        dialogC3421o.setCanceledOnTouchOutside(false);
        dialogC3421o.m15439d("确定");
        dialogC3421o.m15438e(new DialogC3421o.AbstractC3422a() { // from class: com.limit.cache.ui.page.login.b
            @Override // com.basics.frame.widget.DialogC3421o.AbstractC3422a
            /* renamed from: a */
            public final void mo6620a() {
                LoginKmSmsActivity.m6669j1(DialogC3421o.this, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j1 */
    public static final void m6669j1(DialogC3421o dialogC3421o, LoginKmSmsActivity loginKmSmsActivity) {
        C7603l.m1980e(dialogC3421o, "$dialog");
        C7603l.m1980e(loginKmSmsActivity, "this$0");
        dialogC3421o.dismiss();
        loginKmSmsActivity.m6680Y0();
    }

    /* renamed from: k1 */
    private final void m6668k1() {
        C5594i.m7839b().m7945O0().m2583k(C1493w.m21634f(this)).mo2505d(new C6028f());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        if (!C3412i.m15482a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.btn_login /* 2131361970 */:
                m6671h1(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_ver_code)).getText().toString());
                return;
            case R.id.iv_finish /* 2131362366 */:
                finish();
                return;
            case R.id.tv_request_code /* 2131363184 */:
                TextView textView = (TextView) findViewById(R$id.tv_request_code);
                Editable editable = null;
                if (!C7603l.m1984a(textView == null ? null : textView.getText(), "获取验证码")) {
                    return;
                }
                EditText editText = (EditText) findViewById(R$id.et_number);
                if (editText != null) {
                    editable = editText.getText();
                }
                m6682W0("86", String.valueOf(editable));
                return;
            case R.id.user_paper /* 2131363250 */:
                m6668k1();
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
        m6676c1();
        m6675d1();
        m6679Z0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        setResult(-1);
    }
}
