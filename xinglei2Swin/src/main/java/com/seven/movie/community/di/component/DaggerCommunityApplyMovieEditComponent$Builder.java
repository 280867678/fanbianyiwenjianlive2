package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityApplyMovieEditModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityApplyMovieEditComponent$Builder {
    private AppComponent appComponent;
    private CommunityApplyMovieEditModule communityApplyMovieEditModule;

    private DaggerCommunityApplyMovieEditComponent$Builder() {
    }

    public CommunityApplyMovieEditComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityApplyMovieEditModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityApplyMovieEditModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityApplyMovieEditComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityApplyMovieEditComponent$Builder communityApplyMovieEditModule(CommunityApplyMovieEditModule communityApplyMovieEditModule) {
        this.communityApplyMovieEditModule = (CommunityApplyMovieEditModule) Preconditions.checkNotNull(communityApplyMovieEditModule);
        return this;
    }

    public DaggerCommunityApplyMovieEditComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
