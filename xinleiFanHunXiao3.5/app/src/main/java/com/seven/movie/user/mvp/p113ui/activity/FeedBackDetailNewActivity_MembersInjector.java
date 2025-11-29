package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.FeedBackDetailNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.FeedBackDetailNewActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class FeedBackDetailNewActivity_MembersInjector implements MembersInjector<FeedBackDetailNewActivity> {
    private final Provider<FeedBackDetailNewPresenter> mPresenterProvider;

    public FeedBackDetailNewActivity_MembersInjector(Provider<FeedBackDetailNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<FeedBackDetailNewActivity> create(Provider<FeedBackDetailNewPresenter> provider) {
        return new FeedBackDetailNewActivity_MembersInjector(provider);
    }

    public void injectMembers(FeedBackDetailNewActivity feedBackDetailNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(feedBackDetailNewActivity, this.mPresenterProvider.get());
    }
}
