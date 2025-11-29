package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityTagPageModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityTagPageComponent$Builder {
    private AppComponent appComponent;
    private CommunityTagPageModule communityTagPageModule;

    private DaggerCommunityTagPageComponent$Builder() {
    }

    public CommunityTagPageComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityTagPageModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityTagPageModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityTagPageComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityTagPageComponent$Builder communityTagPageModule(CommunityTagPageModule communityTagPageModule) {
        this.communityTagPageModule = (CommunityTagPageModule) Preconditions.checkNotNull(communityTagPageModule);
        return this;
    }

    public DaggerCommunityTagPageComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
