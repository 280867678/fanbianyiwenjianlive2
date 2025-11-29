package com.jess.arms.di.component;

import android.app.Application;
import com.jess.arms.di.component.AppComponent.Builder;
import com.jess.arms.di.module.GlobalConfigModule;
import dagger.internal.Preconditions;

final class DaggerAppComponent$Builder implements Builder {
    private Application application;
    private GlobalConfigModule globalConfigModule;

    private DaggerAppComponent$Builder() {
    }

    public AppComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.globalConfigModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(GlobalConfigModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.application != null) {
            return new DaggerAppComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(Application.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerAppComponent$Builder application(Application application) {
        this.application = (Application) Preconditions.checkNotNull(application);
        return this;
    }

    public DaggerAppComponent$Builder globalConfigModule(GlobalConfigModule globalConfigModule) {
        this.globalConfigModule = (GlobalConfigModule) Preconditions.checkNotNull(globalConfigModule);
        return this;
    }
}
