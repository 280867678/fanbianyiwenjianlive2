package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.svideo.di.module.SVideoSingleClassifyListModule;
import dagger.internal.Preconditions;

public final class DaggerSVideoSingleClassifyListComponent$Builder {
    private AppComponent appComponent;
    private SVideoSingleClassifyListModule sVideoSingleClassifyListModule;

    private DaggerSVideoSingleClassifyListComponent$Builder() {
    }

    public SVideoSingleClassifyListComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.sVideoSingleClassifyListModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(SVideoSingleClassifyListModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerSVideoSingleClassifyListComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerSVideoSingleClassifyListComponent$Builder sVideoSingleClassifyListModule(SVideoSingleClassifyListModule sVideoSingleClassifyListModule) {
        this.sVideoSingleClassifyListModule = (SVideoSingleClassifyListModule) Preconditions.checkNotNull(sVideoSingleClassifyListModule);
        return this;
    }

    public DaggerSVideoSingleClassifyListComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
