package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.lvideo.di.module.UpLongVideoModule;
import dagger.internal.Preconditions;

public final class DaggerUpLongVideoComponent$Builder {
    private AppComponent appComponent;
    private UpLongVideoModule upLongVideoModule;

    private DaggerUpLongVideoComponent$Builder() {
    }

    public UpLongVideoComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.upLongVideoModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(UpLongVideoModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerUpLongVideoComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerUpLongVideoComponent$Builder upLongVideoModule(UpLongVideoModule upLongVideoModule) {
        this.upLongVideoModule = (UpLongVideoModule) Preconditions.checkNotNull(upLongVideoModule);
        return this;
    }

    public DaggerUpLongVideoComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
