package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityEditListContract;
import com.seven.movie.community.mvp.model.CommunityEditListModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityEditListModule_ProvideCommunityEditListModelFactory */
/* loaded from: classes11.dex */
public final class CommunityEditListModule_ProvideCommunityEditListModelFactory implements Factory<CommunityEditListContract.Model> {
    private final Provider<CommunityEditListModel> modelProvider;
    private final CommunityEditListModule module;

    public CommunityEditListModule_ProvideCommunityEditListModelFactory(CommunityEditListModule communityEditListModule, Provider<CommunityEditListModel> provider) {
        this.module = communityEditListModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityEditListContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityEditListContract.Model provideInstance(CommunityEditListModule communityEditListModule, Provider<CommunityEditListModel> provider) {
        return proxyProvideCommunityEditListModel(communityEditListModule, provider.get());
    }

    public static CommunityEditListModule_ProvideCommunityEditListModelFactory create(CommunityEditListModule communityEditListModule, Provider<CommunityEditListModel> provider) {
        return new CommunityEditListModule_ProvideCommunityEditListModelFactory(communityEditListModule, provider);
    }

    public static CommunityEditListContract.Model proxyProvideCommunityEditListModel(CommunityEditListModule communityEditListModule, CommunityEditListModel communityEditListModel) {
        return (CommunityEditListContract.Model) Preconditions.checkNotNull(communityEditListModule.provideCommunityEditListModel(communityEditListModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
