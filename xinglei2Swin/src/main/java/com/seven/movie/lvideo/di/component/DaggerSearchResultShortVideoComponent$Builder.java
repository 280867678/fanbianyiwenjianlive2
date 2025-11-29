package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.lvideo.di.module.SearchResultShortVideoModule;
import dagger.internal.Preconditions;

public final class DaggerSearchResultShortVideoComponent$Builder {
    private AppComponent appComponent;
    private SearchResultShortVideoModule searchResultShortVideoModule;

    private DaggerSearchResultShortVideoComponent$Builder() {
    }

    public SearchResultShortVideoComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.searchResultShortVideoModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(SearchResultShortVideoModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerSearchResultShortVideoComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerSearchResultShortVideoComponent$Builder searchResultShortVideoModule(SearchResultShortVideoModule searchResultShortVideoModule) {
        this.searchResultShortVideoModule = (SearchResultShortVideoModule) Preconditions.checkNotNull(searchResultShortVideoModule);
        return this;
    }

    public DaggerSearchResultShortVideoComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
