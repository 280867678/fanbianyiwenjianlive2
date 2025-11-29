package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.actress.di.module.ActressClassifyModule;
import dagger.internal.Preconditions;

public final class DaggerActressClassifyComponent$Builder {
    private ActressClassifyModule actressClassifyModule;
    private AppComponent appComponent;

    private DaggerActressClassifyComponent$Builder() {
    }

    public ActressClassifyComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.actressClassifyModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(ActressClassifyModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerActressClassifyComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerActressClassifyComponent$Builder actressClassifyModule(ActressClassifyModule actressClassifyModule) {
        this.actressClassifyModule = (ActressClassifyModule) Preconditions.checkNotNull(actressClassifyModule);
        return this;
    }

    public DaggerActressClassifyComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
