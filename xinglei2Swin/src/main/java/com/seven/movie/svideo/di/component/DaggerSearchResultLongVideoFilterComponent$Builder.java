package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.svideo.di.module.SearchResultLongVideoFilterModule;
import dagger.internal.Preconditions;

public final class DaggerSearchResultLongVideoFilterComponent$Builder {
    private AppComponent appComponent;
    private SearchResultLongVideoFilterModule searchResultLongVideoFilterModule;

    private DaggerSearchResultLongVideoFilterComponent$Builder() {
    }

    public SearchResultLongVideoFilterComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.searchResultLongVideoFilterModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(SearchResultLongVideoFilterModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerSearchResultLongVideoFilterComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerSearchResultLongVideoFilterComponent$Builder searchResultLongVideoFilterModule(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule) {
        this.searchResultLongVideoFilterModule = (SearchResultLongVideoFilterModule) Preconditions.checkNotNull(searchResultLongVideoFilterModule);
        return this;
    }

    public DaggerSearchResultLongVideoFilterComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
