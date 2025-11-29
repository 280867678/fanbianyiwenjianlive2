package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityApplyMovieDetailModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityApplyMovieDetailComponent$Builder {
    private AppComponent appComponent;
    private CommunityApplyMovieDetailModule communityApplyMovieDetailModule;

    private DaggerCommunityApplyMovieDetailComponent$Builder() {
    }

    public CommunityApplyMovieDetailComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityApplyMovieDetailModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityApplyMovieDetailModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityApplyMovieDetailComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityApplyMovieDetailComponent$Builder communityApplyMovieDetailModule(CommunityApplyMovieDetailModule communityApplyMovieDetailModule) {
        this.communityApplyMovieDetailModule = (CommunityApplyMovieDetailModule) Preconditions.checkNotNull(communityApplyMovieDetailModule);
        return this;
    }

    public DaggerCommunityApplyMovieDetailComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
