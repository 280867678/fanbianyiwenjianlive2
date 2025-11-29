package com.seven.movie.user.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.SystemMessagePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class SystemMessageFragment_MembersInjector implements MembersInjector<SystemMessageFragment> {
    private final Provider<SystemMessagePresenter> mPresenterProvider;

    public SystemMessageFragment_MembersInjector(Provider<SystemMessagePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SystemMessageFragment> create(Provider<SystemMessagePresenter> provider) {
        return new SystemMessageFragment_MembersInjector(provider);
    }

    public void injectMembers(SystemMessageFragment systemMessageFragment) {
        BaseFragment_MembersInjector.injectMPresenter(systemMessageFragment, this.mPresenterProvider.get());
    }
}
