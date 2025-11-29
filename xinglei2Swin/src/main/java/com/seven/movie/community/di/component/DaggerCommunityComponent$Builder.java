package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityComponent$Builder {
    private AppComponent appComponent;
    private CommunityModule communityModule;

    private DaggerCommunityComponent$Builder() {
    }

    public CommunityComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityComponent$Builder communityModule(CommunityModule communityModule) {
        this.communityModule = (CommunityModule) Preconditions.checkNotNull(communityModule);
        return this;
    }

    public DaggerCommunityComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
