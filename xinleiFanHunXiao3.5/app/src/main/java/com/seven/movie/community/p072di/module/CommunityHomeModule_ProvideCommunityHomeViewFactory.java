package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityHomeContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.CommunityHomeModule_ProvideCommunityHomeViewFactory */
/* loaded from: classes11.dex */
public final class CommunityHomeModule_ProvideCommunityHomeViewFactory implements Factory<CommunityHomeContract.View> {
    private final CommunityHomeModule module;

    public CommunityHomeModule_ProvideCommunityHomeViewFactory(CommunityHomeModule communityHomeModule) {
        this.module = communityHomeModule;
    }

    @Override // javax.inject.Provider
    public CommunityHomeContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityHomeContract.View provideInstance(CommunityHomeModule communityHomeModule) {
        return proxyProvideCommunityHomeView(communityHomeModule);
    }

    public static CommunityHomeModule_ProvideCommunityHomeViewFactory create(CommunityHomeModule communityHomeModule) {
        return new CommunityHomeModule_ProvideCommunityHomeViewFactory(communityHomeModule);
    }

    public static CommunityHomeContract.View proxyProvideCommunityHomeView(CommunityHomeModule communityHomeModule) {
        return (CommunityHomeContract.View) Preconditions.checkNotNull(communityHomeModule.provideCommunityHomeView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
