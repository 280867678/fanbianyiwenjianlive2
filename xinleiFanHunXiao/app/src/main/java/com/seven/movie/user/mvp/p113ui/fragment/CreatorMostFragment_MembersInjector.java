package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.CreatorMostPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.CreatorMostFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class CreatorMostFragment_MembersInjector implements MembersInjector<CreatorMostFragment> {
    private final Provider<CreatorMostPresenter> mPresenterProvider;

    public CreatorMostFragment_MembersInjector(Provider<CreatorMostPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CreatorMostFragment> create(Provider<CreatorMostPresenter> provider) {
        return new CreatorMostFragment_MembersInjector(provider);
    }

    public void injectMembers(CreatorMostFragment creatorMostFragment) {
        BaseFragment_MembersInjector.injectMPresenter(creatorMostFragment, this.mPresenterProvider.get());
    }
}
