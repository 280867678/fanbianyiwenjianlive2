package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.MyHistoryPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.MyHistoryFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class MyHistoryFragment_MembersInjector implements MembersInjector<MyHistoryFragment> {
    private final Provider<MyHistoryPresenter> mPresenterProvider;

    public MyHistoryFragment_MembersInjector(Provider<MyHistoryPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MyHistoryFragment> create(Provider<MyHistoryPresenter> provider) {
        return new MyHistoryFragment_MembersInjector(provider);
    }

    public void injectMembers(MyHistoryFragment myHistoryFragment) {
        BaseFragment_MembersInjector.injectMPresenter(myHistoryFragment, this.mPresenterProvider.get());
    }
}
