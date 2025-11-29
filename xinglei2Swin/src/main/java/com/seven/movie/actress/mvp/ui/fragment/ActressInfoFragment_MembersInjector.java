package com.seven.movie.actress.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.actress.mvp.presenter.ActressInfoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ActressInfoFragment_MembersInjector implements MembersInjector<ActressInfoFragment> {
    private final Provider<ActressInfoPresenter> mPresenterProvider;

    public ActressInfoFragment_MembersInjector(Provider<ActressInfoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ActressInfoFragment> create(Provider<ActressInfoPresenter> provider) {
        return new ActressInfoFragment_MembersInjector(provider);
    }

    public void injectMembers(ActressInfoFragment actressInfoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(actressInfoFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
