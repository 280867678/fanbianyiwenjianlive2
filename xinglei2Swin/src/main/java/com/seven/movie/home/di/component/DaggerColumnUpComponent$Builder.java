package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.home.di.module.ColumnUpModule;
import dagger.internal.Preconditions;

public final class DaggerColumnUpComponent$Builder {
    private AppComponent appComponent;
    private ColumnUpModule columnUpModule;

    private DaggerColumnUpComponent$Builder() {
    }

    public ColumnUpComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.columnUpModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(ColumnUpModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerColumnUpComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerColumnUpComponent$Builder columnUpModule(ColumnUpModule columnUpModule) {
        this.columnUpModule = (ColumnUpModule) Preconditions.checkNotNull(columnUpModule);
        return this;
    }

    public DaggerColumnUpComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
