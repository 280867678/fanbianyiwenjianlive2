package com.limit.cache.p348ui.page.login;

import android.os.Bundle;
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
import com.basics.frame.bean.UserInfo;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.bean.OnObRegSuccess;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5505y;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5658e0;
import com.limit.cache.p346h.C5677p;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7607o;

/* renamed from: com.limit.cache.ui.page.login.LoginObActivity */
/* loaded from: classes.dex */
public final class LoginObActivity extends BaseActivity {

    /* renamed from: u */
    private int f24356u;

    /* renamed from: com.limit.cache.ui.page.login.LoginObActivity$a */
    /* loaded from: classes.dex */
    public static final class C6029a extends AbstractC5583c<Object> {
        C6029a() {
            super(LoginObActivity.this, true);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C7603l.m1980e(obj, C6817am.f26898aH);
            LoginObActivity.this.finish();
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginObActivity$b */
    /* loaded from: classes.dex */
    static final class C6030b extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.login.LoginObActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C6031a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ LoginObActivity f24359b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6031a(LoginObActivity loginObActivity) {
                super(1);
                this.f24359b = loginObActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m6650d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6650d(Editable editable) {
                C7603l.m1980e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f24359b.findViewById(R$id.et_username)).getText();
                    C7603l.m1981d(text, "et_username.text");
                    if (!(text.length() == 0)) {
                        Editable text2 = ((EditText) this.f24359b.findViewById(R$id.et_password)).getText();
                        C7603l.m1981d(text2, "et_password.text");
                        if (!(text2.length() == 0)) {
                            LoginObActivity loginObActivity = this.f24359b;
                            int i = R$id.btn_login;
                            ((Button) loginObActivity.findViewById(i)).setEnabled(true);
                            ((Button) this.f24359b.findViewById(i)).setClickable(true);
                            return;
                        }
                    }
                }
                LoginObActivity loginObActivity2 = this.f24359b;
                int i2 = R$id.btn_login;
                ((Button) loginObActivity2.findViewById(i2)).setEnabled(false);
                ((Button) this.f24359b.findViewById(i2)).setClickable(false);
            }
        }

        C6030b() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m6651d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6651d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6031a(LoginObActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginObActivity$c */
    /* loaded from: classes.dex */
    static final class C6032c extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.login.LoginObActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C6033a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ LoginObActivity f24361b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6033a(LoginObActivity loginObActivity) {
                super(1);
                this.f24361b = loginObActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m6648d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6648d(Editable editable) {
                C7603l.m1980e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f24361b.findViewById(R$id.et_username)).getText();
                    C7603l.m1981d(text, "et_username.text");
                    if (!(text.length() == 0)) {
                        Editable text2 = ((EditText) this.f24361b.findViewById(R$id.et_password)).getText();
                        C7603l.m1981d(text2, "et_password.text");
                        if (!(text2.length() == 0)) {
                            LoginObActivity loginObActivity = this.f24361b;
                            int i = R$id.btn_login;
                            ((Button) loginObActivity.findViewById(i)).setEnabled(true);
                            ((Button) this.f24361b.findViewById(i)).setClickable(true);
                            return;
                        }
                    }
                }
                LoginObActivity loginObActivity2 = this.f24361b;
                int i2 = R$id.btn_login;
                ((Button) loginObActivity2.findViewById(i2)).setEnabled(false);
                ((Button) this.f24361b.findViewById(i2)).setClickable(false);
            }
        }

        C6032c() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m6649d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6649d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6033a(LoginObActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginObActivity$d */
    /* loaded from: classes.dex */
    public static final class C6034d extends AbstractC5583c<Object> {
        C6034d() {
            super(LoginObActivity.this, true);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C5505y.m8169a(((EditText) LoginObActivity.this.findViewById(R$id.et_username)).getText().toString(), ((EditText) LoginObActivity.this.findViewById(R$id.et_password)).getText().toString());
            C5477j.m8306g(LoginObActivity.this);
            C8162c.m177c().m168l(new OnObRegSuccess());
            ApplicationC5437b applicationC5437b = ApplicationC5437b.f23061h;
            UserInfo m15538h = applicationC5437b == null ? null : applicationC5437b.m15538h();
            if (m15538h != null) {
                m15538h.setBind_ob(1);
            }
            LoginObActivity.this.finish();
        }
    }

    /* renamed from: Q0 */
    private final void m6659Q0() {
        C5160h.m9301q0(this).m9356D(EnumC5152b.FLAG_HIDE_STATUS_BAR).m9345O(R.color.white).m9343Q(true).m9355E();
    }

    /* renamed from: T0 */
    private final void m6656T0() {
        C5594i.m7839b().m7869s(((EditText) findViewById(R$id.et_username)).getText().toString(), ((EditText) findViewById(R$id.et_password)).getText().toString()).m2583k(C1493w.m21634f(this)).mo2505d(new C6029a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public static final void m6655U0(C7607o c7607o, LoginObActivity loginObActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7603l.m1980e(c7607o, "$isEyeOpen");
        C7603l.m1980e(loginObActivity, "this$0");
        if (c7607o.f29958a) {
            ((ImageView) loginObActivity.findViewById(R$id.ivEye)).setImageResource(R.drawable.icon_eye_close);
            editText = (EditText) loginObActivity.findViewById(R$id.et_password);
            hideReturnsTransformationMethod = PasswordTransformationMethod.getInstance();
        } else {
            ((ImageView) loginObActivity.findViewById(R$id.ivEye)).setImageResource(R.drawable.icon_eye);
            editText = (EditText) loginObActivity.findViewById(R$id.et_password);
            hideReturnsTransformationMethod = HideReturnsTransformationMethod.getInstance();
        }
        editText.setTransformationMethod(hideReturnsTransformationMethod);
        int i = R$id.et_password;
        ((EditText) loginObActivity.findViewById(i)).setSelection(((EditText) loginObActivity.findViewById(i)).length());
        c7607o.f29958a = !c7607o.f29958a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final void m6654V0(LoginObActivity loginObActivity, View view) {
        int i;
        C7603l.m1980e(loginObActivity, "this$0");
        int i2 = R$id.et_username;
        if (TextUtils.isEmpty(((EditText) loginObActivity.findViewById(i2)).getText())) {
            i = R.string.login_account_empty;
        } else {
            int i3 = R$id.et_password;
            if (TextUtils.isEmpty(((EditText) loginObActivity.findViewById(i3)).getText().toString())) {
                i = R.string.login_pwd_empty;
            } else if (((EditText) loginObActivity.findViewById(i2)).getText().length() < 4) {
                i = R.string.username_not_rule;
            } else if (((EditText) loginObActivity.findViewById(i3)).getText().length() >= 6) {
                loginObActivity.m6652X0();
                return;
            } else {
                i = R.string.pwd_not_rule;
            }
        }
        C1467b0.m21713e(loginObActivity, loginObActivity.getString(i));
    }

    /* renamed from: W0 */
    private final void m6653W0() {
        AbstractC5582b m7839b = C5594i.m7839b();
        String obj = ((EditText) findViewById(R$id.et_username)).getText().toString();
        int i = R$id.et_password;
        m7839b.m7877p(obj, ((EditText) findViewById(i)).getText().toString(), ((EditText) findViewById(i)).getText().toString(), "").m2583k(C1493w.m21634f(this)).mo2505d(new C6034d());
    }

    /* renamed from: X0 */
    private final void m6652X0() {
        if (this.f24356u != 1) {
            m6653W0();
        } else {
            m6656T0();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        TextView textView;
        int i;
        super.onCreate(bundle);
        setContentView(R.layout.activity_login_ob);
        Bundle extras = getIntent().getExtras();
        this.f24356u = extras == null ? 0 : extras.getInt("type");
        m6659Q0();
        int i2 = this.f24356u;
        if (i2 != 0) {
            if (i2 == 1) {
                textView = (TextView) findViewById(R$id.tv_title);
                i = R.string.login;
            }
            EditText editText = (EditText) findViewById(R$id.et_username);
            C7603l.m1981d(editText, "et_username");
            C5677p.m7644b(editText, new C6030b());
            EditText editText2 = (EditText) findViewById(R$id.et_password);
            C7603l.m1981d(editText2, "et_password");
            C5677p.m7644b(editText2, new C6032c());
            final C7607o c7607o = new C7607o();
            ((ImageView) findViewById(R$id.ivEye)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LoginObActivity.m6655U0(C7607o.this, this, view);
                }
            });
            ((Button) findViewById(R$id.btn_login)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LoginObActivity.m6654V0(LoginObActivity.this, view);
                }
            });
        }
        ((TextView) findViewById(R$id.tv_des)).setVisibility(8);
        ((ImageView) findViewById(R$id.icLogo)).setVisibility(8);
        ((TextView) findViewById(R$id.app_title)).setVisibility(8);
        textView = (TextView) findViewById(R$id.tv_title);
        i = R.string.account_pwd_set;
        textView.setText(getString(i));
        EditText editText3 = (EditText) findViewById(R$id.et_username);
        C7603l.m1981d(editText3, "et_username");
        C5677p.m7644b(editText3, new C6030b());
        EditText editText22 = (EditText) findViewById(R$id.et_password);
        C7603l.m1981d(editText22, "et_password");
        C5677p.m7644b(editText22, new C6032c());
        final C7607o c7607o2 = new C7607o();
        ((ImageView) findViewById(R$id.ivEye)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginObActivity.m6655U0(C7607o.this, this, view);
            }
        });
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginObActivity.m6654V0(LoginObActivity.this, view);
            }
        });
    }
}
