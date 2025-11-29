package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.svideo.di.module.SearchResultLongVideoModule;
import dagger.internal.Preconditions;

public final class DaggerSearchResultLongVideoComponent$Builder {
    private AppComponent appComponent;
    private SearchResultLongVideoModule searchResultLongVideoModule;

    private DaggerSearchResultLongVideoComponent$Builder() {
    }

    public SearchResultLongVideoComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.searchResultLongVideoModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(SearchResultLongVideoModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerSearchResultLongVideoComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerSearchResultLongVideoComponent$Builder searchResultLongVideoModule(SearchResultLongVideoModule searchResultLongVideoModule) {
        this.searchResultLongVideoModule = (SearchResultLongVideoModule) Preconditions.checkNotNull(searchResultLongVideoModule);
        return this;
    }

    public DaggerSearchResultLongVideoComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
