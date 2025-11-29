package com.seven.movie.commonpage.p067di.module;

import com.seven.movie.commonpage.mvp.contract.SuggestBackContract;
import com.seven.movie.commonpage.mvp.model.SuggestBackModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.commonpage.di.module.SuggestBackModule_ProvideSuggestBackModelFactory */
/* loaded from: classes10.dex */
public final class SuggestBackModule_ProvideSuggestBackModelFactory implements Factory<SuggestBackContract.Model> {
    private final Provider<SuggestBackModel> modelProvider;
    private final SuggestBackModule module;

    public SuggestBackModule_ProvideSuggestBackModelFactory(SuggestBackModule suggestBackModule, Provider<SuggestBackModel> provider) {
        this.module = suggestBackModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SuggestBackContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SuggestBackContract.Model provideInstance(SuggestBackModule suggestBackModule, Provider<SuggestBackModel> provider) {
        return proxyProvideSuggestBackModel(suggestBackModule, provider.get());
    }

    public static SuggestBackModule_ProvideSuggestBackModelFactory create(SuggestBackModule suggestBackModule, Provider<SuggestBackModel> provider) {
        return new SuggestBackModule_ProvideSuggestBackModelFactory(suggestBackModule, provider);
    }

    public static SuggestBackContract.Model proxyProvideSuggestBackModel(SuggestBackModule suggestBackModule, SuggestBackModel suggestBackModel) {
        return (SuggestBackContract.Model) Preconditions.checkNotNull(suggestBackModule.provideSuggestBackModel(suggestBackModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
