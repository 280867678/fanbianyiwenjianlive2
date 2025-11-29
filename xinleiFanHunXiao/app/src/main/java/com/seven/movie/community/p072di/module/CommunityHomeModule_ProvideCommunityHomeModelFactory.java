package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityHomeContract;
import com.seven.movie.community.mvp.model.CommunityHomeModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityHomeModule_ProvideCommunityHomeModelFactory */
/* loaded from: classes11.dex */
public final class CommunityHomeModule_ProvideCommunityHomeModelFactory implements Factory<CommunityHomeContract.Model> {
    private final Provider<CommunityHomeModel> modelProvider;
    private final CommunityHomeModule module;

    public CommunityHomeModule_ProvideCommunityHomeModelFactory(CommunityHomeModule communityHomeModule, Provider<CommunityHomeModel> provider) {
        this.module = communityHomeModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityHomeContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityHomeContract.Model provideInstance(CommunityHomeModule communityHomeModule, Provider<CommunityHomeModel> provider) {
        return proxyProvideCommunityHomeModel(communityHomeModule, provider.get());
    }

    public static CommunityHomeModule_ProvideCommunityHomeModelFactory create(CommunityHomeModule communityHomeModule, Provider<CommunityHomeModel> provider) {
        return new CommunityHomeModule_ProvideCommunityHomeModelFactory(communityHomeModule, provider);
    }

    public static CommunityHomeContract.Model proxyProvideCommunityHomeModel(CommunityHomeModule communityHomeModule, CommunityHomeModel communityHomeModel) {
        return (CommunityHomeContract.Model) Preconditions.checkNotNull(communityHomeModule.provideCommunityHomeModel(communityHomeModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
