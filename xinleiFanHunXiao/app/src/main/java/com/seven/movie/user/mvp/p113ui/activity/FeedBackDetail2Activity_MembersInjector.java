package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.FeedBackDetail2Activity_MembersInjector */
/* loaded from: classes6.dex */
public final class FeedBackDetail2Activity_MembersInjector implements MembersInjector<FeedBackDetail2Activity> {
    private final Provider<FeedBackDetail2Presenter> mPresenterProvider;

    public FeedBackDetail2Activity_MembersInjector(Provider<FeedBackDetail2Presenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<FeedBackDetail2Activity> create(Provider<FeedBackDetail2Presenter> provider) {
        return new FeedBackDetail2Activity_MembersInjector(provider);
    }

    public void injectMembers(FeedBackDetail2Activity feedBackDetail2Activity) {
        BaseActivity_MembersInjector.injectMPresenter(feedBackDetail2Activity, this.mPresenterProvider.get());
    }
}
