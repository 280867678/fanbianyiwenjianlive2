package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityHomeContract$Model;
import com.seven.movie.community.mvp.model.CommunityHomeModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class CommunityHomeModule_ProvideCommunityHomeModelFactory implements Factory<CommunityHomeContract$Model> {
    private final Provider<CommunityHomeModel> modelProvider;
    private final CommunityHomeModule module;

    public CommunityHomeModule_ProvideCommunityHomeModelFactory(CommunityHomeModule communityHomeModule, Provider<CommunityHomeModel> provider) {
        this.module = communityHomeModule;
        this.modelProvider = provider;
    }

    public CommunityHomeContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityHomeContract$Model provideInstance(CommunityHomeModule communityHomeModule, Provider<CommunityHomeModel> provider) {
        return proxyProvideCommunityHomeModel(communityHomeModule, (CommunityHomeModel) provider.get());
    }

    public static CommunityHomeModule_ProvideCommunityHomeModelFactory create(CommunityHomeModule communityHomeModule, Provider<CommunityHomeModel> provider) {
        return new CommunityHomeModule_ProvideCommunityHomeModelFactory(communityHomeModule, provider);
    }

    public static CommunityHomeContract$Model proxyProvideCommunityHomeModel(CommunityHomeModule communityHomeModule, CommunityHomeModel communityHomeModel) {
        return (CommunityHomeContract$Model) Preconditions.checkNotNull(communityHomeModule.provideCommunityHomeModel(communityHomeModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
