package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityEditModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityEditComponent$Builder {
    private AppComponent appComponent;
    private CommunityEditModule communityEditModule;

    private DaggerCommunityEditComponent$Builder() {
    }

    public CommunityEditComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityEditModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityEditModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityEditComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityEditComponent$Builder communityEditModule(CommunityEditModule communityEditModule) {
        this.communityEditModule = (CommunityEditModule) Preconditions.checkNotNull(communityEditModule);
        return this;
    }

    public DaggerCommunityEditComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
