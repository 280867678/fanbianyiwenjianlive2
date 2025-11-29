package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.lvideo.di.module.UploadVideoModule;
import dagger.internal.Preconditions;

public final class DaggerUploadVideoComponent$Builder {
    private AppComponent appComponent;
    private UploadVideoModule uploadVideoModule;

    private DaggerUploadVideoComponent$Builder() {
    }

    public UploadVideoComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.uploadVideoModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(UploadVideoModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerUploadVideoComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerUploadVideoComponent$Builder uploadVideoModule(UploadVideoModule uploadVideoModule) {
        this.uploadVideoModule = (UploadVideoModule) Preconditions.checkNotNull(uploadVideoModule);
        return this;
    }

    public DaggerUploadVideoComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
