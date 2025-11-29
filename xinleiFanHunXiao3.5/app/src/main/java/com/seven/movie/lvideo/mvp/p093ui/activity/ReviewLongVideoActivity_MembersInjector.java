package com.seven.movie.lvideo.mvp.p093ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.ReviewLongVideoActivity_MembersInjector */
/* loaded from: classes14.dex */
public final class ReviewLongVideoActivity_MembersInjector implements MembersInjector<ReviewLongVideoActivity> {
    private final Provider<ReviewLVideoPresenter> mPresenterProvider;

    public ReviewLongVideoActivity_MembersInjector(Provider<ReviewLVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ReviewLongVideoActivity> create(Provider<ReviewLVideoPresenter> provider) {
        return new ReviewLongVideoActivity_MembersInjector(provider);
    }

    public void injectMembers(ReviewLongVideoActivity reviewLongVideoActivity) {
        BaseActivity_MembersInjector.injectMPresenter(reviewLongVideoActivity, this.mPresenterProvider.get());
    }
}
