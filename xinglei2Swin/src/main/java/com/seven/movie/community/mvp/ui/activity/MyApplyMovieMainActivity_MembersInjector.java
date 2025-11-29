package com.seven.movie.community.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.MyApplyMovieMainPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MyApplyMovieMainActivity_MembersInjector implements MembersInjector<MyApplyMovieMainActivity> {
    private final Provider<MyApplyMovieMainPresenter> mPresenterProvider;

    public MyApplyMovieMainActivity_MembersInjector(Provider<MyApplyMovieMainPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyApplyMovieMainActivity> create(Provider<MyApplyMovieMainPresenter> provider) {
        return new MyApplyMovieMainActivity_MembersInjector(provider);
    }

    public void injectMembers(MyApplyMovieMainActivity myApplyMovieMainActivity) {
        BaseActivity_MembersInjector.injectMPresenter(myApplyMovieMainActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
