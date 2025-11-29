package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.MyPurchasePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MyPurchaseFragment_MembersInjector implements MembersInjector<MyPurchaseFragment> {
    private final Provider<MyPurchasePresenter> mPresenterProvider;

    public MyPurchaseFragment_MembersInjector(Provider<MyPurchasePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyPurchaseFragment> create(Provider<MyPurchasePresenter> provider) {
        return new MyPurchaseFragment_MembersInjector(provider);
    }

    public void injectMembers(MyPurchaseFragment myPurchaseFragment) {
        BaseFragment_MembersInjector.injectMPresenter(myPurchaseFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
