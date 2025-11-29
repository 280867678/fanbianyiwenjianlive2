package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.NewerHomeContract;
import com.seven.movie.home.mvp.model.NewerHomeModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.di.module.NewerHomeModule_ProvideNewerHomeModelFactory */
/* loaded from: classes12.dex */
public final class NewerHomeModule_ProvideNewerHomeModelFactory implements Factory<NewerHomeContract.Model> {
    private final Provider<NewerHomeModel> modelProvider;
    private final NewerHomeModule module;

    public NewerHomeModule_ProvideNewerHomeModelFactory(NewerHomeModule newerHomeModule, Provider<NewerHomeModel> provider) {
        this.module = newerHomeModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public NewerHomeContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static NewerHomeContract.Model provideInstance(NewerHomeModule newerHomeModule, Provider<NewerHomeModel> provider) {
        return proxyProvideNewerHomeModel(newerHomeModule, provider.get());
    }

    public static NewerHomeModule_ProvideNewerHomeModelFactory create(NewerHomeModule newerHomeModule, Provider<NewerHomeModel> provider) {
        return new NewerHomeModule_ProvideNewerHomeModelFactory(newerHomeModule, provider);
    }

    public static NewerHomeContract.Model proxyProvideNewerHomeModel(NewerHomeModule newerHomeModule, NewerHomeModel newerHomeModel) {
        return (NewerHomeContract.Model) Preconditions.checkNotNull(newerHomeModule.provideNewerHomeModel(newerHomeModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
