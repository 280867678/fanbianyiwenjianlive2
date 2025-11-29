package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.StoryMenuContract$Model;
import com.seven.movie.community.mvp.model.StoryMenuModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class StoryMenuModule_ProvideStoryMenuModelFactory implements Factory<StoryMenuContract$Model> {
    private final Provider<StoryMenuModel> modelProvider;
    private final StoryMenuModule module;

    public StoryMenuModule_ProvideStoryMenuModelFactory(StoryMenuModule storyMenuModule, Provider<StoryMenuModel> provider) {
        this.module = storyMenuModule;
        this.modelProvider = provider;
    }

    public StoryMenuContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static StoryMenuContract$Model provideInstance(StoryMenuModule storyMenuModule, Provider<StoryMenuModel> provider) {
        return proxyProvideStoryMenuModel(storyMenuModule, (StoryMenuModel) provider.get());
    }

    public static StoryMenuModule_ProvideStoryMenuModelFactory create(StoryMenuModule storyMenuModule, Provider<StoryMenuModel> provider) {
        return new StoryMenuModule_ProvideStoryMenuModelFactory(storyMenuModule, provider);
    }

    public static StoryMenuContract$Model proxyProvideStoryMenuModel(StoryMenuModule storyMenuModule, StoryMenuModel storyMenuModel) {
        return (StoryMenuContract$Model) Preconditions.checkNotNull(storyMenuModule.provideStoryMenuModel(storyMenuModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
