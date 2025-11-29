package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.MyRebuildNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.MyNewFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class MyNewFragment_MembersInjector implements MembersInjector<MyNewFragment> {
    private final Provider<MyRebuildNewPresenter> mPresenterProvider;

    public MyNewFragment_MembersInjector(Provider<MyRebuildNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyNewFragment> create(Provider<MyRebuildNewPresenter> provider) {
        return new MyNewFragment_MembersInjector(provider);
    }

    public void injectMembers(MyNewFragment myNewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(myNewFragment, this.mPresenterProvider.get());
    }
}
