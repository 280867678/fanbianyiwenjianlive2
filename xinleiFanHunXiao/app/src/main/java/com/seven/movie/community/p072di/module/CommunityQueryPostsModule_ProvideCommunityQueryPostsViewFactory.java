package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityQueryPostsContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.CommunityQueryPostsModule_ProvideCommunityQueryPostsViewFactory */
/* loaded from: classes11.dex */
public final class CommunityQueryPostsModule_ProvideCommunityQueryPostsViewFactory implements Factory<CommunityQueryPostsContract.View> {
    private final CommunityQueryPostsModule module;

    public CommunityQueryPostsModule_ProvideCommunityQueryPostsViewFactory(CommunityQueryPostsModule communityQueryPostsModule) {
        this.module = communityQueryPostsModule;
    }

    @Override // javax.inject.Provider
    public CommunityQueryPostsContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityQueryPostsContract.View provideInstance(CommunityQueryPostsModule communityQueryPostsModule) {
        return proxyProvideCommunityQueryPostsView(communityQueryPostsModule);
    }

    public static CommunityQueryPostsModule_ProvideCommunityQueryPostsViewFactory create(CommunityQueryPostsModule communityQueryPostsModule) {
        return new CommunityQueryPostsModule_ProvideCommunityQueryPostsViewFactory(communityQueryPostsModule);
    }

    public static CommunityQueryPostsContract.View proxyProvideCommunityQueryPostsView(CommunityQueryPostsModule communityQueryPostsModule) {
        return (CommunityQueryPostsContract.View) Preconditions.checkNotNull(communityQueryPostsModule.provideCommunityQueryPostsView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
