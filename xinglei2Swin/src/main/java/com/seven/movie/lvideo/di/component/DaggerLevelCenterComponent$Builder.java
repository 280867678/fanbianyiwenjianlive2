package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.lvideo.di.module.LevelCenterModule;
import dagger.internal.Preconditions;

public final class DaggerLevelCenterComponent$Builder {
    private AppComponent appComponent;
    private LevelCenterModule levelCenterModule;

    private DaggerLevelCenterComponent$Builder() {
    }

    public LevelCenterComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.levelCenterModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(LevelCenterModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerLevelCenterComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerLevelCenterComponent$Builder levelCenterModule(LevelCenterModule levelCenterModule) {
        this.levelCenterModule = (LevelCenterModule) Preconditions.checkNotNull(levelCenterModule);
        return this;
    }

    public DaggerLevelCenterComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
