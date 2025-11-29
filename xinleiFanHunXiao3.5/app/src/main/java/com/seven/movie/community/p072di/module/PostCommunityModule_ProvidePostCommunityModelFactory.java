package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.PostCommunityContract;
import com.seven.movie.community.mvp.model.PostCommunityModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.PostCommunityModule_ProvidePostCommunityModelFactory */
/* loaded from: classes11.dex */
public final class PostCommunityModule_ProvidePostCommunityModelFactory implements Factory<PostCommunityContract.Model> {
    private final Provider<PostCommunityModel> modelProvider;
    private final PostCommunityModule module;

    public PostCommunityModule_ProvidePostCommunityModelFactory(PostCommunityModule postCommunityModule, Provider<PostCommunityModel> provider) {
        this.module = postCommunityModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public PostCommunityContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static PostCommunityContract.Model provideInstance(PostCommunityModule postCommunityModule, Provider<PostCommunityModel> provider) {
        return proxyProvidePostCommunityModel(postCommunityModule, provider.get());
    }

    public static PostCommunityModule_ProvidePostCommunityModelFactory create(PostCommunityModule postCommunityModule, Provider<PostCommunityModel> provider) {
        return new PostCommunityModule_ProvidePostCommunityModelFactory(postCommunityModule, provider);
    }

    public static PostCommunityContract.Model proxyProvidePostCommunityModel(PostCommunityModule postCommunityModule, PostCommunityModel postCommunityModel) {
        return (PostCommunityContract.Model) Preconditions.checkNotNull(postCommunityModule.providePostCommunityModel(postCommunityModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
