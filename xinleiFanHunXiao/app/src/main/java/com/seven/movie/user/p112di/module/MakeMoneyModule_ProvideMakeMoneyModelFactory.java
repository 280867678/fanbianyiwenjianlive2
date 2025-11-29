package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MakeMoneyContract;
import com.seven.movie.user.mvp.model.MakeMoneyModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.MakeMoneyModule_ProvideMakeMoneyModelFactory */
/* loaded from: classes6.dex */
public final class MakeMoneyModule_ProvideMakeMoneyModelFactory implements Factory<MakeMoneyContract.Model> {
    private final Provider<MakeMoneyModel> modelProvider;
    private final MakeMoneyModule module;

    public MakeMoneyModule_ProvideMakeMoneyModelFactory(MakeMoneyModule makeMoneyModule, Provider<MakeMoneyModel> provider) {
        this.module = makeMoneyModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public MakeMoneyContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static MakeMoneyContract.Model provideInstance(MakeMoneyModule makeMoneyModule, Provider<MakeMoneyModel> provider) {
        return proxyProvideMakeMoneyModel(makeMoneyModule, provider.get());
    }

    public static MakeMoneyModule_ProvideMakeMoneyModelFactory create(MakeMoneyModule makeMoneyModule, Provider<MakeMoneyModel> provider) {
        return new MakeMoneyModule_ProvideMakeMoneyModelFactory(makeMoneyModule, provider);
    }

    public static MakeMoneyContract.Model proxyProvideMakeMoneyModel(MakeMoneyModule makeMoneyModule, MakeMoneyModel makeMoneyModel) {
        return (MakeMoneyContract.Model) Preconditions.checkNotNull(makeMoneyModule.provideMakeMoneyModel(makeMoneyModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
