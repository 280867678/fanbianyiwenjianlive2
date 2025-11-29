package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract;
import com.seven.movie.community.mvp.model.CommunityApplyMovieEditModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditModelFactory */
/* loaded from: classes11.dex */
public final class C4375x3fdbc853 implements Factory<CommunityApplyMovieEditContract.Model> {
    private final Provider<CommunityApplyMovieEditModel> modelProvider;
    private final CommunityApplyMovieEditModule module;

    public C4375x3fdbc853(CommunityApplyMovieEditModule communityApplyMovieEditModule, Provider<CommunityApplyMovieEditModel> provider) {
        this.module = communityApplyMovieEditModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieEditContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityApplyMovieEditContract.Model provideInstance(CommunityApplyMovieEditModule communityApplyMovieEditModule, Provider<CommunityApplyMovieEditModel> provider) {
        return proxyProvideCommunityApplyMovieEditModel(communityApplyMovieEditModule, provider.get());
    }

    public static C4375x3fdbc853 create(CommunityApplyMovieEditModule communityApplyMovieEditModule, Provider<CommunityApplyMovieEditModel> provider) {
        return new C4375x3fdbc853(communityApplyMovieEditModule, provider);
    }

    public static CommunityApplyMovieEditContract.Model proxyProvideCommunityApplyMovieEditModel(CommunityApplyMovieEditModule communityApplyMovieEditModule, CommunityApplyMovieEditModel communityApplyMovieEditModel) {
        return (CommunityApplyMovieEditContract.Model) Preconditions.checkNotNull(communityApplyMovieEditModule.provideCommunityApplyMovieEditModel(communityApplyMovieEditModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
