package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityContract;
import com.seven.movie.community.mvp.model.CommunityModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityModule_ProvideCommunityModelFactory */
/* loaded from: classes11.dex */
public final class CommunityModule_ProvideCommunityModelFactory implements Factory<CommunityContract.Model> {
    private final Provider<CommunityModel> modelProvider;
    private final CommunityModule module;

    public CommunityModule_ProvideCommunityModelFactory(CommunityModule communityModule, Provider<CommunityModel> provider) {
        this.module = communityModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityContract.Model provideInstance(CommunityModule communityModule, Provider<CommunityModel> provider) {
        return proxyProvideCommunityModel(communityModule, provider.get());
    }

    public static CommunityModule_ProvideCommunityModelFactory create(CommunityModule communityModule, Provider<CommunityModel> provider) {
        return new CommunityModule_ProvideCommunityModelFactory(communityModule, provider);
    }

    public static CommunityContract.Model proxyProvideCommunityModel(CommunityModule communityModule, CommunityModel communityModel) {
        return (CommunityContract.Model) Preconditions.checkNotNull(communityModule.provideCommunityModel(communityModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
