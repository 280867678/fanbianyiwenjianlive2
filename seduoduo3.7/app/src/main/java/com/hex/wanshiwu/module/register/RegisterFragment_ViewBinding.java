package com.hex.wanshiwu.module.register;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;

/* loaded from: classes2.dex */
public class RegisterFragment_ViewBinding implements Unbinder {

    /* renamed from: a */
    public RegisterFragment f28681a;

    @UiThread
    public RegisterFragment_ViewBinding(RegisterFragment registerFragment, View view) {
        this.f28681a = registerFragment;
        registerFragment.login_account = (EditText) Utils.m36106b(view, R.id.login_account, "field 'login_account'", EditText.class);
        registerFragment.reset_password = (EditText) Utils.m36106b(view, R.id.reset_password, "field 'reset_password'", EditText.class);
        registerFragment.reset_password_again = (EditText) Utils.m36106b(view, R.id.reset_password_again, "field 'reset_password_again'", EditText.class);
        registerFragment.registerBtn = (Button) Utils.m36106b(view, R.id.registerBtn, "field 'registerBtn'", Button.class);
        registerFragment.btnlogin = (Button) Utils.m36106b(view, R.id.btnlogin, "field 'btnlogin'", Button.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    /* renamed from: a */
    public void mo8934a() {
        RegisterFragment registerFragment = this.f28681a;
        if (registerFragment != null) {
            this.f28681a = null;
            registerFragment.login_account = null;
            registerFragment.reset_password = null;
            registerFragment.reset_password_again = null;
            registerFragment.registerBtn = null;
            registerFragment.btnlogin = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
