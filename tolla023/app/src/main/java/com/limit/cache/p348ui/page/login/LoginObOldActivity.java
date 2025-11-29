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

/* renamed from: com.limit.cache.ui.page.login.LoginObOldActivity */
/* loaded from: classes.dex */
public final class LoginObOldActivity extends BaseActivity {

    /* renamed from: u */
    private int f24363u;

    /* renamed from: com.limit.cache.ui.page.login.LoginObOldActivity$a */
    /* loaded from: classes.dex */
    public static final class C6035a extends AbstractC5583c<Object> {
        C6035a() {
            super(LoginObOldActivity.this, true);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C7603l.m1980e(obj, C6817am.f26898aH);
            LoginObOldActivity.this.finish();
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginObOldActivity$b */
    /* loaded from: classes.dex */
    static final class C6036b extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.login.LoginObOldActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C6037a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ LoginObOldActivity f24366b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6037a(LoginObOldActivity loginObOldActivity) {
                super(1);
                this.f24366b = loginObOldActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m6636d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6636d(Editable editable) {
                C7603l.m1980e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f24366b.findViewById(R$id.et_username)).getText();
                    C7603l.m1981d(text, "et_username.text");
                    if (!(text.length() == 0)) {
                        Editable text2 = ((EditText) this.f24366b.findViewById(R$id.et_password)).getText();
                        C7603l.m1981d(text2, "et_password.text");
                        if (!(text2.length() == 0)) {
                            Editable text3 = ((EditText) this.f24366b.findViewById(R$id.et_password2)).getText();
                            C7603l.m1981d(text3, "et_password2.text");
                            if (!(text3.length() == 0)) {
                                LoginObOldActivity loginObOldActivity = this.f24366b;
                                int i = R$id.btn_login;
                                ((Button) loginObOldActivity.findViewById(i)).setEnabled(true);
                                ((Button) this.f24366b.findViewById(i)).setClickable(true);
                                return;
                            }
                        }
                    }
                }
                LoginObOldActivity loginObOldActivity2 = this.f24366b;
                int i2 = R$id.btn_login;
                ((Button) loginObOldActivity2.findViewById(i2)).setEnabled(false);
                ((Button) this.f24366b.findViewById(i2)).setClickable(false);
            }
        }

        C6036b() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m6637d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6637d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6037a(LoginObOldActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginObOldActivity$c */
    /* loaded from: classes.dex */
    static final class C6038c extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.login.LoginObOldActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C6039a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ LoginObOldActivity f24368b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6039a(LoginObOldActivity loginObOldActivity) {
                super(1);
                this.f24368b = loginObOldActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m6634d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6634d(Editable editable) {
                C7603l.m1980e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f24368b.findViewById(R$id.et_username)).getText();
                    C7603l.m1981d(text, "et_username.text");
                    if (!(text.length() == 0)) {
                        Editable text2 = ((EditText) this.f24368b.findViewById(R$id.et_password)).getText();
                        C7603l.m1981d(text2, "et_password.text");
                        if (!(text2.length() == 0)) {
                            Editable text3 = ((EditText) this.f24368b.findViewById(R$id.et_password2)).getText();
                            C7603l.m1981d(text3, "et_password2.text");
                            if (!(text3.length() == 0)) {
                                LoginObOldActivity loginObOldActivity = this.f24368b;
                                int i = R$id.btn_login;
                                ((Button) loginObOldActivity.findViewById(i)).setEnabled(true);
                                ((Button) this.f24368b.findViewById(i)).setClickable(true);
                                return;
                            }
                        }
                    }
                }
                LoginObOldActivity loginObOldActivity2 = this.f24368b;
                int i2 = R$id.btn_login;
                ((Button) loginObOldActivity2.findViewById(i2)).setEnabled(false);
                ((Button) this.f24368b.findViewById(i2)).setClickable(false);
            }
        }

        C6038c() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m6635d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6635d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6039a(LoginObOldActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginObOldActivity$d */
    /* loaded from: classes.dex */
    static final class C6040d extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.login.LoginObOldActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C6041a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ LoginObOldActivity f24370b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6041a(LoginObOldActivity loginObOldActivity) {
                super(1);
                this.f24370b = loginObOldActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m6632d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6632d(Editable editable) {
                C7603l.m1980e(editable, "it");
                if (!(editable.length() == 0)) {
                    Editable text = ((EditText) this.f24370b.findViewById(R$id.et_username)).getText();
                    C7603l.m1981d(text, "et_username.text");
                    if (!(text.length() == 0)) {
                        Editable text2 = ((EditText) this.f24370b.findViewById(R$id.et_password)).getText();
                        C7603l.m1981d(text2, "et_password.text");
                        if (!(text2.length() == 0)) {
                            Editable text3 = ((EditText) this.f24370b.findViewById(R$id.et_password2)).getText();
                            C7603l.m1981d(text3, "et_password2.text");
                            if (!(text3.length() == 0)) {
                                LoginObOldActivity loginObOldActivity = this.f24370b;
                                int i = R$id.btn_login;
                                ((Button) loginObOldActivity.findViewById(i)).setEnabled(true);
                                ((Button) this.f24370b.findViewById(i)).setClickable(true);
                                return;
                            }
                        }
                    }
                }
                LoginObOldActivity loginObOldActivity2 = this.f24370b;
                int i2 = R$id.btn_login;
                ((Button) loginObOldActivity2.findViewById(i2)).setEnabled(false);
                ((Button) this.f24370b.findViewById(i2)).setClickable(false);
            }
        }

        C6040d() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m6633d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6633d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6041a(LoginObOldActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.LoginObOldActivity$e */
    /* loaded from: classes.dex */
    public static final class C6042e extends AbstractC5583c<Object> {
        C6042e() {
            super(LoginObOldActivity.this, true);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C5505y.m8169a(((EditText) LoginObOldActivity.this.findViewById(R$id.et_username)).getText().toString(), ((EditText) LoginObOldActivity.this.findViewById(R$id.et_password)).getText().toString());
            C5477j.m8306g(LoginObOldActivity.this);
            C8162c.m177c().m168l(new OnObRegSuccess());
            ApplicationC5437b applicationC5437b = ApplicationC5437b.f23061h;
            UserInfo m15538h = applicationC5437b == null ? null : applicationC5437b.m15538h();
            if (m15538h != null) {
                m15538h.setBind_ob(1);
            }
            LoginObOldActivity.this.finish();
        }
    }

    /* renamed from: Q0 */
    private final void m6647Q0() {
        C5160h.m9301q0(this).m9356D(EnumC5152b.FLAG_HIDE_STATUS_BAR).m9345O(R.color.white).m9343Q(true).m9355E();
    }

    /* renamed from: U0 */
    private final void m6643U0() {
        C5594i.m7839b().m7869s(((EditText) findViewById(R$id.et_username)).getText().toString(), ((EditText) findViewById(R$id.et_password)).getText().toString()).m2583k(C1493w.m21634f(this)).mo2505d(new C6035a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final void m6642V0(C7607o c7607o, LoginObOldActivity loginObOldActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7603l.m1980e(c7607o, "$isEyeOpen");
        C7603l.m1980e(loginObOldActivity, "this$0");
        if (c7607o.f29958a) {
            ((ImageView) loginObOldActivity.findViewById(R$id.ivEye)).setImageResource(R.drawable.icon_eye_close);
            editText = (EditText) loginObOldActivity.findViewById(R$id.et_password);
            hideReturnsTransformationMethod = PasswordTransformationMethod.getInstance();
        } else {
            ((ImageView) loginObOldActivity.findViewById(R$id.ivEye)).setImageResource(R.drawable.icon_eye);
            editText = (EditText) loginObOldActivity.findViewById(R$id.et_password);
            hideReturnsTransformationMethod = HideReturnsTransformationMethod.getInstance();
        }
        editText.setTransformationMethod(hideReturnsTransformationMethod);
        int i = R$id.et_password;
        ((EditText) loginObOldActivity.findViewById(i)).setSelection(((EditText) loginObOldActivity.findViewById(i)).length());
        c7607o.f29958a = !c7607o.f29958a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public static final void m6641W0(C7607o c7607o, LoginObOldActivity loginObOldActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7603l.m1980e(c7607o, "$isEyeOpen2");
        C7603l.m1980e(loginObOldActivity, "this$0");
        if (c7607o.f29958a) {
            ((ImageView) loginObOldActivity.findViewById(R$id.ivEye2)).setImageResource(R.drawable.icon_eye_close);
            editText = (EditText) loginObOldActivity.findViewById(R$id.et_password2);
            hideReturnsTransformationMethod = PasswordTransformationMethod.getInstance();
        } else {
            ((ImageView) loginObOldActivity.findViewById(R$id.ivEye2)).setImageResource(R.drawable.icon_eye);
            editText = (EditText) loginObOldActivity.findViewById(R$id.et_password2);
            hideReturnsTransformationMethod = HideReturnsTransformationMethod.getInstance();
        }
        editText.setTransformationMethod(hideReturnsTransformationMethod);
        int i = R$id.et_password2;
        ((EditText) loginObOldActivity.findViewById(i)).setSelection(((EditText) loginObOldActivity.findViewById(i)).length());
        c7607o.f29958a = !c7607o.f29958a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m6640X0(LoginObOldActivity loginObOldActivity, View view) {
        int i;
        C7603l.m1980e(loginObOldActivity, "this$0");
        int i2 = R$id.et_username;
        if (TextUtils.isEmpty(((EditText) loginObOldActivity.findViewById(i2)).getText())) {
            i = R.string.login_account_empty;
        } else {
            int i3 = R$id.et_password;
            String obj = ((EditText) loginObOldActivity.findViewById(i3)).getText().toString();
            int i4 = R$id.et_password2;
            String obj2 = ((EditText) loginObOldActivity.findViewById(i4)).getText().toString();
            if (TextUtils.isEmpty(obj)) {
                i = R.string.login_pwd_empty;
            } else if (TextUtils.isEmpty(obj2)) {
                i = R.string.sure_login_pwd_empty;
            } else if (!C7603l.m1984a(obj, obj2)) {
                i = R.string.pwd_inconsistent;
            } else if (((EditText) loginObOldActivity.findViewById(i2)).getText().length() < 4) {
                i = R.string.username_not_rule;
            } else if (((EditText) loginObOldActivity.findViewById(i3)).getText().length() >= 6 && ((EditText) loginObOldActivity.findViewById(i4)).getText().toString().length() >= 6) {
                loginObOldActivity.m6638Z0();
                return;
            } else {
                i = R.string.pwd_not_rule;
            }
        }
        C1467b0.m21713e(loginObOldActivity, loginObOldActivity.getString(i));
    }

    /* renamed from: Y0 */
    private final void m6639Y0() {
        C5594i.m7839b().m7877p(((EditText) findViewById(R$id.et_username)).getText().toString(), ((EditText) findViewById(R$id.et_password)).getText().toString(), ((EditText) findViewById(R$id.et_password2)).getText().toString(), ((EditText) findViewById(R$id.et_promo)).getText().toString()).m2583k(C1493w.m21634f(this)).mo2505d(new C6042e());
    }

    /* renamed from: Z0 */
    private final void m6638Z0() {
        if (this.f24363u != 1) {
            m6639Y0();
        } else {
            m6643U0();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        TextView textView;
        int i;
        super.onCreate(bundle);
        setContentView(R.layout.activity_login_ob_old);
        Bundle extras = getIntent().getExtras();
        this.f24363u = extras == null ? 0 : extras.getInt("type");
        m6647Q0();
        int i2 = this.f24363u;
        if (i2 == 0) {
            ((EditText) findViewById(R$id.et_password2)).setVisibility(0);
            ((EditText) findViewById(R$id.et_promo)).setVisibility(8);
            ((TextView) findViewById(R$id.tv_des)).setVisibility(8);
            ((ImageView) findViewById(R$id.icLogo)).setVisibility(8);
            ((TextView) findViewById(R$id.app_title)).setVisibility(8);
            textView = (TextView) findViewById(R$id.tv_title);
            i = R.string.account_pwd_set;
        } else if (i2 != 1) {
            ((EditText) findViewById(R$id.et_promo)).setVisibility(0);
            EditText editText = (EditText) findViewById(R$id.et_username);
            C7603l.m1981d(editText, "et_username");
            C5677p.m7644b(editText, new C6036b());
            EditText editText2 = (EditText) findViewById(R$id.et_password);
            C7603l.m1981d(editText2, "et_password");
            C5677p.m7644b(editText2, new C6038c());
            EditText editText3 = (EditText) findViewById(R$id.et_password2);
            C7603l.m1981d(editText3, "et_password2");
            C5677p.m7644b(editText3, new C6040d());
            final C7607o c7607o = new C7607o();
            ((ImageView) findViewById(R$id.ivEye)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LoginObOldActivity.m6642V0(C7607o.this, this, view);
                }
            });
            final C7607o c7607o2 = new C7607o();
            ((ImageView) findViewById(R$id.ivEye2)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LoginObOldActivity.m6641W0(C7607o.this, this, view);
                }
            });
            ((Button) findViewById(R$id.btn_login)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LoginObOldActivity.m6640X0(LoginObOldActivity.this, view);
                }
            });
        } else {
            ((EditText) findViewById(R$id.et_password2)).setVisibility(8);
            ((EditText) findViewById(R$id.et_promo)).setVisibility(8);
            ((ImageView) findViewById(R$id.ivEye2)).setVisibility(8);
            textView = (TextView) findViewById(R$id.tv_title);
            i = R.string.login;
        }
        textView.setText(getString(i));
        EditText editText4 = (EditText) findViewById(R$id.et_username);
        C7603l.m1981d(editText4, "et_username");
        C5677p.m7644b(editText4, new C6036b());
        EditText editText22 = (EditText) findViewById(R$id.et_password);
        C7603l.m1981d(editText22, "et_password");
        C5677p.m7644b(editText22, new C6038c());
        EditText editText32 = (EditText) findViewById(R$id.et_password2);
        C7603l.m1981d(editText32, "et_password2");
        C5677p.m7644b(editText32, new C6040d());
        final C7607o c7607o3 = new C7607o();
        ((ImageView) findViewById(R$id.ivEye)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginObOldActivity.m6642V0(C7607o.this, this, view);
            }
        });
        final C7607o c7607o22 = new C7607o();
        ((ImageView) findViewById(R$id.ivEye2)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginObOldActivity.m6641W0(C7607o.this, this, view);
            }
        });
        ((Button) findViewById(R$id.btn_login)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.login.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginObOldActivity.m6640X0(LoginObOldActivity.this, view);
            }
        });
    }
}
