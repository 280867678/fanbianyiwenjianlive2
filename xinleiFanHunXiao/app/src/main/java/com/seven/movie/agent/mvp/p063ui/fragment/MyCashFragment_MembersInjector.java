package com.seven.movie.agent.mvp.p063ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.agent.mvp.presenter.MyCashPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.fragment.MyCashFragment_MembersInjector */
/* loaded from: classes9.dex */
public final class MyCashFragment_MembersInjector implements MembersInjector<MyCashFragment> {
    private final Provider<MyCashPresenter> mPresenterProvider;

    public MyCashFragment_MembersInjector(Provider<MyCashPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyCashFragment> create(Provider<MyCashPresenter> provider) {
        return new MyCashFragment_MembersInjector(provider);
    }

    public void injectMembers(MyCashFragment myCashFragment) {
        BaseFragment_MembersInjector.injectMPresenter(myCashFragment, this.mPresenterProvider.get());
    }
}
