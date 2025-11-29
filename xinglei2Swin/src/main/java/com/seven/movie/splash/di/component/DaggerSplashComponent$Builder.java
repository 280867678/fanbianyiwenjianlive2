package com.seven.movie.splash.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.splash.di.module.SplashModule;
import dagger.internal.Preconditions;

public final class DaggerSplashComponent$Builder {
    private AppComponent appComponent;
    private SplashModule splashModule;

    private DaggerSplashComponent$Builder() {
    }

    public SplashComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.splashModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(SplashModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerSplashComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerSplashComponent$Builder splashModule(SplashModule splashModule) {
        this.splashModule = (SplashModule) Preconditions.checkNotNull(splashModule);
        return this;
    }

    public DaggerSplashComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
