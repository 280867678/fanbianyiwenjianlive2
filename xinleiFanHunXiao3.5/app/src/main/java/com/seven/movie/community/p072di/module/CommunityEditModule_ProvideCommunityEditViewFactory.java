package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityEditContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.CommunityEditModule_ProvideCommunityEditViewFactory */
/* loaded from: classes11.dex */
public final class CommunityEditModule_ProvideCommunityEditViewFactory implements Factory<CommunityEditContract.View> {
    private final CommunityEditModule module;

    public CommunityEditModule_ProvideCommunityEditViewFactory(CommunityEditModule communityEditModule) {
        this.module = communityEditModule;
    }

    @Override // javax.inject.Provider
    public CommunityEditContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityEditContract.View provideInstance(CommunityEditModule communityEditModule) {
        return proxyProvideCommunityEditView(communityEditModule);
    }

    public static CommunityEditModule_ProvideCommunityEditViewFactory create(CommunityEditModule communityEditModule) {
        return new CommunityEditModule_ProvideCommunityEditViewFactory(communityEditModule);
    }

    public static CommunityEditContract.View proxyProvideCommunityEditView(CommunityEditModule communityEditModule) {
        return (CommunityEditContract.View) Preconditions.checkNotNull(communityEditModule.provideCommunityEditView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
