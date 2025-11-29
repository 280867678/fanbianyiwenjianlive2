package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.CommunityHomeModule;
import dagger.internal.Preconditions;

public final class DaggerCommunityHomeComponent$Builder {
    private AppComponent appComponent;
    private CommunityHomeModule communityHomeModule;

    private DaggerCommunityHomeComponent$Builder() {
    }

    public CommunityHomeComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.communityHomeModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(CommunityHomeModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerCommunityHomeComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerCommunityHomeComponent$Builder communityHomeModule(CommunityHomeModule communityHomeModule) {
        this.communityHomeModule = (CommunityHomeModule) Preconditions.checkNotNull(communityHomeModule);
        return this;
    }

    public DaggerCommunityHomeComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
