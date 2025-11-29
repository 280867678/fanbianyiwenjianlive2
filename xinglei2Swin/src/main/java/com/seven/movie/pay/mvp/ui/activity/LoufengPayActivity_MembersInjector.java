package com.seven.movie.pay.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.LoufengPayPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LoufengPayActivity_MembersInjector implements MembersInjector<LoufengPayActivity> {
    private final Provider<LoufengPayPresenter> mPresenterProvider;

    public LoufengPayActivity_MembersInjector(Provider<LoufengPayPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LoufengPayActivity> create(Provider<LoufengPayPresenter> provider) {
        return new LoufengPayActivity_MembersInjector(provider);
    }

    public void injectMembers(LoufengPayActivity loufengPayActivity) {
        BaseActivity_MembersInjector.injectMPresenter(loufengPayActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
