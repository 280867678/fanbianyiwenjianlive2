package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.SystemPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.SystemActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class SystemActivity_MembersInjector implements MembersInjector<SystemActivity> {
    private final Provider<SystemPresenter> mPresenterProvider;

    public SystemActivity_MembersInjector(Provider<SystemPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SystemActivity> create(Provider<SystemPresenter> provider) {
        return new SystemActivity_MembersInjector(provider);
    }

    public void injectMembers(SystemActivity systemActivity) {
        BaseActivity_MembersInjector.injectMPresenter(systemActivity, this.mPresenterProvider.get());
    }
}
