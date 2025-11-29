package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.FeedBackPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.FeedBackFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class FeedBackFragment_MembersInjector implements MembersInjector<FeedBackFragment> {
    private final Provider<FeedBackPresenter> mPresenterProvider;

    public FeedBackFragment_MembersInjector(Provider<FeedBackPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<FeedBackFragment> create(Provider<FeedBackPresenter> provider) {
        return new FeedBackFragment_MembersInjector(provider);
    }

    public void injectMembers(FeedBackFragment feedBackFragment) {
        BaseFragment_MembersInjector.injectMPresenter(feedBackFragment, this.mPresenterProvider.get());
    }
}
