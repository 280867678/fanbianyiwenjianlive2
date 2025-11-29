package com.limit.cache.p348ui.page.mine.pwd;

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
import com.basics.frame.widget.C3412i;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5658e0;
import com.limit.cache.p346h.C5677p;
import com.p490wr.p491xf0493707.R;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7607o;

/* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity */
/* loaded from: classes.dex */
public final class SetAccountPwdActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$a */
    /* loaded from: classes.dex */
    public static final class C6273a extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f24826d;

        /* renamed from: e */
        final /* synthetic */ SetAccountPwdActivity f24827e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6273a(String str, SetAccountPwdActivity setAccountPwdActivity) {
            super(setAccountPwdActivity, true);
            this.f24826d = str;
            this.f24827e = setAccountPwdActivity;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            ApplicationC5437b.f23061h.m15532n(this.f24826d);
            C1467b0.m21713e(this.f24827e, "密码修改成功");
            C8162c.m177c().m168l(new UpdateUserClearInfoEvent());
            C8162c.m177c().m168l(EventType.EVENT_REFRESH_OB_AMOUNT);
            this.f24827e.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$b */
    /* loaded from: classes.dex */
    public static final class C6274b extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C6275a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ SetAccountPwdActivity f24829b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6275a(SetAccountPwdActivity setAccountPwdActivity) {
                super(1);
                this.f24829b = setAccountPwdActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m5936d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m5936d(Editable editable) {
                C7603l.m1980e(editable, "it");
                this.f24829b.m5938e1();
            }
        }

        C6274b() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m5937d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m5937d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6275a(SetAccountPwdActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$c */
    /* loaded from: classes.dex */
    public static final class C6276c extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C6277a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ SetAccountPwdActivity f24831b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6277a(SetAccountPwdActivity setAccountPwdActivity) {
                super(1);
                this.f24831b = setAccountPwdActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m5934d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m5934d(Editable editable) {
                C7603l.m1980e(editable, "it");
                this.f24831b.m5938e1();
            }
        }

        C6276c() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m5935d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m5935d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6277a(SetAccountPwdActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$d */
    /* loaded from: classes.dex */
    public static final class C6278d extends AbstractC7605m implements AbstractC7578l<C5658e0, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C6279a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ SetAccountPwdActivity f24833b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6279a(SetAccountPwdActivity setAccountPwdActivity) {
                super(1);
                this.f24833b = setAccountPwdActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m5932d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m5932d(Editable editable) {
                C7603l.m1980e(editable, "it");
                this.f24833b.m5938e1();
            }
        }

        C6278d() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5658e0 c5658e0) {
            m5933d(c5658e0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m5933d(C5658e0 c5658e0) {
            C7603l.m1980e(c5658e0, "$this$addTextChangedListener");
            c5658e0.m7676a(new C6279a(SetAccountPwdActivity.this));
        }
    }

    /* renamed from: R0 */
    private final void m5951R0(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            C1467b0.m21713e(this, "原密码不能为空");
        } else if (TextUtils.isEmpty(str2)) {
            C1467b0.m21713e(this, "新密码不能为空");
        } else if (TextUtils.isEmpty(str3)) {
            C1467b0.m21713e(this, "确认密码不能为空");
        } else if (str.length() < 4) {
            C1467b0.m21713e(this, getString(R.string.pwd_not_rule));
        } else if (str2.length() < 4) {
            C1467b0.m21713e(this, getString(R.string.pwd_not_rule));
        } else if (str3.length() < 4) {
            C1467b0.m21713e(this, getString(R.string.pwd_not_rule));
        } else if (!C7603l.m1984a(str2, str3)) {
            C1467b0.m21713e(this, "新密码不一致");
        } else if (C7603l.m1984a(str2, str)) {
            C1467b0.m21713e(this, "新老密码不能一致");
        } else {
            C5594i.m7839b().m7917b1(str, str2, str3).m2583k(C1493w.m21634f(this)).mo2505d(new C6273a(str2, this));
        }
    }

    /* renamed from: S0 */
    private final void m5950S0() {
        ((Button) findViewById(R$id.btn_activity_forget_pwd)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m5949T0(SetAccountPwdActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_activity_forget_pwd_forget)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m5948U0(SetAccountPwdActivity.this, view);
            }
        });
        final C7607o c7607o = new C7607o();
        ((ImageView) findViewById(R$id.iv_set_account_pwd_old)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m5947V0(C7607o.this, this, view);
            }
        });
        final C7607o c7607o2 = new C7607o();
        ((ImageView) findViewById(R$id.iv_set_account_pwd_new)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m5946W0(C7607o.this, this, view);
            }
        });
        final C7607o c7607o3 = new C7607o();
        ((ImageView) findViewById(R$id.iv_set_account_pwd_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m5945X0(C7607o.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m5949T0(SetAccountPwdActivity setAccountPwdActivity, View view) {
        C7603l.m1980e(setAccountPwdActivity, "this$0");
        if (C3412i.m15482a()) {
            setAccountPwdActivity.m5951R0(((EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_old)).getText().toString(), ((EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_new)).getText().toString(), ((EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_confirm)).getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public static final void m5948U0(SetAccountPwdActivity setAccountPwdActivity, View view) {
        C7603l.m1980e(setAccountPwdActivity, "this$0");
        if (C3412i.m15482a()) {
            C5477j.m8309d0(setAccountPwdActivity, ForgotPwdSmsActivity.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final void m5947V0(C7607o c7607o, SetAccountPwdActivity setAccountPwdActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7603l.m1980e(c7607o, "$isEyeOpenOld");
        C7603l.m1980e(setAccountPwdActivity, "this$0");
        if (c7607o.f29958a) {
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
        c7607o.f29958a = !c7607o.f29958a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public static final void m5946W0(C7607o c7607o, SetAccountPwdActivity setAccountPwdActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7603l.m1980e(c7607o, "$isEyeOpenNew");
        C7603l.m1980e(setAccountPwdActivity, "this$0");
        if (c7607o.f29958a) {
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
        c7607o.f29958a = !c7607o.f29958a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m5945X0(C7607o c7607o, SetAccountPwdActivity setAccountPwdActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7603l.m1980e(c7607o, "$isEyeOpenConfirm");
        C7603l.m1980e(setAccountPwdActivity, "this$0");
        if (c7607o.f29958a) {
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
        c7607o.f29958a = !c7607o.f29958a;
    }

    /* renamed from: Y0 */
    private final void m5944Y0() {
        EditText editText = (EditText) findViewById(R$id.et_set_account_pwd_old);
        C7603l.m1981d(editText, "et_set_account_pwd_old");
        C5677p.m7644b(editText, new C6274b());
        EditText editText2 = (EditText) findViewById(R$id.et_set_account_pwd_new);
        C7603l.m1981d(editText2, "et_set_account_pwd_new");
        C5677p.m7644b(editText2, new C6276c());
        EditText editText3 = (EditText) findViewById(R$id.et_set_account_pwd_confirm);
        C7603l.m1981d(editText3, "et_set_account_pwd_confirm");
        C5677p.m7644b(editText3, new C6278d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e1 */
    public final void m5938e1() {
        Editable text = ((EditText) findViewById(R$id.et_set_account_pwd_old)).getText();
        C7603l.m1981d(text, "et_set_account_pwd_old.text");
        if (!(text.length() == 0)) {
            Editable text2 = ((EditText) findViewById(R$id.et_set_account_pwd_new)).getText();
            C7603l.m1981d(text2, "et_set_account_pwd_new.text");
            if (!(text2.length() == 0)) {
                Editable text3 = ((EditText) findViewById(R$id.et_set_account_pwd_confirm)).getText();
                C7603l.m1981d(text3, "et_set_account_pwd_confirm.text");
                if (!(text3.length() == 0)) {
                    int i = R$id.btn_activity_forget_pwd;
                    Button button = (Button) findViewById(i);
                    C7603l.m1982c(button);
                    button.setEnabled(true);
                    Button button2 = (Button) findViewById(i);
                    C7603l.m1982c(button2);
                    button2.setClickable(true);
                    return;
                }
            }
        }
        int i2 = R$id.btn_activity_forget_pwd;
        Button button3 = (Button) findViewById(i2);
        C7603l.m1982c(button3);
        button3.setEnabled(false);
        Button button4 = (Button) findViewById(i2);
        C7603l.m1982c(button4);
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
        m15552L0(findViewById(R.id.toolbar));
        m5944Y0();
        m15548P0(getString(R.string.modify_pwd));
        m5950S0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        setResult(-1);
    }
}
