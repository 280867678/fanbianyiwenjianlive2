package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.PostCommunityContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.PostCommunityModule_ProvidePostCommunityViewFactory */
/* loaded from: classes11.dex */
public final class PostCommunityModule_ProvidePostCommunityViewFactory implements Factory<PostCommunityContract.View> {
    private final PostCommunityModule module;

    public PostCommunityModule_ProvidePostCommunityViewFactory(PostCommunityModule postCommunityModule) {
        this.module = postCommunityModule;
    }

    @Override // javax.inject.Provider
    public PostCommunityContract.View get() {
        return provideInstance(this.module);
    }

    public static PostCommunityContract.View provideInstance(PostCommunityModule postCommunityModule) {
        return proxyProvidePostCommunityView(postCommunityModule);
    }

    public static PostCommunityModule_ProvidePostCommunityViewFactory create(PostCommunityModule postCommunityModule) {
        return new PostCommunityModule_ProvidePostCommunityViewFactory(postCommunityModule);
    }

    public static PostCommunityContract.View proxyProvidePostCommunityView(PostCommunityModule postCommunityModule) {
        return (PostCommunityContract.View) Preconditions.checkNotNull(postCommunityModule.providePostCommunityView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
