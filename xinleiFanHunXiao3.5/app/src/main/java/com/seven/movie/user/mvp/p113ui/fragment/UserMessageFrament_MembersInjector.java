package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.UserMessagePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.UserMessageFrament_MembersInjector */
/* loaded from: classes6.dex */
public final class UserMessageFrament_MembersInjector implements MembersInjector<UserMessageFrament> {
    private final Provider<UserMessagePresenter> mPresenterProvider;

    public UserMessageFrament_MembersInjector(Provider<UserMessagePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UserMessageFrament> create(Provider<UserMessagePresenter> provider) {
        return new UserMessageFrament_MembersInjector(provider);
    }

    public void injectMembers(UserMessageFrament userMessageFrament) {
        BaseFragment_MembersInjector.injectMPresenter(userMessageFrament, this.mPresenterProvider.get());
    }
}
