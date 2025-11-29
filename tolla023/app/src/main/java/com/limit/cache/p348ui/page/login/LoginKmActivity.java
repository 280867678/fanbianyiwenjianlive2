package com.limit.cache.p348ui.page.login;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.basics.frame.widget.C3412i;
import com.basics.frame.widget.DialogC3421o;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5658e0;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.page.main.WebViewHtmlDataActivity;
import com.limit.cache.p348ui.page.mine.pwd.ForgotPwdSmsActivity;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

@Route(path = "/app/LoginKmActivity")
/* renamed from: com.limit.cache.ui.page.login.LoginKmActivity */
/* loaded from: classes.dex */
public final class LoginKmActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    public static final C6012a f24331u = new C6012a(null);
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: v */
    private static LoginKmActivity f24332v;

    /* renamed from: w */
    private UserInfo f24333w;

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$a */
    /* loaded from: classes.dex */
    public static final class C6012a {
        private C6012a() {
        }

        public /* synthetic */ C6012a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final LoginKmActivity m6696a() {
            return LoginKmActivity.f24332v;
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$b */
    /* loaded from: classes.dex */
    public static final class C6013b extends AbstractC5583c<UserInfo> {

        /* renamed from: e */
        final /* synthetic */ Integer f24335e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6013b(Integer num) {
            super(r1, true);
            LoginKmActivity.this = r1;
            this.f24335e = num;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(UserInfo userInfo) {
            LoginKmActivity.this.f24333w = userInfo;
            Integer num = this.f24335e;
            if (num != null && num.intValue() == 1) {
                LoginKmActivity.this.m6699c1();
            } else {
                LoginKmActivity.this.m6705W0();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$c */
    /* loaded from: classes.dex */
    public static final class C6014c extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C6015a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmActivity f24337b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6015a(LoginKmActivity loginKmActivity) {
                super(1);
                this.f24337b = loginKmActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m6693d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6693d(Editable editable) {
                C7603l.m1980e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f24337b.findViewById(R$id.et_activity_login_km_pwd)).getText();
                    C7603l.m1981d(text, "et_activity_login_km_pwd.text");
                    if (!(text.length() == 0)) {
                        LoginKmActivity loginKmActivity = this.f24337b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f24337b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmActivity loginKmActivity2 = this.f24337b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f24337b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6014c() {
            super(1);
            LoginKmActivity.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m6694d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6694d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6015a(LoginKmActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$d */
    /* loaded from: classes.dex */
    public static final class C6016d extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C6017a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ LoginKmActivity f24339b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6017a(LoginKmActivity loginKmActivity) {
                super(1);
                this.f24339b = loginKmActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m6691d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6691d(Editable editable) {
                C7603l.m1980e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f24339b.findViewById(R$id.et_number)).getText();
                    C7603l.m1981d(text, "et_number.text");
                    if (!(text.length() == 0)) {
                        LoginKmActivity loginKmActivity = this.f24339b;
                        int i = R$id.btn_login;
                        Button button = (Button) loginKmActivity.findViewById(i);
                        if (button != null) {
                            button.setEnabled(true);
                        }
                        Button button2 = (Button) this.f24339b.findViewById(i);
                        if (button2 == null) {
                            return;
                        }
                        button2.setClickable(true);
                        return;
                    }
                }
                LoginKmActivity loginKmActivity2 = this.f24339b;
                int i2 = R$id.btn_login;
                Button button3 = (Button) loginKmActivity2.findViewById(i2);
                if (button3 != null) {
                    button3.setEnabled(false);
                }
                Button button4 = (Button) this.f24339b.findViewById(i2);
                if (button4 == null) {
                    return;
                }
                button4.setClickable(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6016d() {
            super(1);
            LoginKmActivity.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m6692d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6692d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6017a(LoginKmActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$e */
    /* loaded from: classes.dex */
    public static final class C6018e extends AbstractC5583c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f24340d;

        /* renamed from: e */
        final /* synthetic */ String f24341e;

        /* renamed from: f */
        final /* synthetic */ LoginKmActivity f24342f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6018e(String str, String str2, LoginKmActivity loginKmActivity) {
            super(loginKmActivity, true);
            this.f24340d = str;
            this.f24341e = str2;
            this.f24342f = loginKmActivity;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Auth auth) {
            ApplicationC5437b.f23061h.m15532n(this.f24340d);
            ApplicationC5437b.f23061h.m15533m(this.f24341e);
            Integer num = null;
            ApplicationC5437b.f23061h.m15531o(new Auth(auth == null ? null : auth.getUser_id(), auth == null ? null : auth.getToken()));
            LoginKmActivity loginKmActivity = this.f24342f;
            if (auth != null) {
                num = Integer.valueOf(auth.getNew_vip());
            }
            loginKmActivity.m6706V0(num);
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginKmActivity$f */
    /* loaded from: classes.dex */
    public static final class C6019f extends AbstractC5583c<HtmlEntiy> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6019f() {
            super(r2, true);
            LoginKmActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                LoginKmActivity loginKmActivity = LoginKmActivity.this;
                WebViewHtmlDataActivity.m6186S0(loginKmActivity, loginKmActivity.getString(R.string.user_paper), C7603l.m1974k(htmlEntiy.getContent(), ""));
            }
        }
    }

    /* renamed from: V0 */
    public final void m6706V0(Integer num) {
        C5594i.m7839b().m7891k0().m2583k(C1493w.m21634f(this)).mo2505d(new C6013b(num));
    }

    /* renamed from: W0 */
    public final void m6705W0() {
        C6057j.f24392a.m6619a(this.f24333w, this);
        C8162c.m177c().m168l(new UpdateUserLocalDataEvent());
        setResult(-1);
        finish();
    }

    /* renamed from: X0 */
    private final void m6704X0() {
        ((TextView) findViewById(R$id.tv_register)).setOnClickListener(this);
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(this);
        ((TextView) findViewById(R$id.user_paper)).setOnClickListener(this);
        ((ImageView) findViewById(R$id.iv_finish)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_activity_login_new_sms)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_activity_login_new_forget)).setOnClickListener(this);
    }

    /* renamed from: Y0 */
    private final void m6703Y0() {
        C5160h.m9301q0(this).m9356D(EnumC5152b.FLAG_HIDE_STATUS_BAR).m9345O(R.color.white).m9343Q(true).m9355E();
    }

    /* renamed from: Z0 */
    private final void m6702Z0() {
        EditText editText = (EditText) findViewById(R$id.et_number);
        C7603l.m1981d(editText, "et_number");
        C5677p.m7644b(editText, new C6014c());
        EditText editText2 = (EditText) findViewById(R$id.et_activity_login_km_pwd);
        C7603l.m1981d(editText2, "et_activity_login_km_pwd");
        C5677p.m7644b(editText2, new C6016d());
    }

    /* renamed from: b1 */
    private final void m6700b1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            C1467b0.m21713e(this, getString(R.string.login_account_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1467b0.m21713e(this, getString(R.string.login_pwd_empty));
        } else if (str.length() < 4) {
            C1467b0.m21713e(this, getString(R.string.username_not_rule));
        } else if (str2.length() < 6) {
            C1467b0.m21713e(this, getString(R.string.pwd_not_rule));
        } else {
            C5594i.m7839b().m7880o(str, str2).m2583k(C1493w.m21634f(this)).mo2505d(new C6018e(str2, str, this));
        }
    }

    /* renamed from: c1 */
    public final void m6699c1() {
        final DialogC3421o dialogC3421o = new DialogC3421o(this, "提示", "恭喜您获得一日VIP");
        dialogC3421o.show();
        dialogC3421o.setCancelable(false);
        dialogC3421o.setCanceledOnTouchOutside(false);
        dialogC3421o.m15439d("确定");
        dialogC3421o.m15438e(new DialogC3421o.AbstractC3422a() { // from class: com.limit.cache.ui.page.login.a
            @Override // com.basics.frame.widget.DialogC3421o.AbstractC3422a
            /* renamed from: a */
            public final void mo6620a() {
                LoginKmActivity.m6698d1(dialogC3421o, this);
            }
        });
    }

    /* renamed from: d1 */
    public static final void m6698d1(DialogC3421o dialogC3421o, LoginKmActivity loginKmActivity) {
        C7603l.m1980e(dialogC3421o, "$dialog");
        C7603l.m1980e(loginKmActivity, "this$0");
        dialogC3421o.dismiss();
        loginKmActivity.m6705W0();
    }

    /* renamed from: e1 */
    private final void m6697e1() {
        C5594i.m7839b().m7945O0().m2583k(C1493w.m21634f(this)).mo2505d(new C6019f());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        if (!C3412i.m15482a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.btn_login /* 2131361970 */:
                m6700b1(((EditText) findViewById(R$id.et_number)).getText().toString(), ((EditText) findViewById(R$id.et_activity_login_km_pwd)).getText().toString());
                return;
            case R.id.iv_finish /* 2131362366 */:
                finish();
                return;
            case R.id.tv_activity_login_new_forget /* 2131363038 */:
                C5477j.m8309d0(this, ForgotPwdSmsActivity.class);
                return;
            case R.id.tv_activity_login_new_sms /* 2131363039 */:
                C5477j.m8338E(this);
                return;
            case R.id.tv_register /* 2131363183 */:
                C5477j.m8322U(this, RegisterKmActivity.class);
                return;
            case R.id.user_paper /* 2131363250 */:
                m6697e1();
                return;
            default:
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_login_km);
        f24332v = this;
        m6703Y0();
        m6702Z0();
        m6704X0();
    }
}
