package com.seven.movie.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.di.module.ComponentModule;
import dagger.internal.Preconditions;

public final class DaggerComponentComponent$Builder {
    private AppComponent appComponent;
    private ComponentModule componentModule;

    private DaggerComponentComponent$Builder() {
    }

    public ComponentComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.componentModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(ComponentModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerComponentComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerComponentComponent$Builder componentModule(ComponentModule componentModule) {
        this.componentModule = (ComponentModule) Preconditions.checkNotNull(componentModule);
        return this;
    }

    public DaggerComponentComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
