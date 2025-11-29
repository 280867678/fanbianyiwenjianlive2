package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.FeedBackNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.FeedBackNewFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class FeedBackNewFragment_MembersInjector implements MembersInjector<FeedBackNewFragment> {
    private final Provider<FeedBackNewPresenter> mPresenterProvider;

    public FeedBackNewFragment_MembersInjector(Provider<FeedBackNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<FeedBackNewFragment> create(Provider<FeedBackNewPresenter> provider) {
        return new FeedBackNewFragment_MembersInjector(provider);
    }

    public void injectMembers(FeedBackNewFragment feedBackNewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(feedBackNewFragment, this.mPresenterProvider.get());
    }
}
