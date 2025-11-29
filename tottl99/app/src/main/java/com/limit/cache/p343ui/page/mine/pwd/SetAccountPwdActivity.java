package com.limit.cache.p343ui.page.mine.pwd;

import android.content.Intent;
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
import com.basics.frame.bean.EventType;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.widget.C3323f;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p341h.C5528z;
import com.p486fq.p000x2d5a7ca1.R;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7238o;

/* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity */
/* loaded from: classes.dex */
public final class SetAccountPwdActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$a */
    /* loaded from: classes.dex */
    public static final class C5953a extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f22026d;

        /* renamed from: e */
        final /* synthetic */ SetAccountPwdActivity f22027e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5953a(String str, SetAccountPwdActivity setAccountPwdActivity) {
            super(setAccountPwdActivity, true);
            this.f22026d = str;
            this.f22027e = setAccountPwdActivity;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            ApplicationC5319b.f20658h.mo12211n(this.f22026d);
            C1465z.m7463e(this.f22027e, "密码修改成功");
            C7759c.m32683c().mo26425l(new UpdateUserClearInfoEvent());
            C7759c.m32683c().mo26425l(EventType.EVENT_REFRESH_OB_AMOUNT);
            this.f22027e.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$b */
    /* loaded from: classes.dex */
    public static final class C5954b extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C5955a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ SetAccountPwdActivity f22029b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5955a(SetAccountPwdActivity setAccountPwdActivity) {
                super(1);
                this.f22029b = setAccountPwdActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21657d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21657d(Editable editable) {
                C7234l.m30617e(editable, "it");
                this.f22029b.m26157U0();
            }
        }

        C5954b() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21656d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21656d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5955a(SetAccountPwdActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$c */
    /* loaded from: classes.dex */
    public static final class C5956c extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C5957a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ SetAccountPwdActivity f22031b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5957a(SetAccountPwdActivity setAccountPwdActivity) {
                super(1);
                this.f22031b = setAccountPwdActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21659d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21659d(Editable editable) {
                C7234l.m30617e(editable, "it");
                this.f22031b.m26157U0();
            }
        }

        C5956c() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21658d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21658d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5957a(SetAccountPwdActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$d */
    /* loaded from: classes.dex */
    public static final class C5958d extends AbstractC7236m implements AbstractC7209l<C5528z, C7118r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C5959a extends AbstractC7236m implements AbstractC7209l<Editable, C7118r> {

            /* renamed from: b */
            final /* synthetic */ SetAccountPwdActivity f22033b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5959a(SetAccountPwdActivity setAccountPwdActivity) {
                super(1);
                this.f22033b = setAccountPwdActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Editable editable) {
                mo21661d(editable);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21661d(Editable editable) {
                C7234l.m30617e(editable, "it");
                this.f22033b.m26157U0();
            }
        }

        C5958d() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5528z c5528z) {
            mo21660d(c5528z);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21660d(C5528z c5528z) {
            C7234l.m30617e(c5528z, "$this$addTextChangedListener");
            c5528z.mo21180a(new C5959a(SetAccountPwdActivity.this));
        }
    }

    /* renamed from: H0 */
    private final void m26144H0(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            C1465z.m7463e(this, "原密码不能为空");
        } else if (TextUtils.isEmpty(str2)) {
            C1465z.m7463e(this, "新密码不能为空");
        } else if (TextUtils.isEmpty(str3)) {
            C1465z.m7463e(this, "确认密码不能为空");
        } else if (str.length() < 4) {
            C1465z.m7463e(this, getString(R.string.pwd_not_rule));
        } else if (str2.length() < 4) {
            C1465z.m7463e(this, getString(R.string.pwd_not_rule));
        } else if (str3.length() < 4) {
            C1465z.m7463e(this, getString(R.string.pwd_not_rule));
        } else if (!C7234l.m30613a(str2, str3)) {
            C1465z.m7463e(this, "新密码不一致");
        } else if (C7234l.m30613a(str2, str)) {
            C1465z.m7463e(this, "新老密码不能一致");
        } else {
            C5456i.m24297b().mo20989F0(str, str2, str3).mo24599k(C1459v.m7424f(this)).mo24598d(new C5953a(str2, this));
        }
    }

    /* renamed from: I0 */
    private final void m26145I0() {
        ((Button) findViewById(R$id.btn_activity_forget_pwd)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m26146J0(SetAccountPwdActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_activity_forget_pwd_forget)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m26147K0(SetAccountPwdActivity.this, view);
            }
        });
        final C7238o c7238o = new C7238o();
        ((ImageView) findViewById(R$id.iv_set_account_pwd_old)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m26148L0(C7238o.this, this, view);
            }
        });
        final C7238o c7238o2 = new C7238o();
        ((ImageView) findViewById(R$id.iv_set_account_pwd_new)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m26149M0(C7238o.this, this, view);
            }
        });
        final C7238o c7238o3 = new C7238o();
        ((ImageView) findViewById(R$id.iv_set_account_pwd_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m26150N0(C7238o.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public static final void m26146J0(SetAccountPwdActivity setAccountPwdActivity, View view) {
        C7234l.m30617e(setAccountPwdActivity, "this$0");
        if (C3323f.m15249a()) {
            setAccountPwdActivity.m26144H0(((EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_old)).getText().toString(), ((EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_new)).getText().toString(), ((EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_confirm)).getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public static final void m26147K0(SetAccountPwdActivity setAccountPwdActivity, View view) {
        C7234l.m30617e(setAccountPwdActivity, "this$0");
        if (C3323f.m15249a()) {
            C5352i.m23822X(setAccountPwdActivity, ForgotPwdSmsActivity.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public static final void m26148L0(C7238o c7238o, SetAccountPwdActivity setAccountPwdActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7234l.m30617e(c7238o, "$isEyeOpenOld");
        C7234l.m30617e(setAccountPwdActivity, "this$0");
        if (c7238o.f26351a) {
            ((ImageView) setAccountPwdActivity.findViewById(R$id.iv_set_account_pwd_old)).setImageResource(R.drawable.icon_eye_close);
            editText = (EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_old);
            hideReturnsTransformationMethod = PasswordTransformationMethod.getInstance();
        } else {
            ((ImageView) setAccountPwdActivity.findViewById(R$id.iv_set_account_pwd_old)).setImageResource(R.drawable.icon_eye);
            editText = (EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_old);
            hideReturnsTransformationMethod = HideReturnsTransformationMethod.getInstance();
        }
        editText.setTransformationMethod(hideReturnsTransformationMethod);
        int i = R$id.et_set_account_pwd_old;
        ((EditText) setAccountPwdActivity.findViewById(i)).setSelection(((EditText) setAccountPwdActivity.findViewById(i)).length());
        c7238o.f26351a = !c7238o.f26351a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m26149M0(C7238o c7238o, SetAccountPwdActivity setAccountPwdActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7234l.m30617e(c7238o, "$isEyeOpenNew");
        C7234l.m30617e(setAccountPwdActivity, "this$0");
        if (c7238o.f26351a) {
            ((ImageView) setAccountPwdActivity.findViewById(R$id.iv_set_account_pwd_new)).setImageResource(R.drawable.icon_eye_close);
            editText = (EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_new);
            hideReturnsTransformationMethod = PasswordTransformationMethod.getInstance();
        } else {
            ((ImageView) setAccountPwdActivity.findViewById(R$id.iv_set_account_pwd_new)).setImageResource(R.drawable.icon_eye);
            editText = (EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_new);
            hideReturnsTransformationMethod = HideReturnsTransformationMethod.getInstance();
        }
        editText.setTransformationMethod(hideReturnsTransformationMethod);
        int i = R$id.et_set_account_pwd_new;
        ((EditText) setAccountPwdActivity.findViewById(i)).setSelection(((EditText) setAccountPwdActivity.findViewById(i)).length());
        c7238o.f26351a = !c7238o.f26351a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final void m26150N0(C7238o c7238o, SetAccountPwdActivity setAccountPwdActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7234l.m30617e(c7238o, "$isEyeOpenConfirm");
        C7234l.m30617e(setAccountPwdActivity, "this$0");
        if (c7238o.f26351a) {
            ((ImageView) setAccountPwdActivity.findViewById(R$id.iv_set_account_pwd_confirm)).setImageResource(R.drawable.icon_eye_close);
            editText = (EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_confirm);
            hideReturnsTransformationMethod = PasswordTransformationMethod.getInstance();
        } else {
            ((ImageView) setAccountPwdActivity.findViewById(R$id.iv_set_account_pwd_confirm)).setImageResource(R.drawable.icon_eye);
            editText = (EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_confirm);
            hideReturnsTransformationMethod = HideReturnsTransformationMethod.getInstance();
        }
        editText.setTransformationMethod(hideReturnsTransformationMethod);
        int i = R$id.et_set_account_pwd_confirm;
        ((EditText) setAccountPwdActivity.findViewById(i)).setSelection(((EditText) setAccountPwdActivity.findViewById(i)).length());
        c7238o.f26351a = !c7238o.f26351a;
    }

    /* renamed from: O0 */
    private final void m26151O0() {
        EditText editText = (EditText) findViewById(R$id.et_set_account_pwd_old);
        C7234l.m30616d(editText, "et_set_account_pwd_old");
        C5508k.m24452b(editText, new C5954b());
        EditText editText2 = (EditText) findViewById(R$id.et_set_account_pwd_new);
        C7234l.m30616d(editText2, "et_set_account_pwd_new");
        C5508k.m24452b(editText2, new C5956c());
        EditText editText3 = (EditText) findViewById(R$id.et_set_account_pwd_confirm);
        C7234l.m30616d(editText3, "et_set_account_pwd_confirm");
        C5508k.m24452b(editText3, new C5958d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public final void m26157U0() {
        Editable text = ((EditText) findViewById(R$id.et_set_account_pwd_old)).getText();
        C7234l.m30616d(text, "et_set_account_pwd_old.text");
        if (!(text.length() == 0)) {
            Editable text2 = ((EditText) findViewById(R$id.et_set_account_pwd_new)).getText();
            C7234l.m30616d(text2, "et_set_account_pwd_new.text");
            if (!(text2.length() == 0)) {
                Editable text3 = ((EditText) findViewById(R$id.et_set_account_pwd_confirm)).getText();
                C7234l.m30616d(text3, "et_set_account_pwd_confirm.text");
                if (!(text3.length() == 0)) {
                    int i = R$id.btn_activity_forget_pwd;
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
        int i2 = R$id.btn_activity_forget_pwd;
        Button button3 = (Button) findViewById(i2);
        C7234l.m30615c(button3);
        button3.setEnabled(false);
        Button button4 = (Button) findViewById(i2);
        C7234l.m30615c(button4);
        button4.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_set_account_pwd);
        mo12187B0(findViewById(R.id.toolbar));
        m26151O0();
        mo12190F0(getString(R.string.modify_pwd));
        m26145I0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        setResult(-1);
    }
}
