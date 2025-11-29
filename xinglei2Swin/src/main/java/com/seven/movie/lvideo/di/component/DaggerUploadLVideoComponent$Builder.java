package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.lvideo.di.module.UploadLVideoModule;
import dagger.internal.Preconditions;

public final class DaggerUploadLVideoComponent$Builder {
    private AppComponent appComponent;
    private UploadLVideoModule uploadLVideoModule;

    private DaggerUploadLVideoComponent$Builder() {
    }

    public UploadLVideoComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.uploadLVideoModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(UploadLVideoModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerUploadLVideoComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerUploadLVideoComponent$Builder uploadLVideoModule(UploadLVideoModule uploadLVideoModule) {
        this.uploadLVideoModule = (UploadLVideoModule) Preconditions.checkNotNull(uploadLVideoModule);
        return this;
    }

    public DaggerUploadLVideoComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
