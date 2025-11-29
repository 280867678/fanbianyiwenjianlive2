package com.seven.movie.pay.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.NotExistPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class NotExistActivity_MembersInjector implements MembersInjector<NotExistActivity> {
    private final Provider<NotExistPresenter> mPresenterProvider;

    public NotExistActivity_MembersInjector(Provider<NotExistPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<NotExistActivity> create(Provider<NotExistPresenter> provider) {
        return new NotExistActivity_MembersInjector(provider);
    }

    public void injectMembers(NotExistActivity notExistActivity) {
        BaseActivity_MembersInjector.injectMPresenter(notExistActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
