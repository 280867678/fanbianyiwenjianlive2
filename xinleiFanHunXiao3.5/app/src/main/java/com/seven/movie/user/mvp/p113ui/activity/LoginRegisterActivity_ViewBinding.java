package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.widget.LoginView;
import com.seven.movie.user.widget.RegisterView;
import com.seven.movie.user.widget.VerficationCodeView;

/* renamed from: com.seven.movie.user.mvp.ui.activity.LoginRegisterActivity_ViewBinding */
/* loaded from: classes6.dex */
public class LoginRegisterActivity_ViewBinding implements Unbinder {
    private LoginRegisterActivity target;

    @UiThread
    public LoginRegisterActivity_ViewBinding(LoginRegisterActivity loginRegisterActivity) {
        this(loginRegisterActivity, loginRegisterActivity.getWindow().getDecorView());
    }

    @UiThread
    public LoginRegisterActivity_ViewBinding(LoginRegisterActivity loginRegisterActivity, View view) {
        this.target = loginRegisterActivity;
        loginRegisterActivity.mSbTitle = (StatusBar) Utils.findRequiredViewAsType(view, C5753R.C5758id.sb_user_title, "field 'mSbTitle'", StatusBar.class);
        loginRegisterActivity.rvRegister = (RegisterView) Utils.findRequiredViewAsType(view, C5753R.C5758id.rv_register, "field 'rvRegister'", RegisterView.class);
        loginRegisterActivity.vcVerfication = (VerficationCodeView) Utils.findRequiredViewAsType(view, C5753R.C5758id.vc_verfication, "field 'vcVerfication'", VerficationCodeView.class);
        loginRegisterActivity.mLoginView = (LoginView) Utils.findRequiredViewAsType(view, C5753R.C5758id.lv_login, "field 'mLoginView'", LoginView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        LoginRegisterActivity loginRegisterActivity = this.target;
        if (loginRegisterActivity != null) {
            this.target = null;
            loginRegisterActivity.mSbTitle = null;
            loginRegisterActivity.rvRegister = null;
            loginRegisterActivity.vcVerfication = null;
            loginRegisterActivity.mLoginView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
