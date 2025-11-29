package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.agent.di.module.GameActivityDetailModule;
import dagger.internal.Preconditions;

public final class DaggerGameActivityDetailComponent$Builder {
    private AppComponent appComponent;
    private GameActivityDetailModule gameActivityDetailModule;

    private DaggerGameActivityDetailComponent$Builder() {
    }

    public GameActivityDetailComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.gameActivityDetailModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(GameActivityDetailModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerGameActivityDetailComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerGameActivityDetailComponent$Builder gameActivityDetailModule(GameActivityDetailModule gameActivityDetailModule) {
        this.gameActivityDetailModule = (GameActivityDetailModule) Preconditions.checkNotNull(gameActivityDetailModule);
        return this;
    }

    public DaggerGameActivityDetailComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
