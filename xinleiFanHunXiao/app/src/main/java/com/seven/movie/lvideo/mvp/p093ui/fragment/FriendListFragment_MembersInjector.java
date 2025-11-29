package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.FriendListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.FriendListFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class FriendListFragment_MembersInjector implements MembersInjector<FriendListFragment> {
    private final Provider<FriendListPresenter> mPresenterProvider;

    public FriendListFragment_MembersInjector(Provider<FriendListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<FriendListFragment> create(Provider<FriendListPresenter> provider) {
        return new FriendListFragment_MembersInjector(provider);
    }

    public void injectMembers(FriendListFragment friendListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(friendListFragment, this.mPresenterProvider.get());
    }
}
