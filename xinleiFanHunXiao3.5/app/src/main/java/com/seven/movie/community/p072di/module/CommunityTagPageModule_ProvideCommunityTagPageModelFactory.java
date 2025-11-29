package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityTagPageContract;
import com.seven.movie.community.mvp.model.CommunityTagPageModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityTagPageModule_ProvideCommunityTagPageModelFactory */
/* loaded from: classes11.dex */
public final class CommunityTagPageModule_ProvideCommunityTagPageModelFactory implements Factory<CommunityTagPageContract.Model> {
    private final Provider<CommunityTagPageModel> modelProvider;
    private final CommunityTagPageModule module;

    public CommunityTagPageModule_ProvideCommunityTagPageModelFactory(CommunityTagPageModule communityTagPageModule, Provider<CommunityTagPageModel> provider) {
        this.module = communityTagPageModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityTagPageContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityTagPageContract.Model provideInstance(CommunityTagPageModule communityTagPageModule, Provider<CommunityTagPageModel> provider) {
        return proxyProvideCommunityTagPageModel(communityTagPageModule, provider.get());
    }

    public static CommunityTagPageModule_ProvideCommunityTagPageModelFactory create(CommunityTagPageModule communityTagPageModule, Provider<CommunityTagPageModel> provider) {
        return new CommunityTagPageModule_ProvideCommunityTagPageModelFactory(communityTagPageModule, provider);
    }

    public static CommunityTagPageContract.Model proxyProvideCommunityTagPageModel(CommunityTagPageModule communityTagPageModule, CommunityTagPageModel communityTagPageModel) {
        return (CommunityTagPageContract.Model) Preconditions.checkNotNull(communityTagPageModule.provideCommunityTagPageModel(communityTagPageModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
