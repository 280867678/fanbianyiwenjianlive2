package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.PostCommunityContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class PostCommunityModule_ProvidePostCommunityViewFactory implements Factory<PostCommunityContract$View> {
    private final PostCommunityModule module;

    public PostCommunityModule_ProvidePostCommunityViewFactory(PostCommunityModule postCommunityModule) {
        this.module = postCommunityModule;
    }

    public PostCommunityContract$View get() {
        return provideInstance(this.module);
    }

    public static PostCommunityContract$View provideInstance(PostCommunityModule postCommunityModule) {
        return proxyProvidePostCommunityView(postCommunityModule);
    }

    public static PostCommunityModule_ProvidePostCommunityViewFactory create(PostCommunityModule postCommunityModule) {
        return new PostCommunityModule_ProvidePostCommunityViewFactory(postCommunityModule);
    }

    public static PostCommunityContract$View proxyProvidePostCommunityView(PostCommunityModule postCommunityModule) {
        return (PostCommunityContract$View) Preconditions.checkNotNull(postCommunityModule.providePostCommunityView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
