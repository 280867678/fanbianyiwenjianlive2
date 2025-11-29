package com.seven.movie.cachemovie.mvp.p065ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.cachemovie.mvp.presenter.MyCachePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.cachemovie.mvp.ui.activity.MyCacheActivity_MembersInjector */
/* loaded from: classes9.dex */
public final class MyCacheActivity_MembersInjector implements MembersInjector<MyCacheActivity> {
    private final Provider<MyCachePresenter> mPresenterProvider;

    public MyCacheActivity_MembersInjector(Provider<MyCachePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyCacheActivity> create(Provider<MyCachePresenter> provider) {
        return new MyCacheActivity_MembersInjector(provider);
    }

    public void injectMembers(MyCacheActivity myCacheActivity) {
        BaseActivity_MembersInjector.injectMPresenter(myCacheActivity, this.mPresenterProvider.get());
    }
}
