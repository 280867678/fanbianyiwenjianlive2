package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityApplyMovieModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityApplyMovieComponent$Builder {
    private AppComponent appComponent;
    private CommunityApplyMovieModule communityApplyMovieModule;

    private DaggerCommunityApplyMovieComponent$Builder() {
    }

    public CommunityApplyMovieComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityApplyMovieModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityApplyMovieModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityApplyMovieComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityApplyMovieComponent$Builder communityApplyMovieModule(CommunityApplyMovieModule communityApplyMovieModule) {
        this.communityApplyMovieModule = (CommunityApplyMovieModule) Preconditions.checkNotNull(communityApplyMovieModule);
        return this;
    }

    public DaggerCommunityApplyMovieComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
