package com.seven.movie.splash.mvp.p107ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.splash.mvp.presenter.GuidePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.splash.mvp.ui.activity.GuideActivity_MembersInjector */
/* loaded from: classes5.dex */
public final class GuideActivity_MembersInjector implements MembersInjector<GuideActivity> {
    private final Provider<GuidePresenter> mPresenterProvider;

    public GuideActivity_MembersInjector(Provider<GuidePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GuideActivity> create(Provider<GuidePresenter> provider) {
        return new GuideActivity_MembersInjector(provider);
    }

    public void injectMembers(GuideActivity guideActivity) {
        BaseActivity_MembersInjector.injectMPresenter(guideActivity, this.mPresenterProvider.get());
    }
}
