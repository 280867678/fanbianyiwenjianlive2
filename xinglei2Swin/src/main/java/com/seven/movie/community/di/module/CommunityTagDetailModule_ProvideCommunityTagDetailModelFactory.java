package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityTagDetailContract$Model;
import com.seven.movie.community.mvp.model.CommunityTagDetailModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory implements Factory<CommunityTagDetailContract$Model> {
    private final Provider<CommunityTagDetailModel> modelProvider;
    private final CommunityTagDetailModule module;

    public CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory(CommunityTagDetailModule communityTagDetailModule, Provider<CommunityTagDetailModel> provider) {
        this.module = communityTagDetailModule;
        this.modelProvider = provider;
    }

    public CommunityTagDetailContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityTagDetailContract$Model provideInstance(CommunityTagDetailModule communityTagDetailModule, Provider<CommunityTagDetailModel> provider) {
        return proxyProvideCommunityTagDetailModel(communityTagDetailModule, (CommunityTagDetailModel) provider.get());
    }

    public static CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory create(CommunityTagDetailModule communityTagDetailModule, Provider<CommunityTagDetailModel> provider) {
        return new CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory(communityTagDetailModule, provider);
    }

    public static CommunityTagDetailContract$Model proxyProvideCommunityTagDetailModel(CommunityTagDetailModule communityTagDetailModule, CommunityTagDetailModel communityTagDetailModel) {
        return (CommunityTagDetailContract$Model) Preconditions.checkNotNull(communityTagDetailModule.provideCommunityTagDetailModel(communityTagDetailModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
