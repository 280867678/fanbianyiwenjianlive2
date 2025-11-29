package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.QuestionDetailPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.QuestionDetailActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class QuestionDetailActivity_MembersInjector implements MembersInjector<QuestionDetailActivity> {
    private final Provider<QuestionDetailPresenter> mPresenterProvider;

    public QuestionDetailActivity_MembersInjector(Provider<QuestionDetailPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<QuestionDetailActivity> create(Provider<QuestionDetailPresenter> provider) {
        return new QuestionDetailActivity_MembersInjector(provider);
    }

    public void injectMembers(QuestionDetailActivity questionDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(questionDetailActivity, this.mPresenterProvider.get());
    }
}
