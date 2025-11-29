package com.seven.movie.imgsearch.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.imgsearch.di.module.ImgSearchResultModule;
import dagger.internal.Preconditions;

public final class DaggerImgSearchResultComponent$Builder {
    private AppComponent appComponent;
    private ImgSearchResultModule imgSearchResultModule;

    private DaggerImgSearchResultComponent$Builder() {
    }

    public ImgSearchResultComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.imgSearchResultModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(ImgSearchResultModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerImgSearchResultComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerImgSearchResultComponent$Builder imgSearchResultModule(ImgSearchResultModule imgSearchResultModule) {
        this.imgSearchResultModule = (ImgSearchResultModule) Preconditions.checkNotNull(imgSearchResultModule);
        return this;
    }

    public DaggerImgSearchResultComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
