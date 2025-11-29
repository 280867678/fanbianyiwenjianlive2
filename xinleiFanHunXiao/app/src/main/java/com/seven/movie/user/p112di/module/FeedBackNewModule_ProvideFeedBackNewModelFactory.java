package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackNewContract;
import com.seven.movie.user.mvp.model.FeedBackNewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.FeedBackNewModule_ProvideFeedBackNewModelFactory */
/* loaded from: classes6.dex */
public final class FeedBackNewModule_ProvideFeedBackNewModelFactory implements Factory<FeedBackNewContract.Model> {
    private final Provider<FeedBackNewModel> modelProvider;
    private final FeedBackNewModule module;

    public FeedBackNewModule_ProvideFeedBackNewModelFactory(FeedBackNewModule feedBackNewModule, Provider<FeedBackNewModel> provider) {
        this.module = feedBackNewModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public FeedBackNewContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static FeedBackNewContract.Model provideInstance(FeedBackNewModule feedBackNewModule, Provider<FeedBackNewModel> provider) {
        return proxyProvideFeedBackNewModel(feedBackNewModule, provider.get());
    }

    public static FeedBackNewModule_ProvideFeedBackNewModelFactory create(FeedBackNewModule feedBackNewModule, Provider<FeedBackNewModel> provider) {
        return new FeedBackNewModule_ProvideFeedBackNewModelFactory(feedBackNewModule, provider);
    }

    public static FeedBackNewContract.Model proxyProvideFeedBackNewModel(FeedBackNewModule feedBackNewModule, FeedBackNewModel feedBackNewModel) {
        return (FeedBackNewContract.Model) Preconditions.checkNotNull(feedBackNewModule.provideFeedBackNewModel(feedBackNewModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
