package com.seven.movie.actress.mvp.p059ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.actress.mvp.presenter.ActressInfoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.actress.mvp.ui.fragment.ActressInfoFragment_MembersInjector */
/* loaded from: classes8.dex */
public final class ActressInfoFragment_MembersInjector implements MembersInjector<ActressInfoFragment> {
    private final Provider<ActressInfoPresenter> mPresenterProvider;

    public ActressInfoFragment_MembersInjector(Provider<ActressInfoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ActressInfoFragment> create(Provider<ActressInfoPresenter> provider) {
        return new ActressInfoFragment_MembersInjector(provider);
    }

    public void injectMembers(ActressInfoFragment actressInfoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(actressInfoFragment, this.mPresenterProvider.get());
    }
}
