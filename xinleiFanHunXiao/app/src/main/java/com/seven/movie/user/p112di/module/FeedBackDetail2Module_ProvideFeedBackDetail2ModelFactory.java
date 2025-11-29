package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackDetail2Contract;
import com.seven.movie.user.mvp.model.FeedBackDetail2Model;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.FeedBackDetail2Module_ProvideFeedBackDetail2ModelFactory */
/* loaded from: classes6.dex */
public final class FeedBackDetail2Module_ProvideFeedBackDetail2ModelFactory implements Factory<FeedBackDetail2Contract.Model> {
    private final Provider<FeedBackDetail2Model> modelProvider;
    private final FeedBackDetail2Module module;

    public FeedBackDetail2Module_ProvideFeedBackDetail2ModelFactory(FeedBackDetail2Module feedBackDetail2Module, Provider<FeedBackDetail2Model> provider) {
        this.module = feedBackDetail2Module;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public FeedBackDetail2Contract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static FeedBackDetail2Contract.Model provideInstance(FeedBackDetail2Module feedBackDetail2Module, Provider<FeedBackDetail2Model> provider) {
        return proxyProvideFeedBackDetail2Model(feedBackDetail2Module, provider.get());
    }

    public static FeedBackDetail2Module_ProvideFeedBackDetail2ModelFactory create(FeedBackDetail2Module feedBackDetail2Module, Provider<FeedBackDetail2Model> provider) {
        return new FeedBackDetail2Module_ProvideFeedBackDetail2ModelFactory(feedBackDetail2Module, provider);
    }

    public static FeedBackDetail2Contract.Model proxyProvideFeedBackDetail2Model(FeedBackDetail2Module feedBackDetail2Module, FeedBackDetail2Model feedBackDetail2Model) {
        return (FeedBackDetail2Contract.Model) Preconditions.checkNotNull(feedBackDetail2Module.provideFeedBackDetail2Model(feedBackDetail2Model), "Cannot return null from a non-@Nullable @Provides method");
    }
}
