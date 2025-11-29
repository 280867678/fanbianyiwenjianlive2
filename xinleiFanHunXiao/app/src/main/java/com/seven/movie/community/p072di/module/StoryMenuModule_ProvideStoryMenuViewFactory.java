package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.StoryMenuContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.StoryMenuModule_ProvideStoryMenuViewFactory */
/* loaded from: classes11.dex */
public final class StoryMenuModule_ProvideStoryMenuViewFactory implements Factory<StoryMenuContract.View> {
    private final StoryMenuModule module;

    public StoryMenuModule_ProvideStoryMenuViewFactory(StoryMenuModule storyMenuModule) {
        this.module = storyMenuModule;
    }

    @Override // javax.inject.Provider
    public StoryMenuContract.View get() {
        return provideInstance(this.module);
    }

    public static StoryMenuContract.View provideInstance(StoryMenuModule storyMenuModule) {
        return proxyProvideStoryMenuView(storyMenuModule);
    }

    public static StoryMenuModule_ProvideStoryMenuViewFactory create(StoryMenuModule storyMenuModule) {
        return new StoryMenuModule_ProvideStoryMenuViewFactory(storyMenuModule);
    }

    public static StoryMenuContract.View proxyProvideStoryMenuView(StoryMenuModule storyMenuModule) {
        return (StoryMenuContract.View) Preconditions.checkNotNull(storyMenuModule.provideStoryMenuView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
