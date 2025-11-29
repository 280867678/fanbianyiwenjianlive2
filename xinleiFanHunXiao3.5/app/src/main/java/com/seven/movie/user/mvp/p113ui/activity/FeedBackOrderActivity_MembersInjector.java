package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.FeedBackOrderPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.FeedBackOrderActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class FeedBackOrderActivity_MembersInjector implements MembersInjector<FeedBackOrderActivity> {
    private final Provider<FeedBackOrderPresenter> mPresenterProvider;

    public FeedBackOrderActivity_MembersInjector(Provider<FeedBackOrderPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<FeedBackOrderActivity> create(Provider<FeedBackOrderPresenter> provider) {
        return new FeedBackOrderActivity_MembersInjector(provider);
    }

    public void injectMembers(FeedBackOrderActivity feedBackOrderActivity) {
        BaseActivity_MembersInjector.injectMPresenter(feedBackOrderActivity, this.mPresenterProvider.get());
    }
}
