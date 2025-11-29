package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract;
import com.seven.movie.community.mvp.model.CommunityApplyMovieDetailModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailModelFactory */
/* loaded from: classes11.dex */
public final class C4372xf2079b33 implements Factory<CommunityApplyMovieDetailContract.Model> {
    private final Provider<CommunityApplyMovieDetailModel> modelProvider;
    private final CommunityApplyMovieDetailModule module;

    public C4372xf2079b33(CommunityApplyMovieDetailModule communityApplyMovieDetailModule, Provider<CommunityApplyMovieDetailModel> provider) {
        this.module = communityApplyMovieDetailModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieDetailContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityApplyMovieDetailContract.Model provideInstance(CommunityApplyMovieDetailModule communityApplyMovieDetailModule, Provider<CommunityApplyMovieDetailModel> provider) {
        return proxyProvideCommunityApplyMovieDetailModel(communityApplyMovieDetailModule, provider.get());
    }

    public static C4372xf2079b33 create(CommunityApplyMovieDetailModule communityApplyMovieDetailModule, Provider<CommunityApplyMovieDetailModel> provider) {
        return new C4372xf2079b33(communityApplyMovieDetailModule, provider);
    }

    public static CommunityApplyMovieDetailContract.Model proxyProvideCommunityApplyMovieDetailModel(CommunityApplyMovieDetailModule communityApplyMovieDetailModule, CommunityApplyMovieDetailModel communityApplyMovieDetailModel) {
        return (CommunityApplyMovieDetailContract.Model) Preconditions.checkNotNull(communityApplyMovieDetailModule.provideCommunityApplyMovieDetailModel(communityApplyMovieDetailModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
