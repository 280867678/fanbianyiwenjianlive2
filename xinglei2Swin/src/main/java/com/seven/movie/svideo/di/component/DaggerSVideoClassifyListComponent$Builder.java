package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.svideo.di.module.SVideoClassifyListModule;
import dagger.internal.Preconditions;

public final class DaggerSVideoClassifyListComponent$Builder {
    private AppComponent appComponent;
    private SVideoClassifyListModule sVideoClassifyListModule;

    private DaggerSVideoClassifyListComponent$Builder() {
    }

    public SVideoClassifyListComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.sVideoClassifyListModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(SVideoClassifyListModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerSVideoClassifyListComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerSVideoClassifyListComponent$Builder sVideoClassifyListModule(SVideoClassifyListModule sVideoClassifyListModule) {
        this.sVideoClassifyListModule = (SVideoClassifyListModule) Preconditions.checkNotNull(sVideoClassifyListModule);
        return this;
    }

    public DaggerSVideoClassifyListComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
