package com.seven.movie.lvideo.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.SelectPicPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SelectPicActivity_MembersInjector implements MembersInjector<SelectPicActivity> {
    private final Provider<SelectPicPresenter> mPresenterProvider;

    public SelectPicActivity_MembersInjector(Provider<SelectPicPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SelectPicActivity> create(Provider<SelectPicPresenter> provider) {
        return new SelectPicActivity_MembersInjector(provider);
    }

    public void injectMembers(SelectPicActivity selectPicActivity) {
        BaseActivity_MembersInjector.injectMPresenter(selectPicActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
