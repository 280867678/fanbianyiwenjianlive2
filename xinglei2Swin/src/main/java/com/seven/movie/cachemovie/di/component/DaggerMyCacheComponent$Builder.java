package com.seven.movie.cachemovie.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.cachemovie.di.module.MyCacheModule;
import dagger.internal.Preconditions;

public final class DaggerMyCacheComponent$Builder {
    private AppComponent appComponent;
    private MyCacheModule myCacheModule;

    private DaggerMyCacheComponent$Builder() {
    }

    public MyCacheComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.myCacheModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(MyCacheModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerMyCacheComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerMyCacheComponent$Builder myCacheModule(MyCacheModule myCacheModule) {
        this.myCacheModule = (MyCacheModule) Preconditions.checkNotNull(myCacheModule);
        return this;
    }

    public DaggerMyCacheComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
