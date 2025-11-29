package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract;
import com.seven.movie.community.mvp.model.CommunityApplyMovieEditItemModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemModelFactory */
/* loaded from: classes11.dex */
public final class C4373xd1a4e733 implements Factory<CommunityApplyMovieEditItemContract.Model> {
    private final Provider<CommunityApplyMovieEditItemModel> modelProvider;
    private final CommunityApplyMovieEditItemModule module;

    public C4373xd1a4e733(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule, Provider<CommunityApplyMovieEditItemModel> provider) {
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

    public static C4373xd1a4e733 create(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule, Provider<CommunityApplyMovieEditItemModel> provider) {
        return new C4373xd1a4e733(communityApplyMovieEditItemModule, provider);
    }

    public static CommunityApplyMovieEditItemContract.Model proxyProvideCommunityApplyMovieEditItemModel(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule, CommunityApplyMovieEditItemModel communityApplyMovieEditItemModel) {
        return (CommunityApplyMovieEditItemContract.Model) Preconditions.checkNotNull(communityApplyMovieEditItemModule.provideCommunityApplyMovieEditItemModel(communityApplyMovieEditItemModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
