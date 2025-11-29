package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.CreationCenterPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.CreationCenterFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class CreationCenterFragment_MembersInjector implements MembersInjector<CreationCenterFragment> {
    private final Provider<CreationCenterPresenter> mPresenterProvider;

    public CreationCenterFragment_MembersInjector(Provider<CreationCenterPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CreationCenterFragment> create(Provider<CreationCenterPresenter> provider) {
        return new CreationCenterFragment_MembersInjector(provider);
    }

    public void injectMembers(CreationCenterFragment creationCenterFragment) {
        BaseFragment_MembersInjector.injectMPresenter(creationCenterFragment, this.mPresenterProvider.get());
    }
}
