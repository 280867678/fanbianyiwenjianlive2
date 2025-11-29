package com.seven.movie.user.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.CreationCenterNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class CreationCenterNewActivity_MembersInjector implements MembersInjector<CreationCenterNewActivity> {
    private final Provider<CreationCenterNewPresenter> mPresenterProvider;

    public CreationCenterNewActivity_MembersInjector(Provider<CreationCenterNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CreationCenterNewActivity> create(Provider<CreationCenterNewPresenter> provider) {
        return new CreationCenterNewActivity_MembersInjector(provider);
    }

    public void injectMembers(CreationCenterNewActivity creationCenterNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(creationCenterNewActivity, this.mPresenterProvider.get());
    }
}
