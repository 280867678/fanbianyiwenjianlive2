package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityTagDetailModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityTagDetailComponent$Builder {
    private AppComponent appComponent;
    private CommunityTagDetailModule communityTagDetailModule;

    private DaggerCommunityTagDetailComponent$Builder() {
    }

    public CommunityTagDetailComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityTagDetailModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityTagDetailModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityTagDetailComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityTagDetailComponent$Builder communityTagDetailModule(CommunityTagDetailModule communityTagDetailModule) {
        this.communityTagDetailModule = (CommunityTagDetailModule) Preconditions.checkNotNull(communityTagDetailModule);
        return this;
    }

    public DaggerCommunityTagDetailComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
