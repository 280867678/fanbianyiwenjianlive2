package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.FeedBackHistoryPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.FeedBackHistoryActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class FeedBackHistoryActivity_MembersInjector implements MembersInjector<FeedBackHistoryActivity> {
    private final Provider<FeedBackHistoryPresenter> mPresenterProvider;

    public FeedBackHistoryActivity_MembersInjector(Provider<FeedBackHistoryPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<FeedBackHistoryActivity> create(Provider<FeedBackHistoryPresenter> provider) {
        return new FeedBackHistoryActivity_MembersInjector(provider);
    }

    public void injectMembers(FeedBackHistoryActivity feedBackHistoryActivity) {
        BaseActivity_MembersInjector.injectMPresenter(feedBackHistoryActivity, this.mPresenterProvider.get());
    }
}
