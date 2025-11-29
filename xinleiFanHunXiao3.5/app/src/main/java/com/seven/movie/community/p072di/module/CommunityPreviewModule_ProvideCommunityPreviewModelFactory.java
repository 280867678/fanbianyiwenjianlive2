package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityPreviewContract;
import com.seven.movie.community.mvp.model.CommunityPreviewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityPreviewModule_ProvideCommunityPreviewModelFactory */
/* loaded from: classes11.dex */
public final class CommunityPreviewModule_ProvideCommunityPreviewModelFactory implements Factory<CommunityPreviewContract.Model> {
    private final Provider<CommunityPreviewModel> modelProvider;
    private final CommunityPreviewModule module;

    public CommunityPreviewModule_ProvideCommunityPreviewModelFactory(CommunityPreviewModule communityPreviewModule, Provider<CommunityPreviewModel> provider) {
        this.module = communityPreviewModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityPreviewContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityPreviewContract.Model provideInstance(CommunityPreviewModule communityPreviewModule, Provider<CommunityPreviewModel> provider) {
        return proxyProvideCommunityPreviewModel(communityPreviewModule, provider.get());
    }

    public static CommunityPreviewModule_ProvideCommunityPreviewModelFactory create(CommunityPreviewModule communityPreviewModule, Provider<CommunityPreviewModel> provider) {
        return new CommunityPreviewModule_ProvideCommunityPreviewModelFactory(communityPreviewModule, provider);
    }

    public static CommunityPreviewContract.Model proxyProvideCommunityPreviewModel(CommunityPreviewModule communityPreviewModule, CommunityPreviewModel communityPreviewModel) {
        return (CommunityPreviewContract.Model) Preconditions.checkNotNull(communityPreviewModule.provideCommunityPreviewModel(communityPreviewModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
