package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.OneDollarDatingModule;
import dagger.internal.Preconditions;

public final class DaggerOneDollarDatingComponent$Builder {
    private AppComponent appComponent;
    private OneDollarDatingModule oneDollarDatingModule;

    private DaggerOneDollarDatingComponent$Builder() {
    }

    public OneDollarDatingComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.oneDollarDatingModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(OneDollarDatingModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerOneDollarDatingComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerOneDollarDatingComponent$Builder oneDollarDatingModule(OneDollarDatingModule oneDollarDatingModule) {
        this.oneDollarDatingModule = (OneDollarDatingModule) Preconditions.checkNotNull(oneDollarDatingModule);
        return this;
    }

    public DaggerOneDollarDatingComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
