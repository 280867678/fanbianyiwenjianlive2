package com.limit.cache.p342ui.page.login;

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
import com.basics.frame.widget.C3341f;
import com.basics.frame.widget.DialogC3348k;
import com.gyf.immersionbar.C5087h;
import com.gyf.immersionbar.EnumC5079b;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p340h.C5554z;
import com.limit.cache.p342ui.page.main.WebViewHtmlDataActivity;
import com.limit.cache.p342ui.page.mine.pwd.ForgotPwdSmsActivity;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6475am;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

@Route(path = "/app/LoginKmActivity")
/* renamed from: com.limit.cache.ui.page.login.LoginKmActivity */
/* loaded from: classes.dex */
public final class LoginKmActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    public static final C5756a f23748u = new C5756a(null);
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: v */
    private static LoginKmActivity f23749v;

    /* renamed from: w */
    private UserInfo f23750w;

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$a */
    /* loaded from: classes.dex */
    public static final class C5756a {
        private C5756a() {
        }

        public /* synthetic */ C5756a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final LoginKmActivity m6345a() {
            return LoginKmActivity.f23749v;
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$b */
    /* loaded from: classes.dex */
    public static final class C5757b extends AbstractC5471c<UserInfo> {

        /* renamed from: e */
        final /* synthetic */ Integer f23752e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5757b(Integer num) {
            super(r1, true);
            LoginKmActivity.this = r1;
            this.f23752e = num;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(UserInfo userInfo) {
            LoginKmActivity.this.f23750w = userInfo;
            Integer num = this.f23752e;
            if (num != null && num.intValue() == 1) {
                LoginKmActivity.this.m6348S0();
            } else {
                LoginKmActivity.this.m6354M0();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$c */
    /* loaded from: classes.dex */
    public static final class C5758c extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C5759a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmActivity f23754b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5759a(LoginKmActivity loginKmActivity) {
                super(1);
                this.f23754b = loginKmActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m6342d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m6342d(Editable editable) {
                C7261l.m1863e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f23754b.findViewById(R$id.et_activity_login_km_pwd)).getText();
                    C7261l.m1864d(text, "et_activity_login_km_pwd.text");
                    if (!(text.length() == 0)) {
                        LoginKmActivity loginKmActivity = this.f23754b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f23754b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmActivity loginKmActivity2 = this.f23754b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f23754b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5758c() {
            super(1);
            LoginKmActivity.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m6343d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m6343d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C5759a(LoginKmActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$d */
    /* loaded from: classes.dex */
    public static final class C5760d extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C5761a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmActivity f23756b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5761a(LoginKmActivity loginKmActivity) {
                super(1);
                this.f23756b = loginKmActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m6340d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m6340d(Editable editable) {
                C7261l.m1863e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f23756b.findViewById(R$id.et_number)).getText();
                    C7261l.m1864d(text, "et_number.text");
                    if (!(text.length() == 0)) {
                        LoginKmActivity loginKmActivity = this.f23756b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f23756b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmActivity loginKmActivity2 = this.f23756b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f23756b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5760d() {
            super(1);
            LoginKmActivity.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m6341d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m6341d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C5761a(LoginKmActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$e */
    /* loaded from: classes.dex */
    public static final class C5762e extends AbstractC5471c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f23757d;

        /* renamed from: e */
        final /* synthetic */ String f23758e;

        /* renamed from: f */
        final /* synthetic */ LoginKmActivity f23759f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5762e(String str, String str2, LoginKmActivity loginKmActivity) {
            super(loginKmActivity, true);
            this.f23757d = str;
            this.f23758e = str2;
            this.f23759f = loginKmActivity;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Auth auth) {
            ApplicationC5344b.f22811h.m14595n(this.f23757d);
            ApplicationC5344b.f22811h.m14596m(this.f23758e);
            Integer num = null;
            ApplicationC5344b.f22811h.m14594o(new Auth(auth == null ? null : auth.getUser_id(), auth == null ? null : auth.getToken()));
            LoginKmActivity loginKmActivity = this.f23759f;
            if (auth != null) {
                num = Integer.valueOf(auth.getNew_vip());
            }
            loginKmActivity.m6355L0(num);
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$f */
    /* loaded from: classes.dex */
    public static final class C5763f extends AbstractC5471c<HtmlEntiy> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5763f() {
            super(r2, true);
            LoginKmActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                LoginKmActivity loginKmActivity = LoginKmActivity.this;
                WebViewHtmlDataActivity.m5911I0(loginKmActivity, loginKmActivity.getString(R.string.user_paper), C7261l.m1857k(htmlEntiy.getContent(), ""));
            }
        }
    }

    /* renamed from: L0 */
    public final void m6355L0(Integer num) {
        C5482i.m7101b().m7171W().m2454k(C1477v.m20621f(this)).mo2376d(new C5757b(num));
    }

    /* renamed from: M0 */
    public final void m6354M0() {
        C5782e.f23785a.m6296a(this.f23750w, this);
        C7786c.m177c().m168l(new UpdateUserLocalDataEvent());
        setResult(-1);
        finish();
    }

    /* renamed from: N0 */
    private final void m6353N0() {
        ((LinearLayout) findViewById(R$id.ll_register)).setOnClickListener(this);
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.user_paper)).setOnClickListener(this);
        ((ImageView) findViewById(R$id.iv_finish)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_activity_login_new_sms)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_activity_login_new_forget)).setOnClickListener(this);
    }

    /* renamed from: O0 */
    private final void m6352O0() {
        C5087h.m8391q0(this).m8446D(EnumC5079b.FLAG_HIDE_STATUS_BAR).m8435O(R.color.white).m8433Q(true).m8445E();
    }

    /* renamed from: P0 */
    private final void m6351P0() {
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7261l.m1864d(editText, "et_number");
        C5534k.m6989b(editText, new C5758c());
        EditText editText2 = (EditText) findViewById(R$id.et_activity_login_km_pwd);
        C7261l.m1864d(editText2, "et_activity_login_km_pwd");
        C5534k.m6989b(editText2, new C5760d());
    }

    /* renamed from: R0 */
    private final void m6349R0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            C1483z.m20581e(this, getString(R.string.login_account_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1483z.m20581e(this, getString(R.string.login_pwd_empty));
        } else if (str.length() < 4) {
            C1483z.m20581e(this, getString(R.string.username_not_rule));
        } else if (str2.length() < 6) {
            C1483z.m20581e(this, getString(R.string.pwd_not_rule));
        } else {
            C5482i.m7101b().m7189M(str, str2).m2454k(C1477v.m20621f(this)).mo2376d(new C5762e(str2, str, this));
        }
    }

    /* renamed from: S0 */
    public final void m6348S0() {
        final DialogC3348k dialogC3348k = new DialogC3348k(this, "提示", "恭喜您获得一日VIP");
        dialogC3348k.show();
        dialogC3348k.setCancelable(false);
        dialogC3348k.setCanceledOnTouchOutside(false);
        dialogC3348k.m14528d("确定");
        dialogC3348k.m14527e(new DialogC3348k.AbstractC3349a() { // from class: com.limit.cache.ui.page.login.a
            @Override // com.basics.frame.widget.DialogC3348k.AbstractC3349a
            /* renamed from: a */
            public final void mo6297a() {
                LoginKmActivity.m6347T0(dialogC3348k, this);
            }
        });
    }

    /* renamed from: T0 */
    public static final void m6347T0(DialogC3348k dialogC3348k, LoginKmActivity loginKmActivity) {
        C7261l.m1863e(dialogC3348k, "$dialog");
        C7261l.m1863e(loginKmActivity, "this$0");
        dialogC3348k.dismiss();
        loginKmActivity.m6354M0();
    }

    /* renamed from: U0 */
    private final void m6346U0() {
        C5482i.m7101b().m7126u0().m2454k(C1477v.m20621f(this)).mo2376d(new C5763f());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        if (!C3341f.m14558a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.btn_login /* 2131361955 */:
                m6349R0(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_activity_login_km_pwd)).getText().toString());
                return;
            case R.id.iv_finish /* 2131362276 */:
                finish();
                return;
            case R.id.ll_register /* 2131362379 */:
                C5377i.m7524N(this, RegisterKmActivity.class);
                return;
            case R.id.tv_activity_login_new_forget /* 2131362840 */:
                C5377i.m7514X(this, ForgotPwdSmsActivity.class);
                return;
            case R.id.tv_activity_login_new_sms /* 2131362841 */:
                C5377i.m7488z(this);
                return;
            case R.id.user_paper /* 2131362990 */:
                m6346U0();
                return;
            default:
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_login_km);
        f23749v = this;
        m6352O0();
        m6351P0();
        m6353N0();
    }
}
