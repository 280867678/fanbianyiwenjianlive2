package com.seven.movie.community.mvp.p073ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.community.mvp.presenter.MyApplyMovieMainPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.activity.MyApplyMovieMainActivity_MembersInjector */
/* loaded from: classes11.dex */
public final class MyApplyMovieMainActivity_MembersInjector implements MembersInjector<MyApplyMovieMainActivity> {
    private final Provider<MyApplyMovieMainPresenter> mPresenterProvider;

    public MyApplyMovieMainActivity_MembersInjector(Provider<MyApplyMovieMainPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyApplyMovieMainActivity> create(Provider<MyApplyMovieMainPresenter> provider) {
        return new MyApplyMovieMainActivity_MembersInjector(provider);
    }

    public void injectMembers(MyApplyMovieMainActivity myApplyMovieMainActivity) {
        BaseActivity_MembersInjector.injectMPresenter(myApplyMovieMainActivity, this.mPresenterProvider.get());
    }
}
