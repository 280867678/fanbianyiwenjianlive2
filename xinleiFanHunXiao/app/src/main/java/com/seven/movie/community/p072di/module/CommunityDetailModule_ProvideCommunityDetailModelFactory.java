package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityDetailContract;
import com.seven.movie.community.mvp.model.CommunityDetailModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityDetailModule_ProvideCommunityDetailModelFactory */
/* loaded from: classes11.dex */
public final class CommunityDetailModule_ProvideCommunityDetailModelFactory implements Factory<CommunityDetailContract.Model> {
    private final Provider<CommunityDetailModel> modelProvider;
    private final CommunityDetailModule module;

    public CommunityDetailModule_ProvideCommunityDetailModelFactory(CommunityDetailModule communityDetailModule, Provider<CommunityDetailModel> provider) {
        this.module = communityDetailModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityDetailContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityDetailContract.Model provideInstance(CommunityDetailModule communityDetailModule, Provider<CommunityDetailModel> provider) {
        return proxyProvideCommunityDetailModel(communityDetailModule, provider.get());
    }

    public static CommunityDetailModule_ProvideCommunityDetailModelFactory create(CommunityDetailModule communityDetailModule, Provider<CommunityDetailModel> provider) {
        return new CommunityDetailModule_ProvideCommunityDetailModelFactory(communityDetailModule, provider);
    }

    public static CommunityDetailContract.Model proxyProvideCommunityDetailModel(CommunityDetailModule communityDetailModule, CommunityDetailModel communityDetailModel) {
        return (CommunityDetailContract.Model) Preconditions.checkNotNull(communityDetailModule.provideCommunityDetailModel(communityDetailModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
