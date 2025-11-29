package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityTagDetailContract;
import com.seven.movie.community.mvp.model.CommunityTagDetailModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory */
/* loaded from: classes11.dex */
public final class CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory implements Factory<CommunityTagDetailContract.Model> {
    private final Provider<CommunityTagDetailModel> modelProvider;
    private final CommunityTagDetailModule module;

    public CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory(CommunityTagDetailModule communityTagDetailModule, Provider<CommunityTagDetailModel> provider) {
        this.module = communityTagDetailModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityTagDetailContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityTagDetailContract.Model provideInstance(CommunityTagDetailModule communityTagDetailModule, Provider<CommunityTagDetailModel> provider) {
        return proxyProvideCommunityTagDetailModel(communityTagDetailModule, provider.get());
    }

    public static CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory create(CommunityTagDetailModule communityTagDetailModule, Provider<CommunityTagDetailModel> provider) {
        return new CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory(communityTagDetailModule, provider);
    }

    public static CommunityTagDetailContract.Model proxyProvideCommunityTagDetailModel(CommunityTagDetailModule communityTagDetailModule, CommunityTagDetailModel communityTagDetailModel) {
        return (CommunityTagDetailContract.Model) Preconditions.checkNotNull(communityTagDetailModule.provideCommunityTagDetailModel(communityTagDetailModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
