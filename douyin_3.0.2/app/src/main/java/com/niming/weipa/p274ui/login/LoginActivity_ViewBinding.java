package com.niming.weipa.p274ui.login;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.ClearAbleEditText;
import com.niming.framework.widget.TitleView;

/* renamed from: com.niming.weipa.ui.login.LoginActivity_ViewBinding */
/* loaded from: classes2.dex */
public class LoginActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private LoginActivity f28117b;

    /* renamed from: c */
    private View f28118c;

    /* renamed from: d */
    private View f28119d;

    /* renamed from: e */
    private View f28120e;

    @UiThread
    public LoginActivity_ViewBinding(LoginActivity loginActivity) {
        this(loginActivity, loginActivity.getWindow().getDecorView());
    }

    @UiThread
    public LoginActivity_ViewBinding(final LoginActivity loginActivity, View view) {
        this.f28117b = loginActivity;
        loginActivity.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        View a = Utils.m30447a(view, (int) R.id.tv_country_code, "field 'tvCountryCode' and method 'onViewClicked'");
        loginActivity.tvCountryCode = (TextView) Utils.m30441c(a, R.id.tv_country_code, "field 'tvCountryCode'", TextView.class);
        this.f28118c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.login.LoginActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                loginActivity.onViewClicked(view2);
            }
        });
        loginActivity.etAccount = (ClearAbleEditText) Utils.m30443b(view, R.id.et_account, "field 'etAccount'", ClearAbleEditText.class);
        loginActivity.rlAccount = (RelativeLayout) Utils.m30443b(view, R.id.rl_account, "field 'rlAccount'", RelativeLayout.class);
        loginActivity.etValidate = (ClearAbleEditText) Utils.m30443b(view, R.id.et_validate, "field 'etValidate'", ClearAbleEditText.class);
        View a2 = Utils.m30447a(view, (int) R.id.tv_get_code, "field 'tvGetCode' and method 'onViewClicked'");
        loginActivity.tvGetCode = (TextView) Utils.m30441c(a2, R.id.tv_get_code, "field 'tvGetCode'", TextView.class);
        this.f28119d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.login.LoginActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                loginActivity.onViewClicked(view2);
            }
        });
        loginActivity.rlValidate = (RelativeLayout) Utils.m30443b(view, R.id.rl_validate, "field 'rlValidate'", RelativeLayout.class);
        View a3 = Utils.m30447a(view, (int) R.id.tv_login, "field 'tvLogin' and method 'onViewClicked'");
        loginActivity.tvLogin = (TextView) Utils.m30441c(a3, R.id.tv_login, "field 'tvLogin'", TextView.class);
        this.f28120e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.login.LoginActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                loginActivity.onViewClicked(view2);
            }
        });
        loginActivity.ivTitle = (TextView) Utils.m30443b(view, R.id.ivTitle, "field 'ivTitle'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        LoginActivity loginActivity = this.f28117b;
        if (loginActivity != null) {
            this.f28117b = null;
            loginActivity.titleView = null;
            loginActivity.tvCountryCode = null;
            loginActivity.etAccount = null;
            loginActivity.rlAccount = null;
            loginActivity.etValidate = null;
            loginActivity.tvGetCode = null;
            loginActivity.rlValidate = null;
            loginActivity.tvLogin = null;
            loginActivity.ivTitle = null;
            this.f28118c.setOnClickListener(null);
            this.f28118c = null;
            this.f28119d.setOnClickListener(null);
            this.f28119d = null;
            this.f28120e.setOnClickListener(null);
            this.f28120e = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
