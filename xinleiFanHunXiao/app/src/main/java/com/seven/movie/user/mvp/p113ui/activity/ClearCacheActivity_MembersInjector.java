package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.ClearCachePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ClearCacheActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class ClearCacheActivity_MembersInjector implements MembersInjector<ClearCacheActivity> {
    private final Provider<ClearCachePresenter> mPresenterProvider;

    public ClearCacheActivity_MembersInjector(Provider<ClearCachePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ClearCacheActivity> create(Provider<ClearCachePresenter> provider) {
        return new ClearCacheActivity_MembersInjector(provider);
    }

    public void injectMembers(ClearCacheActivity clearCacheActivity) {
        BaseActivity_MembersInjector.injectMPresenter(clearCacheActivity, this.mPresenterProvider.get());
    }
}
