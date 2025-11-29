package com.seven.movie.pay.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.ModifyPasswordPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ModifyPasswordActivity_MembersInjector implements MembersInjector<ModifyPasswordActivity> {
    private final Provider<ModifyPasswordPresenter> mPresenterProvider;

    public ModifyPasswordActivity_MembersInjector(Provider<ModifyPasswordPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ModifyPasswordActivity> create(Provider<ModifyPasswordPresenter> provider) {
        return new ModifyPasswordActivity_MembersInjector(provider);
    }

    public void injectMembers(ModifyPasswordActivity modifyPasswordActivity) {
        BaseActivity_MembersInjector.injectMPresenter(modifyPasswordActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
