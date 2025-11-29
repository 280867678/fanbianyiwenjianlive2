package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityQueryPostsModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityQueryPostsComponent$Builder {
    private AppComponent appComponent;
    private CommunityQueryPostsModule communityQueryPostsModule;

    private DaggerCommunityQueryPostsComponent$Builder() {
    }

    public CommunityQueryPostsComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityQueryPostsModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityQueryPostsModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityQueryPostsComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityQueryPostsComponent$Builder communityQueryPostsModule(CommunityQueryPostsModule communityQueryPostsModule) {
        this.communityQueryPostsModule = (CommunityQueryPostsModule) Preconditions.checkNotNull(communityQueryPostsModule);
        return this;
    }

    public DaggerCommunityQueryPostsComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
