package com.limit.cache.p343ui.page.login;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.basics.frame.widget.C3323f;
import com.basics.frame.widget.DialogC3330k;
import com.gyf.immersionbar.C5062h;
import com.gyf.immersionbar.EnumC5054b;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p341h.C5528z;
import com.limit.cache.p343ui.page.main.WebViewHtmlDataActivity;
import com.limit.cache.p343ui.page.mine.pwd.ForgotPwdSmsActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6448am;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

@Route(path = "/app/LoginKmActivity")
/* renamed from: com.limit.cache.ui.page.login.LoginKmActivity */
/* loaded from: classes.dex */
public final class LoginKmActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    public static final C5730a f21596u = new C5730a(null);
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: v */
    private static LoginKmActivity f21597v;

    /* renamed from: w */
    private UserInfo f21598w;

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$a */
    /* loaded from: classes.dex */
    public static final class C5730a {
        private C5730a() {
        }

        public /* synthetic */ C5730a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final LoginKmActivity mo21418a() {
            return LoginKmActivity.f21597v;
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$b */
    /* loaded from: classes.dex */
    public static final class C5731b extends AbstractC5445c<UserInfo> {

        /* renamed from: e */
        final /* synthetic */ Integer f21600e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5731b(Integer num) {
            super(r1, true);
            LoginKmActivity.this = r1;
            this.f21600e = num;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(UserInfo userInfo) {
            LoginKmActivity.this.f21598w = userInfo;
            Integer num = this.f21600e;
            if (num != null && num.intValue() == 1) {
                LoginKmActivity.this.m25329S0();
            } else {
                LoginKmActivity.this.m25323M0();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$c */
    /* loaded from: classes.dex */
    public static final class C5732c extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C5733a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmActivity f21602b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5733a(LoginKmActivity loginKmActivity) {
                super(1);
                this.f21602b = loginKmActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21421d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21421d(Editable editable) {
                C7234l.m30617e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f21602b.findViewById(R$id.et_activity_login_km_pwd)).getText();
                    C7234l.m30616d(text, "et_activity_login_km_pwd.text");
                    if (!(text.length() == 0)) {
                        LoginKmActivity loginKmActivity = this.f21602b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f21602b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmActivity loginKmActivity2 = this.f21602b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f21602b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5732c() {
            super(1);
            LoginKmActivity.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21420d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21420d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5733a(LoginKmActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$d */
    /* loaded from: classes.dex */
    public static final class C5734d extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C5735a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmActivity f21604b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5735a(LoginKmActivity loginKmActivity) {
                super(1);
                this.f21604b = loginKmActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21423d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21423d(Editable editable) {
                C7234l.m30617e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f21604b.findViewById(R$id.et_number)).getText();
                    C7234l.m30616d(text, "et_number.text");
                    if (!(text.length() == 0)) {
                        LoginKmActivity loginKmActivity = this.f21604b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f21604b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmActivity loginKmActivity2 = this.f21604b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f21604b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5734d() {
            super(1);
            LoginKmActivity.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21422d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21422d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5735a(LoginKmActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$e */
    /* loaded from: classes.dex */
    public static final class C5736e extends AbstractC5445c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f21605d;

        /* renamed from: e */
        final /* synthetic */ String f21606e;

        /* renamed from: f */
        final /* synthetic */ LoginKmActivity f21607f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5736e(String str, String str2, LoginKmActivity loginKmActivity) {
            super(loginKmActivity, true);
            this.f21605d = str;
            this.f21606e = str2;
            this.f21607f = loginKmActivity;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Auth auth) {
            ApplicationC5319b.f20658h.mo12211n(this.f21605d);
            ApplicationC5319b.f20658h.mo12210m(this.f21606e);
            Integer num = null;
            ApplicationC5319b.f20658h.mo12212o(new Auth(auth == null ? null : auth.getUser_id(), auth == null ? null : auth.getToken()));
            LoginKmActivity loginKmActivity = this.f21607f;
            if (auth != null) {
                num = Integer.valueOf(auth.getNew_vip());
            }
            loginKmActivity.m25322L0(num);
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$f */
    /* loaded from: classes.dex */
    public static final class C5737f extends AbstractC5445c<HtmlEntiy> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5737f() {
            super(r2, true);
            LoginKmActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                LoginKmActivity loginKmActivity = LoginKmActivity.this;
                WebViewHtmlDataActivity.m25855I0(loginKmActivity, loginKmActivity.getString(R.string.user_paper), C7234l.m30623k(htmlEntiy.getContent(), ""));
            }
        }
    }

    /* renamed from: L0 */
    public final void m25322L0(Integer num) {
        C5456i.m24297b().mo21020W().mo24599k(C1459v.m7424f(this)).mo24598d(new C5731b(num));
    }

    /* renamed from: M0 */
    public final void m25323M0() {
        C5756e.f21633a.mo21450a(this.f21598w, this);
        C7759c.m32683c().mo26425l(new UpdateUserLocalDataEvent());
        setResult(-1);
        finish();
    }

    /* renamed from: N0 */
    private final void m25324N0() {
        ((LinearLayout) findViewById(R$id.ll_register)).setOnClickListener(this);
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.user_paper)).setOnClickListener(this);
        ((ImageView) findViewById(R$id.iv_finish)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_activity_login_new_sms)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_activity_login_new_forget)).setOnClickListener(this);
    }

    /* renamed from: O0 */
    private final void m25325O0() {
        C5062h.m22686q0(this).mo18431D(EnumC5054b.FLAG_HIDE_STATUS_BAR).mo18437O(R.color.white).mo18439Q(true).mo18432E();
    }

    /* renamed from: P0 */
    private final void m25326P0() {
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7234l.m30616d(editText, "et_number");
        C5508k.m24452b(editText, new C5732c());
        EditText editText2 = (EditText) findViewById(R$id.et_activity_login_km_pwd);
        C7234l.m30616d(editText2, "et_activity_login_km_pwd");
        C5508k.m24452b(editText2, new C5734d());
    }

    /* renamed from: R0 */
    private final void m25328R0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            C1465z.m7463e(this, getString(R.string.login_account_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1465z.m7463e(this, getString(R.string.login_pwd_empty));
        } else if (str.length() < 4) {
            C1465z.m7463e(this, getString(R.string.username_not_rule));
        } else if (str2.length() < 6) {
            C1465z.m7463e(this, getString(R.string.pwd_not_rule));
        } else {
            C5456i.m24297b().mo21002M(str, str2).mo24599k(C1459v.m7424f(this)).mo24598d(new C5736e(str2, str, this));
        }
    }

    /* renamed from: S0 */
    public final void m25329S0() {
        final DialogC3330k dialogC3330k = new DialogC3330k(this, "提示", "恭喜您获得一日VIP");
        dialogC3330k.show();
        dialogC3330k.setCancelable(false);
        dialogC3330k.setCanceledOnTouchOutside(false);
        dialogC3330k.mo12575d("确定");
        dialogC3330k.mo12576e(new DialogC3330k.AbstractC3331a() { // from class: com.limit.cache.ui.page.login.a
            @Override // com.basics.frame.widget.DialogC3330k.AbstractC3331a
            /* renamed from: a */
            public final void mo12578a() {
                LoginKmActivity.m25330T0(dialogC3330k, this);
            }
        });
    }

    /* renamed from: T0 */
    public static final void m25330T0(DialogC3330k dialogC3330k, LoginKmActivity loginKmActivity) {
        C7234l.m30617e(dialogC3330k, "$dialog");
        C7234l.m30617e(loginKmActivity, "this$0");
        dialogC3330k.dismiss();
        loginKmActivity.m25323M0();
    }

    /* renamed from: U0 */
    private final void m25331U0() {
        C5456i.m24297b().mo21065u0().mo24599k(C1459v.m7424f(this)).mo24598d(new C5737f());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        if (!C3323f.m15249a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.btn_login /* 2131361955 */:
                m25328R0(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_activity_login_km_pwd)).getText().toString());
                return;
            case R.id.iv_finish /* 2131362276 */:
                finish();
                return;
            case R.id.ll_register /* 2131362379 */:
                C5352i.m23812N(this, RegisterKmActivity.class);
                return;
            case R.id.tv_activity_login_new_forget /* 2131362840 */:
                C5352i.m23822X(this, ForgotPwdSmsActivity.class);
                return;
            case R.id.tv_activity_login_new_sms /* 2131362841 */:
                C5352i.m23848z(this);
                return;
            case R.id.user_paper /* 2131362992 */:
                m25331U0();
                return;
            default:
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_login_km);
        f21597v = this;
        m25325O0();
        m25326P0();
        m25324N0();
    }
}
