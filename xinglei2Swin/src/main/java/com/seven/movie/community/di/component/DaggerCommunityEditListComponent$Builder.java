package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityEditListModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityEditListComponent$Builder {
    private AppComponent appComponent;
    private CommunityEditListModule communityEditListModule;

    private DaggerCommunityEditListComponent$Builder() {
    }

    public CommunityEditListComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityEditListModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityEditListModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityEditListComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityEditListComponent$Builder communityEditListModule(CommunityEditListModule communityEditListModule) {
        this.communityEditListModule = (CommunityEditListModule) Preconditions.checkNotNull(communityEditListModule);
        return this;
    }

    public DaggerCommunityEditListComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
