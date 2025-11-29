package com.seven.movie.commonpage.mvp.p068ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.commonpage.mvp.presenter.SuggestBackPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.commonpage.mvp.ui.activity.SuggestBackActivity_MembersInjector */
/* loaded from: classes10.dex */
public final class SuggestBackActivity_MembersInjector implements MembersInjector<SuggestBackActivity> {
    private final Provider<SuggestBackPresenter> mPresenterProvider;

    public SuggestBackActivity_MembersInjector(Provider<SuggestBackPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SuggestBackActivity> create(Provider<SuggestBackPresenter> provider) {
        return new SuggestBackActivity_MembersInjector(provider);
    }

    public void injectMembers(SuggestBackActivity suggestBackActivity) {
        BaseActivity_MembersInjector.injectMPresenter(suggestBackActivity, this.mPresenterProvider.get());
    }
}
