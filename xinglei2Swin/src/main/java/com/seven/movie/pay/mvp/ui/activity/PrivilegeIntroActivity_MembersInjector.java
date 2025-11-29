package com.seven.movie.pay.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.PrivilegeIntroPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class PrivilegeIntroActivity_MembersInjector implements MembersInjector<PrivilegeIntroActivity> {
    private final Provider<PrivilegeIntroPresenter> mPresenterProvider;

    public PrivilegeIntroActivity_MembersInjector(Provider<PrivilegeIntroPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PrivilegeIntroActivity> create(Provider<PrivilegeIntroPresenter> provider) {
        return new PrivilegeIntroActivity_MembersInjector(provider);
    }

    public void injectMembers(PrivilegeIntroActivity privilegeIntroActivity) {
        BaseActivity_MembersInjector.injectMPresenter(privilegeIntroActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
