package com.limit.cache.p348ui.page.login;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.basics.frame.widget.C3412i;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.bean.login.RegisterEntity;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.WebViewHtmlDataActivity;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity */
/* loaded from: classes.dex */
public final class RegisterKmActivity extends PlayerBaseActivity implements View.OnClickListener {

    /* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity$a */
    /* loaded from: classes.dex */
    public static final class C6043a extends AbstractC5583c<UserInfo> {

        /* renamed from: e */
        final /* synthetic */ String f24373e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6043a(String str) {
            super(RegisterKmActivity.this, true);
            this.f24373e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(UserInfo userInfo) {
            RegisterKmActivity.this.m6628T0(userInfo, this.f24373e);
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity$b */
    /* loaded from: classes.dex */
    public static final class C6044b implements TextWatcher {
        C6044b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7603l.m1980e(editable, C6817am.f26892aB);
            if (!(editable.length() == 0)) {
                Editable text = ((EditText) RegisterKmActivity.this.findViewById(R$id.et_activity_register_km_password)).getText();
                C7603l.m1981d(text, "et_activity_register_km_password.text");
                if (!(text.length() == 0)) {
                    RegisterKmActivity registerKmActivity = RegisterKmActivity.this;
                    int i = R$id.btn_finish;
                    Button button = (Button) registerKmActivity.findViewById(i);
                    C7603l.m1982c(button);
                    button.setEnabled(true);
                    Button button2 = (Button) RegisterKmActivity.this.findViewById(i);
                    C7603l.m1982c(button2);
                    button2.setClickable(true);
                    return;
                }
            }
            RegisterKmActivity registerKmActivity2 = RegisterKmActivity.this;
            int i2 = R$id.btn_finish;
            Button button3 = (Button) registerKmActivity2.findViewById(i2);
            C7603l.m1982c(button3);
            button3.setEnabled(false);
            Button button4 = (Button) RegisterKmActivity.this.findViewById(i2);
            C7603l.m1982c(button4);
            button4.setClickable(false);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity$c */
    /* loaded from: classes.dex */
    public static final class C6045c implements TextWatcher {
        C6045c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7603l.m1980e(editable, C6817am.f26892aB);
            if (!(editable.length() == 0)) {
                Editable text = ((EditText) RegisterKmActivity.this.findViewById(R$id.et_activity_register_km_account)).getText();
                C7603l.m1981d(text, "et_activity_register_km_account.text");
                if (!(text.length() == 0)) {
                    RegisterKmActivity registerKmActivity = RegisterKmActivity.this;
                    int i = R$id.btn_finish;
                    Button button = (Button) registerKmActivity.findViewById(i);
                    C7603l.m1982c(button);
                    button.setEnabled(true);
                    Button button2 = (Button) RegisterKmActivity.this.findViewById(i);
                    C7603l.m1982c(button2);
                    button2.setClickable(true);
                    return;
                }
            }
            RegisterKmActivity registerKmActivity2 = RegisterKmActivity.this;
            int i2 = R$id.btn_finish;
            Button button3 = (Button) registerKmActivity2.findViewById(i2);
            C7603l.m1982c(button3);
            button3.setEnabled(false);
            Button button4 = (Button) RegisterKmActivity.this.findViewById(i2);
            C7603l.m1982c(button4);
            button4.setClickable(false);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity$d */
    /* loaded from: classes.dex */
    public static final class C6046d extends AbstractC5583c<RegisterEntity> {
        C6046d() {
            super(RegisterKmActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(RegisterEntity registerEntity) {
            String str = null;
            ApplicationC5437b.f23061h.m15531o(new Auth(registerEntity == null ? null : registerEntity.getUser_id(), registerEntity == null ? null : registerEntity.getToken()));
            RegisterKmActivity registerKmActivity = RegisterKmActivity.this;
            if (registerEntity != null) {
                str = registerEntity.getReg_sms();
            }
            registerKmActivity.m6629S0(str);
        }
    }

    /* renamed from: com.limit.cache.ui.page.login.RegisterKmActivity$e */
    /* loaded from: classes.dex */
    public static final class C6047e extends AbstractC5583c<HtmlEntiy> {
        C6047e() {
            super(RegisterKmActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                RegisterKmActivity registerKmActivity = RegisterKmActivity.this;
                WebViewHtmlDataActivity.m6186S0(registerKmActivity, registerKmActivity.getString(R.string.user_paper), C7603l.m1974k(htmlEntiy.getContent(), ""));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public final void m6629S0(String str) {
        C5594i.m7839b().m7891k0().m2583k(C1493w.m21634f(this)).mo2505d(new C6043a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public final void m6628T0(UserInfo userInfo, String str) {
        C6057j.f24392a.m6619a(userInfo, this);
        if (C7603l.m1984a(str, SdkVersion.MINI_VERSION)) {
            C5477j.m8296q(this, 1);
        } else {
            C8162c.m177c().m168l(new UpdateUserLocalDataEvent());
        }
        LoginKmActivity m6696a = LoginKmActivity.f24331u.m6696a();
        if (m6696a != null) {
            m6696a.finish();
        }
        setResult(-1);
        finish();
    }

    /* renamed from: U0 */
    private final void m6627U0() {
        ImageView imageView = (ImageView) findViewById(R$id.iv_finish);
        C7603l.m1982c(imageView);
        imageView.setOnClickListener(this);
        Button button = (Button) findViewById(R$id.btn_finish);
        C7603l.m1982c(button);
        button.setOnClickListener(this);
        ((TextView) findViewById(R$id.user_paper)).setOnClickListener(this);
        EditText editText = (EditText) findViewById(R$id.et_activity_register_km_account);
        C7603l.m1982c(editText);
        editText.addTextChangedListener(new C6044b());
        EditText editText2 = (EditText) findViewById(R$id.et_activity_register_km_password);
        C7603l.m1982c(editText2);
        editText2.addTextChangedListener(new C6045c());
    }

    /* renamed from: W0 */
    private final void m6625W0(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            C1467b0.m21713e(this, getString(R.string.login_account_empty));
        } else if (TextUtils.isEmpty(str2)) {
            C1467b0.m21713e(this, getString(R.string.login_pwd_empty));
        } else if (str.length() < 4) {
            C1467b0.m21713e(this, getString(R.string.username_not_rule));
        } else if (str2.length() < 6) {
            C1467b0.m21713e(this, getString(R.string.pwd_not_rule));
        } else {
            C5594i.m7839b().m7906f0(str, str2, str3).m2583k(C1493w.m21634f(this)).mo2505d(new C6046d());
        }
    }

    /* renamed from: X0 */
    private final void m6624X0() {
        C5594i.m7839b().m7945O0().m2583k(C1493w.m21634f(this)).mo2505d(new C6047e());
    }

    /* renamed from: V0 */
    public final void m6626V0() {
        C5160h.m9301q0(this).m9356D(EnumC5152b.FLAG_HIDE_STATUS_BAR).m9345O(R.color.white).m9343Q(true).m9355E();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        if (!C3412i.m15482a()) {
            return;
        }
        int id = view.getId();
        if (id != R.id.btn_finish) {
            if (id == R.id.iv_finish) {
                finish();
                return;
            } else if (id != R.id.user_paper) {
                return;
            } else {
                m6624X0();
                return;
            }
        }
        EditText editText = (EditText) findViewById(R$id.et_activity_register_km_account);
        C7603l.m1982c(editText);
        String obj = editText.getText().toString();
        EditText editText2 = (EditText) findViewById(R$id.et_activity_register_km_password);
        C7603l.m1982c(editText2);
        String obj2 = editText2.getText().toString();
        EditText editText3 = (EditText) findViewById(R$id.et_activity_register_km_promo_code);
        C7603l.m1982c(editText3);
        m6625W0(obj, obj2, editText3.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @AbstractC8178m
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_register_km);
        m6626V0();
        m6627U0();
    }
}
