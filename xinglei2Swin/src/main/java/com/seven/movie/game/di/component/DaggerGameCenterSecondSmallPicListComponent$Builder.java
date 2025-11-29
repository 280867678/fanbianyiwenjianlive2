package com.seven.movie.game.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.game.di.module.GameCenterSecondSmallPicListModule;
import dagger.internal.Preconditions;

public final class DaggerGameCenterSecondSmallPicListComponent$Builder {
    private AppComponent appComponent;
    private GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule;

    private DaggerGameCenterSecondSmallPicListComponent$Builder() {
    }

    public GameCenterSecondSmallPicListComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.gameCenterSecondSmallPicListModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(GameCenterSecondSmallPicListModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerGameCenterSecondSmallPicListComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerGameCenterSecondSmallPicListComponent$Builder gameCenterSecondSmallPicListModule(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule) {
        this.gameCenterSecondSmallPicListModule = (GameCenterSecondSmallPicListModule) Preconditions.checkNotNull(gameCenterSecondSmallPicListModule);
        return this;
    }

    public DaggerGameCenterSecondSmallPicListComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
