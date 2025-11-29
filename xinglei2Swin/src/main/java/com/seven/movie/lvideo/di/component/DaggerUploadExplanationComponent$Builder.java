package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.lvideo.di.module.UploadExplanationModule;
import dagger.internal.Preconditions;

public final class DaggerUploadExplanationComponent$Builder {
    private AppComponent appComponent;
    private UploadExplanationModule uploadExplanationModule;

    private DaggerUploadExplanationComponent$Builder() {
    }

    public UploadExplanationComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.uploadExplanationModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(UploadExplanationModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerUploadExplanationComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerUploadExplanationComponent$Builder uploadExplanationModule(UploadExplanationModule uploadExplanationModule) {
        this.uploadExplanationModule = (UploadExplanationModule) Preconditions.checkNotNull(uploadExplanationModule);
        return this;
    }

    public DaggerUploadExplanationComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
