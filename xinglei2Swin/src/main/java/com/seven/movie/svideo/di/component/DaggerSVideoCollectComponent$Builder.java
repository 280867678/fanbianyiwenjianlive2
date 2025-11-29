package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.svideo.di.module.SVideoCollectModule;
import dagger.internal.Preconditions;

public final class DaggerSVideoCollectComponent$Builder {
    private AppComponent appComponent;
    private SVideoCollectModule sVideoCollectModule;

    private DaggerSVideoCollectComponent$Builder() {
    }

    public SVideoCollectComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.sVideoCollectModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(SVideoCollectModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerSVideoCollectComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerSVideoCollectComponent$Builder sVideoCollectModule(SVideoCollectModule sVideoCollectModule) {
        this.sVideoCollectModule = (SVideoCollectModule) Preconditions.checkNotNull(sVideoCollectModule);
        return this;
    }

    public DaggerSVideoCollectComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
