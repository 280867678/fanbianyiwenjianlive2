package com.seven.movie.content.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.content.mvp.presenter.MyCollectPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MyCollectFragment_MembersInjector implements MembersInjector<MyCollectFragment> {
    private final Provider<MyCollectPresenter> mPresenterProvider;

    public MyCollectFragment_MembersInjector(Provider<MyCollectPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyCollectFragment> create(Provider<MyCollectPresenter> provider) {
        return new MyCollectFragment_MembersInjector(provider);
    }

    public void injectMembers(MyCollectFragment myCollectFragment) {
        BaseFragment_MembersInjector.injectMPresenter(myCollectFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
