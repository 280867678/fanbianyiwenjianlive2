package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.MyLikeLVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MyLikeLVideoFragment_MembersInjector implements MembersInjector<MyLikeLVideoFragment> {
    private final Provider<MyLikeLVideoPresenter> mPresenterProvider;

    public MyLikeLVideoFragment_MembersInjector(Provider<MyLikeLVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyLikeLVideoFragment> create(Provider<MyLikeLVideoPresenter> provider) {
        return new MyLikeLVideoFragment_MembersInjector(provider);
    }

    public void injectMembers(MyLikeLVideoFragment myLikeLVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(myLikeLVideoFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
