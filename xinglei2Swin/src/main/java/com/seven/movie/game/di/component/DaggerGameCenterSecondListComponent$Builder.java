package com.seven.movie.game.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.game.di.module.GameCenterSecondListModule;
import dagger.internal.Preconditions;

public final class DaggerGameCenterSecondListComponent$Builder {
    private AppComponent appComponent;
    private GameCenterSecondListModule gameCenterSecondListModule;

    private DaggerGameCenterSecondListComponent$Builder() {
    }

    public GameCenterSecondListComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.gameCenterSecondListModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(GameCenterSecondListModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerGameCenterSecondListComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerGameCenterSecondListComponent$Builder gameCenterSecondListModule(GameCenterSecondListModule gameCenterSecondListModule) {
        this.gameCenterSecondListModule = (GameCenterSecondListModule) Preconditions.checkNotNull(gameCenterSecondListModule);
        return this;
    }

    public DaggerGameCenterSecondListComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
