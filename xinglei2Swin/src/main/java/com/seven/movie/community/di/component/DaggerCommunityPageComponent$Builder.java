package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityPageModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityPageComponent$Builder {
    private AppComponent appComponent;
    private CommunityPageModule communityPageModule;

    private DaggerCommunityPageComponent$Builder() {
    }

    public CommunityPageComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityPageModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityPageModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityPageComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityPageComponent$Builder communityPageModule(CommunityPageModule communityPageModule) {
        this.communityPageModule = (CommunityPageModule) Preconditions.checkNotNull(communityPageModule);
        return this;
    }

    public DaggerCommunityPageComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
