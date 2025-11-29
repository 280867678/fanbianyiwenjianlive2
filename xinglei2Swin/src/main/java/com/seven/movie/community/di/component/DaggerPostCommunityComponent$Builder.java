package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.PostCommunityModule;
import dagger.internal.Preconditions;

public final class DaggerPostCommunityComponent$Builder {
    private AppComponent appComponent;
    private PostCommunityModule postCommunityModule;

    private DaggerPostCommunityComponent$Builder() {
    }

    public PostCommunityComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.postCommunityModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(PostCommunityModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerPostCommunityComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerPostCommunityComponent$Builder postCommunityModule(PostCommunityModule postCommunityModule) {
        this.postCommunityModule = (PostCommunityModule) Preconditions.checkNotNull(postCommunityModule);
        return this;
    }

    public DaggerPostCommunityComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
