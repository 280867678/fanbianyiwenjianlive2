package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.MyPurchasePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.MyPurchaseFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class MyPurchaseFragment_MembersInjector implements MembersInjector<MyPurchaseFragment> {
    private final Provider<MyPurchasePresenter> mPresenterProvider;

    public MyPurchaseFragment_MembersInjector(Provider<MyPurchasePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyPurchaseFragment> create(Provider<MyPurchasePresenter> provider) {
        return new MyPurchaseFragment_MembersInjector(provider);
    }

    public void injectMembers(MyPurchaseFragment myPurchaseFragment) {
        BaseFragment_MembersInjector.injectMPresenter(myPurchaseFragment, this.mPresenterProvider.get());
    }
}
