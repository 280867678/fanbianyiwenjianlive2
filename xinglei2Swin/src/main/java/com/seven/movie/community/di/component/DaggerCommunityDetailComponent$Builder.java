package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityDetailModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityDetailComponent$Builder {
    private AppComponent appComponent;
    private CommunityDetailModule communityDetailModule;

    private DaggerCommunityDetailComponent$Builder() {
    }

    public CommunityDetailComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityDetailModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityDetailModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityDetailComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityDetailComponent$Builder communityDetailModule(CommunityDetailModule communityDetailModule) {
        this.communityDetailModule = (CommunityDetailModule) Preconditions.checkNotNull(communityDetailModule);
        return this;
    }

    public DaggerCommunityDetailComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
