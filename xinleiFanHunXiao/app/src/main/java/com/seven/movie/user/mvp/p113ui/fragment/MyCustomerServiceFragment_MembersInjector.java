package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.MyCustomerServicePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.MyCustomerServiceFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class MyCustomerServiceFragment_MembersInjector implements MembersInjector<MyCustomerServiceFragment> {
    private final Provider<MyCustomerServicePresenter> mPresenterProvider;

    public MyCustomerServiceFragment_MembersInjector(Provider<MyCustomerServicePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyCustomerServiceFragment> create(Provider<MyCustomerServicePresenter> provider) {
        return new MyCustomerServiceFragment_MembersInjector(provider);
    }

    public void injectMembers(MyCustomerServiceFragment myCustomerServiceFragment) {
        BaseFragment_MembersInjector.injectMPresenter(myCustomerServiceFragment, this.mPresenterProvider.get());
    }
}
