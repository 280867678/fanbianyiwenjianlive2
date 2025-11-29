package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.svideo.di.module.SVideoSearchResultModule;
import dagger.internal.Preconditions;

public final class DaggerSVideoSearchResultComponent$Builder {
    private AppComponent appComponent;
    private SVideoSearchResultModule sVideoSearchResultModule;

    private DaggerSVideoSearchResultComponent$Builder() {
    }

    public SVideoSearchResultComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.sVideoSearchResultModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(SVideoSearchResultModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerSVideoSearchResultComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerSVideoSearchResultComponent$Builder sVideoSearchResultModule(SVideoSearchResultModule sVideoSearchResultModule) {
        this.sVideoSearchResultModule = (SVideoSearchResultModule) Preconditions.checkNotNull(sVideoSearchResultModule);
        return this;
    }

    public DaggerSVideoSearchResultComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
