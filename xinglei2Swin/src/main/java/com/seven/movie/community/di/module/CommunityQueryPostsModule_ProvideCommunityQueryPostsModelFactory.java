package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityQueryPostsContract$Model;
import com.seven.movie.community.mvp.model.CommunityQueryPostsModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class CommunityQueryPostsModule_ProvideCommunityQueryPostsModelFactory implements Factory<CommunityQueryPostsContract$Model> {
    private final Provider<CommunityQueryPostsModel> modelProvider;
    private final CommunityQueryPostsModule module;

    public CommunityQueryPostsModule_ProvideCommunityQueryPostsModelFactory(CommunityQueryPostsModule communityQueryPostsModule, Provider<CommunityQueryPostsModel> provider) {
        this.module = communityQueryPostsModule;
        this.modelProvider = provider;
    }

    public CommunityQueryPostsContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityQueryPostsContract$Model provideInstance(CommunityQueryPostsModule communityQueryPostsModule, Provider<CommunityQueryPostsModel> provider) {
        return proxyProvideCommunityQueryPostsModel(communityQueryPostsModule, (CommunityQueryPostsModel) provider.get());
    }

    public static CommunityQueryPostsModule_ProvideCommunityQueryPostsModelFactory create(CommunityQueryPostsModule communityQueryPostsModule, Provider<CommunityQueryPostsModel> provider) {
        return new CommunityQueryPostsModule_ProvideCommunityQueryPostsModelFactory(communityQueryPostsModule, provider);
    }

    public static CommunityQueryPostsContract$Model proxyProvideCommunityQueryPostsModel(CommunityQueryPostsModule communityQueryPostsModule, CommunityQueryPostsModel communityQueryPostsModel) {
        return (CommunityQueryPostsContract$Model) Preconditions.checkNotNull(communityQueryPostsModule.provideCommunityQueryPostsModel(communityQueryPostsModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
