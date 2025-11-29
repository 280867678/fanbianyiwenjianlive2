package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityPageContract;
import com.seven.movie.community.mvp.model.CommunityPageModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityPageModule_ProvideCommunityPageModelFactory */
/* loaded from: classes11.dex */
public final class CommunityPageModule_ProvideCommunityPageModelFactory implements Factory<CommunityPageContract.Model> {
    private final Provider<CommunityPageModel> modelProvider;
    private final CommunityPageModule module;

    public CommunityPageModule_ProvideCommunityPageModelFactory(CommunityPageModule communityPageModule, Provider<CommunityPageModel> provider) {
        this.module = communityPageModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityPageContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityPageContract.Model provideInstance(CommunityPageModule communityPageModule, Provider<CommunityPageModel> provider) {
        return proxyProvideCommunityPageModel(communityPageModule, provider.get());
    }

    public static CommunityPageModule_ProvideCommunityPageModelFactory create(CommunityPageModule communityPageModule, Provider<CommunityPageModel> provider) {
        return new CommunityPageModule_ProvideCommunityPageModelFactory(communityPageModule, provider);
    }

    public static CommunityPageContract.Model proxyProvideCommunityPageModel(CommunityPageModule communityPageModule, CommunityPageModel communityPageModel) {
        return (CommunityPageContract.Model) Preconditions.checkNotNull(communityPageModule.provideCommunityPageModel(communityPageModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
