package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.actress.di.module.ActressCollectModule;
import dagger.internal.Preconditions;

public final class DaggerActressCollectComponent$Builder {
    private ActressCollectModule actressCollectModule;
    private AppComponent appComponent;

    private DaggerActressCollectComponent$Builder() {
    }

    public ActressCollectComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.actressCollectModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(ActressCollectModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerActressCollectComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerActressCollectComponent$Builder actressCollectModule(ActressCollectModule actressCollectModule) {
        this.actressCollectModule = (ActressCollectModule) Preconditions.checkNotNull(actressCollectModule);
        return this;
    }

    public DaggerActressCollectComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
