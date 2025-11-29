package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.TestPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.TestActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class TestActivity_MembersInjector implements MembersInjector<TestActivity> {
    private final Provider<TestPresenter> mPresenterProvider;

    public TestActivity_MembersInjector(Provider<TestPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<TestActivity> create(Provider<TestPresenter> provider) {
        return new TestActivity_MembersInjector(provider);
    }

    public void injectMembers(TestActivity testActivity) {
        BaseActivity_MembersInjector.injectMPresenter(testActivity, this.mPresenterProvider.get());
    }
}
