package com.limit.cache.p342ui.page.login;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.basics.frame.widget.C3341f;
import com.gyf.immersionbar.C5087h;
import com.gyf.immersionbar.EnumC5079b;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.bean.login.RegisterEntity;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.main.WebViewHtmlDataActivity;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity */
/* loaded from: classes.dex */
public final class RegisterKmActivity extends PlayerBaseActivity implements View.OnClickListener {

    /* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity$a */
    /* loaded from: classes.dex */
    public static final class C5773a extends AbstractC5471c<UserInfo> {

        /* renamed from: e */
        final /* synthetic */ String f23774e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5773a(String str) {
            super(RegisterKmActivity.this, true);
            this.f23774e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(UserInfo userInfo) {
            RegisterKmActivity.this.m6305J0(userInfo, this.f23774e);
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity$b */
    /* loaded from: classes.dex */
    public static final class C5774b implements TextWatcher {
        C5774b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7261l.m1863e(editable, C6475am.f26134aB);
            if (!(editable.length() == 0)) {
                Editable text = ((EditText) RegisterKmActivity.this.findViewById(R$id.et_activity_register_km_password)).getText();
                C7261l.m1864d(text, "et_activity_register_km_password.text");
                if (!(text.length() == 0)) {
                    RegisterKmActivity registerKmActivity = RegisterKmActivity.this;
                    int i = R$id.btn_finish;
                    Button button = (Button) registerKmActivity.findViewById(i);
                    C7261l.m1865c(button);
                    button.setEnabled(true);
                    Button button2 = (Button) RegisterKmActivity.this.findViewById(i);
                    C7261l.m1865c(button2);
                    button2.setClickable(true);
                    return;
                }
            }
            RegisterKmActivity registerKmActivity2 = RegisterKmActivity.this;
            int i2 = R$id.btn_finish;
            Button button3 = (Button) registerKmActivity2.findViewById(i2);
            C7261l.m1865c(button3);
            button3.setEnabled(false);
            Button button4 = (Button) RegisterKmActivity.this.findViewById(i2);
            C7261l.m1865c(button4);
            button4.setClickable(false);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7261l.m1863e(charSequence, C6475am.f26134aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7261l.m1863e(charSequence, C6475am.f26134aB);
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity$c */
    /* loaded from: classes.dex */
    public static final class C5775c implements TextWatcher {
        C5775c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7261l.m1863e(editable, C6475am.f26134aB);
            if (!(editable.length() == 0)) {
                Editable text = ((EditText) RegisterKmActivity.this.findViewById(R$id.et_activity_register_km_account)).getText();
                C7261l.m1864d(text, "et_activity_register_km_account.text");
                if (!(text.length() == 0)) {
                    RegisterKmActivity registerKmActivity = RegisterKmActivity.this;
                    int i = R$id.btn_finish;
                    Button button = (Button) registerKmActivity.findViewById(i);
                    C7261l.m1865c(button);
                    button.setEnabled(true);
                    Button button2 = (Button) RegisterKmActivity.this.findViewById(i);
                    C7261l.m1865c(button2);
                    button2.setClickable(true);
                    return;
                }
            }
            RegisterKmActivity registerKmActivity2 = RegisterKmActivity.this;
            int i2 = R$id.btn_finish;
            Button button3 = (Button) registerKmActivity2.findViewById(i2);
            C7261l.m1865c(button3);
            button3.setEnabled(false);
            Button button4 = (Button) RegisterKmActivity.this.findViewById(i2);
            C7261l.m1865c(button4);
            button4.setClickable(false);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7261l.m1863e(charSequence, C6475am.f26134aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7261l.m1863e(charSequence, C6475am.f26134aB);
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity$d */
    /* loaded from: classes.dex */
    public static final class C5776d extends AbstractC5471c<RegisterEntity> {
        C5776d() {
            super(RegisterKmActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(RegisterEntity registerEntity) {
            String str = null;
            ApplicationC5344b.f22811h.m14594o(new Auth(registerEntity == null ? null : registerEntity.getUser_id(), registerEntity == null ? null : registerEntity.getToken()));
            RegisterKmActivity registerKmActivity = RegisterKmActivity.this;
            if (registerEntity != null) {
                str = registerEntity.getReg_sms();
            }
            registerKmActivity.m6306I0(str);
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity$e */
    /* loaded from: classes.dex */
    public static final class C5777e extends AbstractC5471c<HtmlEntiy> {
        C5777e() {
            super(RegisterKmActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                RegisterKmActivity registerKmActivity = RegisterKmActivity.this;
                WebViewHtmlDataActivity.m5911I0(registerKmActivity, registerKmActivity.getString(R.string.user_paper), C7261l.m1857k(htmlEntiy.getContent(), ""));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I0 */
    public final void m6306I0(String str) {
        C5482i.m7101b().m7171W().m2454k(C1477v.m20621f(this)).mo2376d(new C5773a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public final void m6305J0(UserInfo userInfo, String str) {
        C5782e.f23785a.m6296a(userInfo, this);
        if (C7261l.m1867a(str, SdkVersion.MINI_VERSION)) {
            C5377i.m7501m(this, 1);
        } else {
            C7786c.m177c().m168l(new UpdateUserLocalDataEvent());
        }
        LoginKmActivity m6345a = LoginKmActivity.f23748u.m6345a();
        if (m6345a != null) {
            m6345a.finish();
        }
        setResult(-1);
        finish();
    }

    /* renamed from: K0 */
    private final void m6304K0() {
        ImageView imageView = (ImageView) findViewById(R$id.iv_finish);
        C7261l.m1865c(imageView);
        imageView.setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_login);
        C7261l.m1865c(linearLayout);
        linearLayout.setOnClickListener(this);
        Button button = (Button) findViewById(R$id.btn_finish);
        C7261l.m1865c(button);
        button.setOnClickListener(this);
        ((TextView) findViewById(R$id.user_paper)).setOnClickListener(this);
        EditText editText = (EditText) findViewById(R$id.et_activity_register_km_account);
        C7261l.m1865c(editText);
        editText.addTextChangedListener(new C5774b());
        EditText editText2 = (EditText) findViewById(R$id.et_activity_register_km_password);
        C7261l.m1865c(editText2);
        editText2.addTextChangedListener(new C5775c());
    }

    /* renamed from: M0 */
    private final void m6302M0(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            C1483z.m20581e(this, getString(R.string.login_account_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1483z.m20581e(this, getString(R.string.login_pwd_empty));
        } else if (str.length() < 4) {
            C1483z.m20581e(this, getString(R.string.username_not_rule));
        } else if (str2.length() < 6) {
            C1483z.m20581e(this, getString(R.string.pwd_not_rule));
        } else {
            C5482i.m7101b().m7177S(str, str2, str3).m2454k(C1477v.m20621f(this)).mo2376d(new C5776d());
        }
    }

    /* renamed from: N0 */
    private final void m6301N0() {
        C5482i.m7101b().m7126u0().m2454k(C1477v.m20621f(this)).mo2376d(new C5777e());
    }

    /* renamed from: L0 */
    public final void m6303L0() {
        C5087h.m8391q0(this).m8446D(EnumC5079b.FLAG_HIDE_STATUS_BAR).m8435O(R.color.white).m8433Q(true).m8445E();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        if (!C3341f.m14558a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.btn_finish /* 2131361952 */:
                EditText editText = (EditText) findViewById(R$id.et_activity_register_km_account);
                C7261l.m1865c(editText);
                String obj = editText.getText().toString();
                EditText editText2 = (EditText) findViewById(R$id.et_activity_register_km_password);
                C7261l.m1865c(editText2);
                String obj2 = editText2.getText().toString();
                EditText editText3 = (EditText) findViewById(R$id.et_activity_register_km_promo_code);
                C7261l.m1865c(editText3);
                m6302M0(obj, obj2, editText3.getText().toString());
                return;
            case R.id.iv_finish /* 2131362276 */:
            case R.id.ll_login /* 2131362365 */:
                finish();
                return;
            case R.id.user_paper /* 2131362990 */:
                m6301N0();
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @AbstractC7802m
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_register_km);
        m6303L0();
        m6304K0();
    }
}
