package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.lvideo.di.module.VideoCutModule;
import dagger.internal.Preconditions;

public final class DaggerVideoCutComponent$Builder {
    private AppComponent appComponent;
    private VideoCutModule videoCutModule;

    private DaggerVideoCutComponent$Builder() {
    }

    public VideoCutComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.videoCutModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(VideoCutModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerVideoCutComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerVideoCutComponent$Builder videoCutModule(VideoCutModule videoCutModule) {
        this.videoCutModule = (VideoCutModule) Preconditions.checkNotNull(videoCutModule);
        return this;
    }

    public DaggerVideoCutComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
