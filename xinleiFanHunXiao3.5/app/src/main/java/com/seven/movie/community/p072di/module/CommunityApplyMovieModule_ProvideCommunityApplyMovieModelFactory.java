package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract;
import com.seven.movie.community.mvp.model.CommunityApplyMovieModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityApplyMovieModule_ProvideCommunityApplyMovieModelFactory */
/* loaded from: classes11.dex */
public final class CommunityApplyMovieModule_ProvideCommunityApplyMovieModelFactory implements Factory<CommunityApplyMovieContract.Model> {
    private final Provider<CommunityApplyMovieModel> modelProvider;
    private final CommunityApplyMovieModule module;

    public CommunityApplyMovieModule_ProvideCommunityApplyMovieModelFactory(CommunityApplyMovieModule communityApplyMovieModule, Provider<CommunityApplyMovieModel> provider) {
        this.module = communityApplyMovieModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityApplyMovieContract.Model provideInstance(CommunityApplyMovieModule communityApplyMovieModule, Provider<CommunityApplyMovieModel> provider) {
        return proxyProvideCommunityApplyMovieModel(communityApplyMovieModule, provider.get());
    }

    public static CommunityApplyMovieModule_ProvideCommunityApplyMovieModelFactory create(CommunityApplyMovieModule communityApplyMovieModule, Provider<CommunityApplyMovieModel> provider) {
        return new CommunityApplyMovieModule_ProvideCommunityApplyMovieModelFactory(communityApplyMovieModule, provider);
    }

    public static CommunityApplyMovieContract.Model proxyProvideCommunityApplyMovieModel(CommunityApplyMovieModule communityApplyMovieModule, CommunityApplyMovieModel communityApplyMovieModel) {
        return (CommunityApplyMovieContract.Model) Preconditions.checkNotNull(communityApplyMovieModule.provideCommunityApplyMovieModel(communityApplyMovieModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
