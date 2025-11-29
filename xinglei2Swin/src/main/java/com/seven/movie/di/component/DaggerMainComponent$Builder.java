package com.seven.movie.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.di.module.MainModule;
import dagger.internal.Preconditions;

public final class DaggerMainComponent$Builder {
    private AppComponent appComponent;
    private MainModule mainModule;

    private DaggerMainComponent$Builder() {
    }

    public MainComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.mainModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(MainModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerMainComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerMainComponent$Builder mainModule(MainModule mainModule) {
        this.mainModule = (MainModule) Preconditions.checkNotNull(mainModule);
        return this;
    }

    public DaggerMainComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
