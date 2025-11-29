package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.FeedBackDetailPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.FeedBackDetailFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class FeedBackDetailFragment_MembersInjector implements MembersInjector<FeedBackDetailFragment> {
    private final Provider<FeedBackDetailPresenter> mPresenterProvider;

    public FeedBackDetailFragment_MembersInjector(Provider<FeedBackDetailPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<FeedBackDetailFragment> create(Provider<FeedBackDetailPresenter> provider) {
        return new FeedBackDetailFragment_MembersInjector(provider);
    }

    public void injectMembers(FeedBackDetailFragment feedBackDetailFragment) {
        BaseFragment_MembersInjector.injectMPresenter(feedBackDetailFragment, this.mPresenterProvider.get());
    }
}
