package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.agent.di.module.GameCenterKModule;
import dagger.internal.Preconditions;

public final class DaggerGameCenterKComponent$Builder {
    private AppComponent appComponent;
    private GameCenterKModule gameCenterKModule;

    private DaggerGameCenterKComponent$Builder() {
    }

    public GameCenterKComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.gameCenterKModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(GameCenterKModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerGameCenterKComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerGameCenterKComponent$Builder gameCenterKModule(GameCenterKModule gameCenterKModule) {
        this.gameCenterKModule = (GameCenterKModule) Preconditions.checkNotNull(gameCenterKModule);
        return this;
    }

    public DaggerGameCenterKComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
