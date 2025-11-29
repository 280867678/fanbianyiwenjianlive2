package com.seven.movie.splash.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.splash.di.module.GuideModule;
import dagger.internal.Preconditions;

public final class DaggerGuideComponent$Builder {
    private AppComponent appComponent;
    private GuideModule guideModule;

    private DaggerGuideComponent$Builder() {
    }

    public GuideComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.guideModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(GuideModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerGuideComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerGuideComponent$Builder guideModule(GuideModule guideModule) {
        this.guideModule = (GuideModule) Preconditions.checkNotNull(guideModule);
        return this;
    }

    public DaggerGuideComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
