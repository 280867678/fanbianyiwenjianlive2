package com.seven.movie.game.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.game.di.module.SearchGameModule;
import dagger.internal.Preconditions;

public final class DaggerSearchGameComponent$Builder {
    private AppComponent appComponent;
    private SearchGameModule searchGameModule;

    private DaggerSearchGameComponent$Builder() {
    }

    public SearchGameComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.searchGameModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(SearchGameModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerSearchGameComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerSearchGameComponent$Builder searchGameModule(SearchGameModule searchGameModule) {
        this.searchGameModule = (SearchGameModule) Preconditions.checkNotNull(searchGameModule);
        return this;
    }

    public DaggerSearchGameComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
