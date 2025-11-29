package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityPreviewModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityPreviewComponent$Builder {
    private AppComponent appComponent;
    private CommunityPreviewModule communityPreviewModule;

    private DaggerCommunityPreviewComponent$Builder() {
    }

    public CommunityPreviewComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityPreviewModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityPreviewModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityPreviewComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityPreviewComponent$Builder communityPreviewModule(CommunityPreviewModule communityPreviewModule) {
        this.communityPreviewModule = (CommunityPreviewModule) Preconditions.checkNotNull(communityPreviewModule);
        return this;
    }

    public DaggerCommunityPreviewComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
