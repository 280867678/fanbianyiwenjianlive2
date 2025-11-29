package com.seven.movie.splash.mvp.ui.activity;

import androidx.annotation.NonNull;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.splash.di.component.DaggerSplashComponent;
import com.seven.movie.splash.di.module.SplashModule;
import com.seven.movie.splash.mvp.presenter.SplashPresenter2;

/* loaded from: classes5.dex */
public class SplashActivity2 extends SplashActivity<SplashPresenter2> {
    @Override // com.seven.movie.splash.mvp.ui.activity.SplashActivity, com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerSplashComponent.builder().appComponent(appComponent).splashModule(new SplashModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.ui.activity.SplashActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        ((SplashPresenter2) this.mPresenter).test();
    }
}
