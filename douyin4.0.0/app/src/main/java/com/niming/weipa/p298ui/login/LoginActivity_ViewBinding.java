package com.niming.weipa.p298ui.login;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.niming.framework.widget.ClearAbleEditText;
import com.niming.framework.widget.TitleView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.login.LoginActivity_ViewBinding */
/* loaded from: classes2.dex */
public class LoginActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private LoginActivity f31128b;

    /* renamed from: c */
    private View f31129c;

    /* renamed from: d */
    private View f31130d;

    /* renamed from: e */
    private View f31131e;

    @UiThread
    public LoginActivity_ViewBinding(LoginActivity loginActivity) {
        this(loginActivity, loginActivity.getWindow().getDecorView());
    }

    @UiThread
    public LoginActivity_ViewBinding(final LoginActivity loginActivity, View view) {
        this.f31128b = loginActivity;
        loginActivity.titleView = (TitleView) Utils.m34300b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        View a = Utils.m34304a(view, (int) R.id.tv_country_code, "field 'tvCountryCode' and method 'onViewClicked'");
        loginActivity.tvCountryCode = (TextView) Utils.m34298c(a, R.id.tv_country_code, "field 'tvCountryCode'", TextView.class);
        this.f31129c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.login.LoginActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                loginActivity.onViewClicked(view2);
            }
        });
        loginActivity.etAccount = (ClearAbleEditText) Utils.m34300b(view, R.id.et_account, "field 'etAccount'", ClearAbleEditText.class);
        loginActivity.rlAccount = (RelativeLayout) Utils.m34300b(view, R.id.rl_account, "field 'rlAccount'", RelativeLayout.class);
        loginActivity.etValidate = (ClearAbleEditText) Utils.m34300b(view, R.id.et_validate, "field 'etValidate'", ClearAbleEditText.class);
        View a2 = Utils.m34304a(view, (int) R.id.tv_get_code, "field 'tvGetCode' and method 'onViewClicked'");
        loginActivity.tvGetCode = (TextView) Utils.m34298c(a2, R.id.tv_get_code, "field 'tvGetCode'", TextView.class);
        this.f31130d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.login.LoginActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                loginActivity.onViewClicked(view2);
            }
        });
        loginActivity.rlValidate = (RelativeLayout) Utils.m34300b(view, R.id.rl_validate, "field 'rlValidate'", RelativeLayout.class);
        View a3 = Utils.m34304a(view, (int) R.id.tv_login, "field 'tvLogin' and method 'onViewClicked'");
        loginActivity.tvLogin = (TextView) Utils.m34298c(a3, R.id.tv_login, "field 'tvLogin'", TextView.class);
        this.f31131e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.login.LoginActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                loginActivity.onViewClicked(view2);
            }
        });
        loginActivity.ivTitle = (TextView) Utils.m34300b(view, R.id.ivTitle, "field 'ivTitle'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        LoginActivity loginActivity = this.f31128b;
        if (loginActivity != null) {
            this.f31128b = null;
            loginActivity.titleView = null;
            loginActivity.tvCountryCode = null;
            loginActivity.etAccount = null;
            loginActivity.rlAccount = null;
            loginActivity.etValidate = null;
            loginActivity.tvGetCode = null;
            loginActivity.rlValidate = null;
            loginActivity.tvLogin = null;
            loginActivity.ivTitle = null;
            this.f31129c.setOnClickListener(null);
            this.f31129c = null;
            this.f31130d.setOnClickListener(null);
            this.f31130d = null;
            this.f31131e.setOnClickListener(null);
            this.f31131e = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
