package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.home.di.module.HomeContentModule;
import dagger.internal.Preconditions;

public final class DaggerHomeContentComponent$Builder {
    private AppComponent appComponent;
    private HomeContentModule homeContentModule;

    private DaggerHomeContentComponent$Builder() {
    }

    public HomeContentComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.homeContentModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(HomeContentModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerHomeContentComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerHomeContentComponent$Builder homeContentModule(HomeContentModule homeContentModule) {
        this.homeContentModule = (HomeContentModule) Preconditions.checkNotNull(homeContentModule);
        return this;
    }

    public DaggerHomeContentComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
