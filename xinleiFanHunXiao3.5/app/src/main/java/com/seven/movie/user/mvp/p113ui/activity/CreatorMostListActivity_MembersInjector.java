package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.CreatorMostListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.CreatorMostListActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class CreatorMostListActivity_MembersInjector implements MembersInjector<CreatorMostListActivity> {
    private final Provider<CreatorMostListPresenter> mPresenterProvider;

    public CreatorMostListActivity_MembersInjector(Provider<CreatorMostListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CreatorMostListActivity> create(Provider<CreatorMostListPresenter> provider) {
        return new CreatorMostListActivity_MembersInjector(provider);
    }

    public void injectMembers(CreatorMostListActivity creatorMostListActivity) {
        BaseActivity_MembersInjector.injectMPresenter(creatorMostListActivity, this.mPresenterProvider.get());
    }
}
