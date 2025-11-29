package com.seven.movie.actress.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.actress.mvp.presenter.ActressCollectPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ActressCollectFragment_MembersInjector implements MembersInjector<ActressCollectFragment> {
    private final Provider<ActressCollectPresenter> mPresenterProvider;

    public ActressCollectFragment_MembersInjector(Provider<ActressCollectPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ActressCollectFragment> create(Provider<ActressCollectPresenter> provider) {
        return new ActressCollectFragment_MembersInjector(provider);
    }

    public void injectMembers(ActressCollectFragment actressCollectFragment) {
        BaseFragment_MembersInjector.injectMPresenter(actressCollectFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
