package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MypromotionContract;
import com.seven.movie.user.mvp.model.MypromotionModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.MypromotionModule_ProvideMypromotionModelFactory */
/* loaded from: classes6.dex */
public final class MypromotionModule_ProvideMypromotionModelFactory implements Factory<MypromotionContract.Model> {
    private final Provider<MypromotionModel> modelProvider;
    private final MypromotionModule module;

    public MypromotionModule_ProvideMypromotionModelFactory(MypromotionModule mypromotionModule, Provider<MypromotionModel> provider) {
        this.module = mypromotionModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public MypromotionContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static MypromotionContract.Model provideInstance(MypromotionModule mypromotionModule, Provider<MypromotionModel> provider) {
        return proxyProvideMypromotionModel(mypromotionModule, provider.get());
    }

    public static MypromotionModule_ProvideMypromotionModelFactory create(MypromotionModule mypromotionModule, Provider<MypromotionModel> provider) {
        return new MypromotionModule_ProvideMypromotionModelFactory(mypromotionModule, provider);
    }

    public static MypromotionContract.Model proxyProvideMypromotionModel(MypromotionModule mypromotionModule, MypromotionModel mypromotionModel) {
        return (MypromotionContract.Model) Preconditions.checkNotNull(mypromotionModule.provideMypromotionModel(mypromotionModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
