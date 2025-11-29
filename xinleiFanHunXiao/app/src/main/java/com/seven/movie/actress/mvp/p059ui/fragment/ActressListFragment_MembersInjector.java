package com.seven.movie.actress.mvp.p059ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.actress.mvp.presenter.ActressListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.actress.mvp.ui.fragment.ActressListFragment_MembersInjector */
/* loaded from: classes8.dex */
public final class ActressListFragment_MembersInjector implements MembersInjector<ActressListFragment> {
    private final Provider<ActressListPresenter> mPresenterProvider;

    public ActressListFragment_MembersInjector(Provider<ActressListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ActressListFragment> create(Provider<ActressListPresenter> provider) {
        return new ActressListFragment_MembersInjector(provider);
    }

    public void injectMembers(ActressListFragment actressListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(actressListFragment, this.mPresenterProvider.get());
    }
}
