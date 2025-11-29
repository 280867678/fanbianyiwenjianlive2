package com.seven.movie.splash.mvp.p107ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.splash.mvp.presenter.SplashPresenter2;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.splash.mvp.ui.activity.SplashActivity2_MembersInjector */
/* loaded from: classes4.dex */
public final class SplashActivity2_MembersInjector implements MembersInjector<SplashActivity2> {
    private final Provider<SplashPresenter2> mPresenterProvider;

    public SplashActivity2_MembersInjector(Provider<SplashPresenter2> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SplashActivity2> create(Provider<SplashPresenter2> provider) {
        return new SplashActivity2_MembersInjector(provider);
    }

    public void injectMembers(SplashActivity2 splashActivity2) {
        BaseActivity_MembersInjector.injectMPresenter(splashActivity2, this.mPresenterProvider.get());
    }
}
