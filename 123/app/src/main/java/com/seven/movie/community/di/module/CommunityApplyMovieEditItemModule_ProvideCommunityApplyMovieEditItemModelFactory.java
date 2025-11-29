package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract;
import com.seven.movie.community.mvp.model.CommunityApplyMovieEditItemModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemModelFactory implements Factory<CommunityApplyMovieEditItemContract.Model> {
    private final Provider<CommunityApplyMovieEditItemModel> modelProvider;
    private final CommunityApplyMovieEditItemModule module;

    public CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemModelFactory(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule, Provider<CommunityApplyMovieEditItemModel> provider) {
        this.module = communityApplyMovieEditItemModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieEditItemContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityApplyMovieEditItemContract.Model provideInstance(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule, Provider<CommunityApplyMovieEditItemModel> provider) {
        return proxyProvideCommunityApplyMovieEditItemModel(communityApplyMovieEditItemModule, provider.get());
    }

    public static CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemModelFactory create(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule, Provider<CommunityApplyMovieEditItemModel> provider) {
        return new CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemModelFactory(communityApplyMovieEditItemModule, provider);
    }

    public static CommunityApplyMovieEditItemContract.Model proxyProvideCommunityApplyMovieEditItemModel(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule, CommunityApplyMovieEditItemModel communityApplyMovieEditItemModel) {
        return (CommunityApplyMovieEditItemContract.Model) Preconditions.checkNotNull(communityApplyMovieEditItemModule.provideCommunityApplyMovieEditItemModel(communityApplyMovieEditItemModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
