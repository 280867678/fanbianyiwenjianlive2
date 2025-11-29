package com.seven.movie.pay.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.SelectPayPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SelectPayActivity_MembersInjector implements MembersInjector<SelectPayActivity> {
    private final Provider<SelectPayPresenter> mPresenterProvider;

    public SelectPayActivity_MembersInjector(Provider<SelectPayPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SelectPayActivity> create(Provider<SelectPayPresenter> provider) {
        return new SelectPayActivity_MembersInjector(provider);
    }

    public void injectMembers(SelectPayActivity selectPayActivity) {
        BaseActivity_MembersInjector.injectMPresenter(selectPayActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
