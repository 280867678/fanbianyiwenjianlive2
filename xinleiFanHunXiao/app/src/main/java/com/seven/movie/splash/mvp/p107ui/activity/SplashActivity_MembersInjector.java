package com.seven.movie.splash.mvp.p107ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.splash.mvp.presenter.SplashPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.splash.mvp.ui.activity.SplashActivity_MembersInjector */
/* loaded from: classes5.dex */
public final class SplashActivity_MembersInjector<P extends SplashPresenter> implements MembersInjector<SplashActivity<P>> {
    private final Provider<P> mPresenterProvider;

    @Override // dagger.MembersInjector
    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        injectMembers((SplashActivity) ((SplashActivity) obj));
    }

    public SplashActivity_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends SplashPresenter> MembersInjector<SplashActivity<P>> create(Provider<P> provider) {
        return new SplashActivity_MembersInjector(provider);
    }

    public void injectMembers(SplashActivity<P> splashActivity) {
        BaseActivity_MembersInjector.injectMPresenter(splashActivity, this.mPresenterProvider.get());
    }
}
