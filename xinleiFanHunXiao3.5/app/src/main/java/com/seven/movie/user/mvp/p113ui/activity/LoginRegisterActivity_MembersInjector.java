package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.LoginRegisterPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.LoginRegisterActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class LoginRegisterActivity_MembersInjector implements MembersInjector<LoginRegisterActivity> {
    private final Provider<LoginRegisterPresenter> mPresenterProvider;

    public LoginRegisterActivity_MembersInjector(Provider<LoginRegisterPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LoginRegisterActivity> create(Provider<LoginRegisterPresenter> provider) {
        return new LoginRegisterActivity_MembersInjector(provider);
    }

    public void injectMembers(LoginRegisterActivity loginRegisterActivity) {
        BaseActivity_MembersInjector.injectMPresenter(loginRegisterActivity, this.mPresenterProvider.get());
    }
}
