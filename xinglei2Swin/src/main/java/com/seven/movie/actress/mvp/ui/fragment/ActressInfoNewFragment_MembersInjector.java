package com.seven.movie.actress.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.actress.mvp.presenter.ActressInfoNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ActressInfoNewFragment_MembersInjector implements MembersInjector<ActressInfoNewFragment> {
    private final Provider<ActressInfoNewPresenter> mPresenterProvider;

    public ActressInfoNewFragment_MembersInjector(Provider<ActressInfoNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ActressInfoNewFragment> create(Provider<ActressInfoNewPresenter> provider) {
        return new ActressInfoNewFragment_MembersInjector(provider);
    }

    public void injectMembers(ActressInfoNewFragment actressInfoNewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(actressInfoNewFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
