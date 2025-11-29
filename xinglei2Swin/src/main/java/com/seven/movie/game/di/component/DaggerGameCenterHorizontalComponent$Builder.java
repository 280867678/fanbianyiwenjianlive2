package com.seven.movie.game.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.game.di.module.GameCenterHorizontalModule;
import dagger.internal.Preconditions;

public final class DaggerGameCenterHorizontalComponent$Builder {
    private AppComponent appComponent;
    private GameCenterHorizontalModule gameCenterHorizontalModule;

    private DaggerGameCenterHorizontalComponent$Builder() {
    }

    public GameCenterHorizontalComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.gameCenterHorizontalModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(GameCenterHorizontalModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerGameCenterHorizontalComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerGameCenterHorizontalComponent$Builder gameCenterHorizontalModule(GameCenterHorizontalModule gameCenterHorizontalModule) {
        this.gameCenterHorizontalModule = (GameCenterHorizontalModule) Preconditions.checkNotNull(gameCenterHorizontalModule);
        return this;
    }

    public DaggerGameCenterHorizontalComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
