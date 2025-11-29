package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.QuestionPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.QuestionFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class QuestionFragment_MembersInjector implements MembersInjector<QuestionFragment> {
    private final Provider<QuestionPresenter> mPresenterProvider;

    public QuestionFragment_MembersInjector(Provider<QuestionPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<QuestionFragment> create(Provider<QuestionPresenter> provider) {
        return new QuestionFragment_MembersInjector(provider);
    }

    public void injectMembers(QuestionFragment questionFragment) {
        BaseFragment_MembersInjector.injectMPresenter(questionFragment, this.mPresenterProvider.get());
    }
}
