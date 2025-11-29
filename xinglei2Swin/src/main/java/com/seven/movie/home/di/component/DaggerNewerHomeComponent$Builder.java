package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.home.di.module.NewerHomeModule;
import dagger.internal.Preconditions;

public final class DaggerNewerHomeComponent$Builder {
    private AppComponent appComponent;
    private NewerHomeModule newerHomeModule;

    private DaggerNewerHomeComponent$Builder() {
    }

    public NewerHomeComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.newerHomeModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(NewerHomeModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerNewerHomeComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerNewerHomeComponent$Builder newerHomeModule(NewerHomeModule newerHomeModule) {
        this.newerHomeModule = (NewerHomeModule) Preconditions.checkNotNull(newerHomeModule);
        return this;
    }

    public DaggerNewerHomeComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
