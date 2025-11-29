package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.MyApplyMovieMainModule;
import dagger.internal.Preconditions;

public final class DaggerMyApplyMovieMainComponent$Builder {
    private AppComponent appComponent;
    private MyApplyMovieMainModule myApplyMovieMainModule;

    private DaggerMyApplyMovieMainComponent$Builder() {
    }

    public MyApplyMovieMainComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.myApplyMovieMainModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(MyApplyMovieMainModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerMyApplyMovieMainComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerMyApplyMovieMainComponent$Builder myApplyMovieMainModule(MyApplyMovieMainModule myApplyMovieMainModule) {
        this.myApplyMovieMainModule = (MyApplyMovieMainModule) Preconditions.checkNotNull(myApplyMovieMainModule);
        return this;
    }

    public DaggerMyApplyMovieMainComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
