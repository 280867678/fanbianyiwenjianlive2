package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityApplyMovieEditItemModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityApplyMovieEditItemComponent$Builder {
    private AppComponent appComponent;
    private CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule;

    private DaggerCommunityApplyMovieEditItemComponent$Builder() {
    }

    public CommunityApplyMovieEditItemComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityApplyMovieEditItemModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityApplyMovieEditItemModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityApplyMovieEditItemComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityApplyMovieEditItemComponent$Builder communityApplyMovieEditItemModule(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule) {
        this.communityApplyMovieEditItemModule = (CommunityApplyMovieEditItemModule) Preconditions.checkNotNull(communityApplyMovieEditItemModule);
        return this;
    }

    public DaggerCommunityApplyMovieEditItemComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
