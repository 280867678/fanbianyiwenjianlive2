package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.LoginConfirmPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.LoginConfirmActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class LoginConfirmActivity_MembersInjector implements MembersInjector<LoginConfirmActivity> {
    private final Provider<LoginConfirmPresenter> mPresenterProvider;

    public LoginConfirmActivity_MembersInjector(Provider<LoginConfirmPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LoginConfirmActivity> create(Provider<LoginConfirmPresenter> provider) {
        return new LoginConfirmActivity_MembersInjector(provider);
    }

    public void injectMembers(LoginConfirmActivity loginConfirmActivity) {
        BaseActivity_MembersInjector.injectMPresenter(loginConfirmActivity, this.mPresenterProvider.get());
    }
}
