package com.seven.movie.game.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.game.di.module.GameCenterSecondBigPicListModule;
import dagger.internal.Preconditions;

public final class DaggerGameCenterSecondBigPicListComponent$Builder {
    private AppComponent appComponent;
    private GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule;

    private DaggerGameCenterSecondBigPicListComponent$Builder() {
    }

    public GameCenterSecondBigPicListComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.gameCenterSecondBigPicListModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(GameCenterSecondBigPicListModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerGameCenterSecondBigPicListComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerGameCenterSecondBigPicListComponent$Builder gameCenterSecondBigPicListModule(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule) {
        this.gameCenterSecondBigPicListModule = (GameCenterSecondBigPicListModule) Preconditions.checkNotNull(gameCenterSecondBigPicListModule);
        return this;
    }

    public DaggerGameCenterSecondBigPicListComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
