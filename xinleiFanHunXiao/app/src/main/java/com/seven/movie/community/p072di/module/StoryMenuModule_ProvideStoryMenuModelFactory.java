package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.StoryMenuContract;
import com.seven.movie.community.mvp.model.StoryMenuModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.StoryMenuModule_ProvideStoryMenuModelFactory */
/* loaded from: classes11.dex */
public final class StoryMenuModule_ProvideStoryMenuModelFactory implements Factory<StoryMenuContract.Model> {
    private final Provider<StoryMenuModel> modelProvider;
    private final StoryMenuModule module;

    public StoryMenuModule_ProvideStoryMenuModelFactory(StoryMenuModule storyMenuModule, Provider<StoryMenuModel> provider) {
        this.module = storyMenuModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public StoryMenuContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static StoryMenuContract.Model provideInstance(StoryMenuModule storyMenuModule, Provider<StoryMenuModel> provider) {
        return proxyProvideStoryMenuModel(storyMenuModule, provider.get());
    }

    public static StoryMenuModule_ProvideStoryMenuModelFactory create(StoryMenuModule storyMenuModule, Provider<StoryMenuModel> provider) {
        return new StoryMenuModule_ProvideStoryMenuModelFactory(storyMenuModule, provider);
    }

    public static StoryMenuContract.Model proxyProvideStoryMenuModel(StoryMenuModule storyMenuModule, StoryMenuModel storyMenuModel) {
        return (StoryMenuContract.Model) Preconditions.checkNotNull(storyMenuModule.provideStoryMenuModel(storyMenuModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
