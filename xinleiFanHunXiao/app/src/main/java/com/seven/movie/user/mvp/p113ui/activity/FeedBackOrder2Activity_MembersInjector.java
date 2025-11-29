package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.FeedBackOrder2Presenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.FeedBackOrder2Activity_MembersInjector */
/* loaded from: classes6.dex */
public final class FeedBackOrder2Activity_MembersInjector implements MembersInjector<FeedBackOrder2Activity> {
    private final Provider<FeedBackOrder2Presenter> mPresenterProvider;

    public FeedBackOrder2Activity_MembersInjector(Provider<FeedBackOrder2Presenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<FeedBackOrder2Activity> create(Provider<FeedBackOrder2Presenter> provider) {
        return new FeedBackOrder2Activity_MembersInjector(provider);
    }

    public void injectMembers(FeedBackOrder2Activity feedBackOrder2Activity) {
        BaseActivity_MembersInjector.injectMPresenter(feedBackOrder2Activity, this.mPresenterProvider.get());
    }
}
