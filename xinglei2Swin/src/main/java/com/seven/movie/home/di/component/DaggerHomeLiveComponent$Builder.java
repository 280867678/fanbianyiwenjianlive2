package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.home.di.module.HomeLiveModule;
import dagger.internal.Preconditions;

public final class DaggerHomeLiveComponent$Builder {
    private AppComponent appComponent;
    private HomeLiveModule homeLiveModule;

    private DaggerHomeLiveComponent$Builder() {
    }

    public HomeLiveComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.homeLiveModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(HomeLiveModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerHomeLiveComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerHomeLiveComponent$Builder homeLiveModule(HomeLiveModule homeLiveModule) {
        this.homeLiveModule = (HomeLiveModule) Preconditions.checkNotNull(homeLiveModule);
        return this;
    }

    public DaggerHomeLiveComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
