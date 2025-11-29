package com.limit.cache.p342ui.page.mine.pwd;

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
import com.basics.frame.widget.C3341f;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p340h.C5554z;
import com.p481cw.p482x173d658.R;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7265o;

/* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity */
/* loaded from: classes.dex */
public final class SetAccountPwdActivity extends BaseActivity {

    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$a */
    /* loaded from: classes.dex */
    public static final class C5980a extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f24178d;

        /* renamed from: e */
        final /* synthetic */ SetAccountPwdActivity f24179e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5980a(String str, SetAccountPwdActivity setAccountPwdActivity) {
            super(setAccountPwdActivity, true);
            this.f24178d = str;
            this.f24179e = setAccountPwdActivity;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            ApplicationC5344b.f22811h.m14595n(this.f24178d);
            C1483z.m20581e(this.f24179e, "密码修改成功");
            C7786c.m177c().m168l(new UpdateUserClearInfoEvent());
            C7786c.m177c().m168l(EventType.EVENT_REFRESH_OB_AMOUNT);
            this.f24179e.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$b */
    /* loaded from: classes.dex */
    public static final class C5981b extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C5982a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ SetAccountPwdActivity f24181b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5982a(SetAccountPwdActivity setAccountPwdActivity) {
                super(1);
                this.f24181b = setAccountPwdActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m5670d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m5670d(Editable editable) {
                C7261l.m1863e(editable, "it");
                this.f24181b.m5672U0();
            }
        }

        C5981b() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m5671d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m5671d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C5982a(SetAccountPwdActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$c */
    /* loaded from: classes.dex */
    public static final class C5983c extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$c$a */
        /* loaded from: classes.dex */
        public static final class C5984a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ SetAccountPwdActivity f24183b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5984a(SetAccountPwdActivity setAccountPwdActivity) {
                super(1);
                this.f24183b = setAccountPwdActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m5668d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m5668d(Editable editable) {
                C7261l.m1863e(editable, "it");
                this.f24183b.m5672U0();
            }
        }

        C5983c() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m5669d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m5669d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C5984a(SetAccountPwdActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$d */
    /* loaded from: classes.dex */
    public static final class C5985d extends AbstractC7263m implements AbstractC7236l<C5554z, C7145r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.mine.pwd.SetAccountPwdActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C5986a extends AbstractC7263m implements AbstractC7236l<Editable, C7145r> {

            /* renamed from: b */
            final /* synthetic */ SetAccountPwdActivity f24185b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5986a(SetAccountPwdActivity setAccountPwdActivity) {
                super(1);
                this.f24185b = setAccountPwdActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Editable editable) {
                m5666d(editable);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m5666d(Editable editable) {
                C7261l.m1863e(editable, "it");
                this.f24185b.m5672U0();
            }
        }

        C5985d() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5554z c5554z) {
            m5667d(c5554z);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m5667d(C5554z c5554z) {
            C7261l.m1863e(c5554z, "$this$addTextChangedListener");
            c5554z.m6922a(new C5986a(SetAccountPwdActivity.this));
        }
    }

    /* renamed from: H0 */
    private final void m5685H0(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            C1483z.m20581e(this, "原密码不能为空");
        } else if (TextUtils.isEmpty(str2)) {
            C1483z.m20581e(this, "新密码不能为空");
        } else if (TextUtils.isEmpty(str3)) {
            C1483z.m20581e(this, "确认密码不能为空");
        } else if (str.length() < 4) {
            C1483z.m20581e(this, getString(R.string.pwd_not_rule));
        } else if (str2.length() < 4) {
            C1483z.m20581e(this, getString(R.string.pwd_not_rule));
        } else if (str3.length() < 4) {
            C1483z.m20581e(this, getString(R.string.pwd_not_rule));
        } else if (!C7261l.m1867a(str2, str3)) {
            C1483z.m20581e(this, "新密码不一致");
        } else if (C7261l.m1867a(str2, str)) {
            C1483z.m20581e(this, "新老密码不能一致");
        } else {
            C5482i.m7101b().m7202F0(str, str2, str3).m2454k(C1477v.m20621f(this)).mo2376d(new C5980a(str2, this));
        }
    }

    /* renamed from: I0 */
    private final void m5684I0() {
        ((Button) findViewById(R$id.btn_activity_forget_pwd)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m5683J0(SetAccountPwdActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_activity_forget_pwd_forget)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m5682K0(SetAccountPwdActivity.this, view);
            }
        });
        final C7265o c7265o = new C7265o();
        ((ImageView) findViewById(R$id.iv_set_account_pwd_old)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m5681L0(C7265o.this, this, view);
            }
        });
        final C7265o c7265o2 = new C7265o();
        ((ImageView) findViewById(R$id.iv_set_account_pwd_new)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m5680M0(C7265o.this, this, view);
            }
        });
        final C7265o c7265o3 = new C7265o();
        ((ImageView) findViewById(R$id.iv_set_account_pwd_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.pwd.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetAccountPwdActivity.m5679N0(C7265o.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public static final void m5683J0(SetAccountPwdActivity setAccountPwdActivity, View view) {
        C7261l.m1863e(setAccountPwdActivity, "this$0");
        if (C3341f.m14558a()) {
            setAccountPwdActivity.m5685H0(((EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_old)).getText().toString(), ((EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_new)).getText().toString(), ((EditText) setAccountPwdActivity.findViewById(R$id.et_set_account_pwd_confirm)).getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public static final void m5682K0(SetAccountPwdActivity setAccountPwdActivity, View view) {
        C7261l.m1863e(setAccountPwdActivity, "this$0");
        if (C3341f.m14558a()) {
            C5377i.m7514X(setAccountPwdActivity, ForgotPwdSmsActivity.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public static final void m5681L0(C7265o c7265o, SetAccountPwdActivity setAccountPwdActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7261l.m1863e(c7265o, "$isEyeOpenOld");
        C7261l.m1863e(setAccountPwdActivity, "this$0");
        if (c7265o.f29200a) {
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
        c7265o.f29200a = !c7265o.f29200a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m5680M0(C7265o c7265o, SetAccountPwdActivity setAccountPwdActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7261l.m1863e(c7265o, "$isEyeOpenNew");
        C7261l.m1863e(setAccountPwdActivity, "this$0");
        if (c7265o.f29200a) {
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
        c7265o.f29200a = !c7265o.f29200a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final void m5679N0(C7265o c7265o, SetAccountPwdActivity setAccountPwdActivity, View view) {
        EditText editText;
        TransformationMethod hideReturnsTransformationMethod;
        C7261l.m1863e(c7265o, "$isEyeOpenConfirm");
        C7261l.m1863e(setAccountPwdActivity, "this$0");
        if (c7265o.f29200a) {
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
        c7265o.f29200a = !c7265o.f29200a;
    }

    /* renamed from: O0 */
    private final void m5678O0() {
        EditText editText = (EditText) findViewById(R$id.et_set_account_pwd_old);
        C7261l.m1864d(editText, "et_set_account_pwd_old");
        C5534k.m6989b(editText, new C5981b());
        EditText editText2 = (EditText) findViewById(R$id.et_set_account_pwd_new);
        C7261l.m1864d(editText2, "et_set_account_pwd_new");
        C5534k.m6989b(editText2, new C5983c());
        EditText editText3 = (EditText) findViewById(R$id.et_set_account_pwd_confirm);
        C7261l.m1864d(editText3, "et_set_account_pwd_confirm");
        C5534k.m6989b(editText3, new C5985d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public final void m5672U0() {
        Editable text = ((EditText) findViewById(R$id.et_set_account_pwd_old)).getText();
        C7261l.m1864d(text, "et_set_account_pwd_old.text");
        if (!(text.length() == 0)) {
            Editable text2 = ((EditText) findViewById(R$id.et_set_account_pwd_new)).getText();
            C7261l.m1864d(text2, "et_set_account_pwd_new.text");
            if (!(text2.length() == 0)) {
                Editable text3 = ((EditText) findViewById(R$id.et_set_account_pwd_confirm)).getText();
                C7261l.m1864d(text3, "et_set_account_pwd_confirm.text");
                if (!(text3.length() == 0)) {
                    int i = R$id.btn_activity_forget_pwd;
                    Button button = (Button) findViewById(i);
                    C7261l.m1865c(button);
                    button.setEnabled(true);
                    Button button2 = (Button) findViewById(i);
                    C7261l.m1865c(button2);
                    button2.setClickable(true);
                    return;
                }
            }
        }
        int i2 = R$id.btn_activity_forget_pwd;
        Button button3 = (Button) findViewById(i2);
        C7261l.m1865c(button3);
        button3.setEnabled(false);
        Button button4 = (Button) findViewById(i2);
        C7261l.m1865c(button4);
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
        m14616B0(findViewById(R.id.toolbar));
        m5678O0();
        m14612F0(getString(R.string.modify_pwd));
        m5684I0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        setResult(-1);
    }
}
