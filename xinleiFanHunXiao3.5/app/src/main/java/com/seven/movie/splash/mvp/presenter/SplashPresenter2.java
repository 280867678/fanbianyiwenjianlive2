package com.seven.movie.splash.mvp.presenter;

import com.seven.movie.splash.mvp.contract.SplashContract;
import javax.inject.Inject;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class SplashPresenter2 extends SplashPresenter {
    @Inject
    public SplashPresenter2(SplashContract.Model model, SplashContract.View view) {
        super(model, view);
    }

    public void test() {
        Timber.tag("H").mo18i("test", new Object[0]);
    }
}
