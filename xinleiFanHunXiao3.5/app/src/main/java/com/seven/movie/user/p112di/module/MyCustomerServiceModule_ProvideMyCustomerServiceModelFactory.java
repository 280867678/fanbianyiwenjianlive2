package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MyCustomerServiceContract;
import com.seven.movie.user.mvp.model.MyCustomerServiceModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.MyCustomerServiceModule_ProvideMyCustomerServiceModelFactory */
/* loaded from: classes6.dex */
public final class MyCustomerServiceModule_ProvideMyCustomerServiceModelFactory implements Factory<MyCustomerServiceContract.Model> {
    private final Provider<MyCustomerServiceModel> modelProvider;
    private final MyCustomerServiceModule module;

    public MyCustomerServiceModule_ProvideMyCustomerServiceModelFactory(MyCustomerServiceModule myCustomerServiceModule, Provider<MyCustomerServiceModel> provider) {
        this.module = myCustomerServiceModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public MyCustomerServiceContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static MyCustomerServiceContract.Model provideInstance(MyCustomerServiceModule myCustomerServiceModule, Provider<MyCustomerServiceModel> provider) {
        return proxyProvideMyCustomerServiceModel(myCustomerServiceModule, provider.get());
    }

    public static MyCustomerServiceModule_ProvideMyCustomerServiceModelFactory create(MyCustomerServiceModule myCustomerServiceModule, Provider<MyCustomerServiceModel> provider) {
        return new MyCustomerServiceModule_ProvideMyCustomerServiceModelFactory(myCustomerServiceModule, provider);
    }

    public static MyCustomerServiceContract.Model proxyProvideMyCustomerServiceModel(MyCustomerServiceModule myCustomerServiceModule, MyCustomerServiceModel myCustomerServiceModel) {
        return (MyCustomerServiceContract.Model) Preconditions.checkNotNull(myCustomerServiceModule.provideMyCustomerServiceModel(myCustomerServiceModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
