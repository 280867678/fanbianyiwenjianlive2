package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.lvideo.di.module.SelectPicModule;
import dagger.internal.Preconditions;

public final class DaggerSelectPicComponent$Builder {
    private AppComponent appComponent;
    private SelectPicModule selectPicModule;

    private DaggerSelectPicComponent$Builder() {
    }

    public SelectPicComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.selectPicModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(SelectPicModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerSelectPicComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerSelectPicComponent$Builder selectPicModule(SelectPicModule selectPicModule) {
        this.selectPicModule = (SelectPicModule) Preconditions.checkNotNull(selectPicModule);
        return this;
    }

    public DaggerSelectPicComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
