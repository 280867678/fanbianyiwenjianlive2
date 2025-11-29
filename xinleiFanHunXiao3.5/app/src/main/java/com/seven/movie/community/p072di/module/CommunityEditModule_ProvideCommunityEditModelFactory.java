package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityEditContract;
import com.seven.movie.community.mvp.model.CommunityEditModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityEditModule_ProvideCommunityEditModelFactory */
/* loaded from: classes11.dex */
public final class CommunityEditModule_ProvideCommunityEditModelFactory implements Factory<CommunityEditContract.Model> {
    private final Provider<CommunityEditModel> modelProvider;
    private final CommunityEditModule module;

    public CommunityEditModule_ProvideCommunityEditModelFactory(CommunityEditModule communityEditModule, Provider<CommunityEditModel> provider) {
        this.module = communityEditModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityEditContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityEditContract.Model provideInstance(CommunityEditModule communityEditModule, Provider<CommunityEditModel> provider) {
        return proxyProvideCommunityEditModel(communityEditModule, provider.get());
    }

    public static CommunityEditModule_ProvideCommunityEditModelFactory create(CommunityEditModule communityEditModule, Provider<CommunityEditModel> provider) {
        return new CommunityEditModule_ProvideCommunityEditModelFactory(communityEditModule, provider);
    }

    public static CommunityEditContract.Model proxyProvideCommunityEditModel(CommunityEditModule communityEditModule, CommunityEditModel communityEditModel) {
        return (CommunityEditContract.Model) Preconditions.checkNotNull(communityEditModule.provideCommunityEditModel(communityEditModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
