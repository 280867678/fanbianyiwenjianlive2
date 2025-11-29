package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackOrder2Contract;
import com.seven.movie.user.mvp.model.FeedBackOrder2Model;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.FeedBackOrder2Module_ProvideFeedBackOrder2ModelFactory */
/* loaded from: classes6.dex */
public final class FeedBackOrder2Module_ProvideFeedBackOrder2ModelFactory implements Factory<FeedBackOrder2Contract.Model> {
    private final Provider<FeedBackOrder2Model> modelProvider;
    private final FeedBackOrder2Module module;

    public FeedBackOrder2Module_ProvideFeedBackOrder2ModelFactory(FeedBackOrder2Module feedBackOrder2Module, Provider<FeedBackOrder2Model> provider) {
        this.module = feedBackOrder2Module;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public FeedBackOrder2Contract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static FeedBackOrder2Contract.Model provideInstance(FeedBackOrder2Module feedBackOrder2Module, Provider<FeedBackOrder2Model> provider) {
        return proxyProvideFeedBackOrder2Model(feedBackOrder2Module, provider.get());
    }

    public static FeedBackOrder2Module_ProvideFeedBackOrder2ModelFactory create(FeedBackOrder2Module feedBackOrder2Module, Provider<FeedBackOrder2Model> provider) {
        return new FeedBackOrder2Module_ProvideFeedBackOrder2ModelFactory(feedBackOrder2Module, provider);
    }

    public static FeedBackOrder2Contract.Model proxyProvideFeedBackOrder2Model(FeedBackOrder2Module feedBackOrder2Module, FeedBackOrder2Model feedBackOrder2Model) {
        return (FeedBackOrder2Contract.Model) Preconditions.checkNotNull(feedBackOrder2Module.provideFeedBackOrder2Model(feedBackOrder2Model), "Cannot return null from a non-@Nullable @Provides method");
    }
}
