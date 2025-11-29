package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MySearchPromotionContract;
import com.seven.movie.user.mvp.model.MySearchPromotionModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.MySearchPromotionModule_ProvideMySearchPromotionModelFactory */
/* loaded from: classes6.dex */
public final class MySearchPromotionModule_ProvideMySearchPromotionModelFactory implements Factory<MySearchPromotionContract.Model> {
    private final Provider<MySearchPromotionModel> modelProvider;
    private final MySearchPromotionModule module;

    public MySearchPromotionModule_ProvideMySearchPromotionModelFactory(MySearchPromotionModule mySearchPromotionModule, Provider<MySearchPromotionModel> provider) {
        this.module = mySearchPromotionModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public MySearchPromotionContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static MySearchPromotionContract.Model provideInstance(MySearchPromotionModule mySearchPromotionModule, Provider<MySearchPromotionModel> provider) {
        return proxyProvideMySearchPromotionModel(mySearchPromotionModule, provider.get());
    }

    public static MySearchPromotionModule_ProvideMySearchPromotionModelFactory create(MySearchPromotionModule mySearchPromotionModule, Provider<MySearchPromotionModel> provider) {
        return new MySearchPromotionModule_ProvideMySearchPromotionModelFactory(mySearchPromotionModule, provider);
    }

    public static MySearchPromotionContract.Model proxyProvideMySearchPromotionModel(MySearchPromotionModule mySearchPromotionModule, MySearchPromotionModel mySearchPromotionModel) {
        return (MySearchPromotionContract.Model) Preconditions.checkNotNull(mySearchPromotionModule.provideMySearchPromotionModel(mySearchPromotionModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
