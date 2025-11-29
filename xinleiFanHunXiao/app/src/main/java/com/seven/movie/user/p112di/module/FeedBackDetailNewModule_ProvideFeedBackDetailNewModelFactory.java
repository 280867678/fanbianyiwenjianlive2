package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackDetailNewContract;
import com.seven.movie.user.mvp.model.FeedBackDetailNewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.FeedBackDetailNewModule_ProvideFeedBackDetailNewModelFactory */
/* loaded from: classes6.dex */
public final class FeedBackDetailNewModule_ProvideFeedBackDetailNewModelFactory implements Factory<FeedBackDetailNewContract.Model> {
    private final Provider<FeedBackDetailNewModel> modelProvider;
    private final FeedBackDetailNewModule module;

    public FeedBackDetailNewModule_ProvideFeedBackDetailNewModelFactory(FeedBackDetailNewModule feedBackDetailNewModule, Provider<FeedBackDetailNewModel> provider) {
        this.module = feedBackDetailNewModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public FeedBackDetailNewContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static FeedBackDetailNewContract.Model provideInstance(FeedBackDetailNewModule feedBackDetailNewModule, Provider<FeedBackDetailNewModel> provider) {
        return proxyProvideFeedBackDetailNewModel(feedBackDetailNewModule, provider.get());
    }

    public static FeedBackDetailNewModule_ProvideFeedBackDetailNewModelFactory create(FeedBackDetailNewModule feedBackDetailNewModule, Provider<FeedBackDetailNewModel> provider) {
        return new FeedBackDetailNewModule_ProvideFeedBackDetailNewModelFactory(feedBackDetailNewModule, provider);
    }

    public static FeedBackDetailNewContract.Model proxyProvideFeedBackDetailNewModel(FeedBackDetailNewModule feedBackDetailNewModule, FeedBackDetailNewModel feedBackDetailNewModel) {
        return (FeedBackDetailNewContract.Model) Preconditions.checkNotNull(feedBackDetailNewModule.provideFeedBackDetailNewModel(feedBackDetailNewModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
