package com.hex.wanshiwu.module.login;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;

/* loaded from: classes2.dex */
public class LoginFragment_ViewBinding implements Unbinder {

    /* renamed from: a */
    public LoginFragment f28672a;

    @UiThread
    public LoginFragment_ViewBinding(LoginFragment loginFragment, View view) {
        this.f28672a = loginFragment;
        loginFragment.loginBtn = (Button) Utils.m36106b(view, R.id.registerBtn, "field 'loginBtn'", Button.class);
        loginFragment.accountEdit = (EditText) Utils.m36106b(view, R.id.login_account, "field 'accountEdit'", EditText.class);
        loginFragment.passwordEdit = (EditText) Utils.m36106b(view, R.id.login_password, "field 'passwordEdit'", EditText.class);
        loginFragment.btnRegister = Utils.m36108a(view, R.id.btnRegister, "field 'btnRegister'");
    }

    @Override // butterknife.Unbinder
    @CallSuper
    /* renamed from: a */
    public void mo8934a() {
        LoginFragment loginFragment = this.f28672a;
        if (loginFragment != null) {
            this.f28672a = null;
            loginFragment.loginBtn = null;
            loginFragment.accountEdit = null;
            loginFragment.passwordEdit = null;
            loginFragment.btnRegister = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
