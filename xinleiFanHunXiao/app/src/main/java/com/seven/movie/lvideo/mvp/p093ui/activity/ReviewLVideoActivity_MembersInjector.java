package com.seven.movie.lvideo.mvp.p093ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.ReviewLVideoActivity_MembersInjector */
/* loaded from: classes14.dex */
public final class ReviewLVideoActivity_MembersInjector implements MembersInjector<ReviewLVideoActivity> {
    private final Provider<ReviewLVideoPresenter> mPresenterProvider;

    public ReviewLVideoActivity_MembersInjector(Provider<ReviewLVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ReviewLVideoActivity> create(Provider<ReviewLVideoPresenter> provider) {
        return new ReviewLVideoActivity_MembersInjector(provider);
    }

    public void injectMembers(ReviewLVideoActivity reviewLVideoActivity) {
        BaseActivity_MembersInjector.injectMPresenter(reviewLVideoActivity, this.mPresenterProvider.get());
    }
}
