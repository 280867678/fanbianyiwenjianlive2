package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.FushMovieModule;
import dagger.internal.Preconditions;

public final class DaggerFushMovieComponent$Builder {
    private AppComponent appComponent;
    private FushMovieModule fushMovieModule;

    private DaggerFushMovieComponent$Builder() {
    }

    public FushMovieComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.fushMovieModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(FushMovieModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerFushMovieComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerFushMovieComponent$Builder fushMovieModule(FushMovieModule fushMovieModule) {
        this.fushMovieModule = (FushMovieModule) Preconditions.checkNotNull(fushMovieModule);
        return this;
    }

    public DaggerFushMovieComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
