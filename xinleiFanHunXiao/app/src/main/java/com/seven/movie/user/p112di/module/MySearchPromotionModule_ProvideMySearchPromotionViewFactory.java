package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MySearchPromotionContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.MySearchPromotionModule_ProvideMySearchPromotionViewFactory */
/* loaded from: classes6.dex */
public final class MySearchPromotionModule_ProvideMySearchPromotionViewFactory implements Factory<MySearchPromotionContract.View> {
    private final MySearchPromotionModule module;

    public MySearchPromotionModule_ProvideMySearchPromotionViewFactory(MySearchPromotionModule mySearchPromotionModule) {
        this.module = mySearchPromotionModule;
    }

    @Override // javax.inject.Provider
    public MySearchPromotionContract.View get() {
        return provideInstance(this.module);
    }

    public static MySearchPromotionContract.View provideInstance(MySearchPromotionModule mySearchPromotionModule) {
        return proxyProvideMySearchPromotionView(mySearchPromotionModule);
    }

    public static MySearchPromotionModule_ProvideMySearchPromotionViewFactory create(MySearchPromotionModule mySearchPromotionModule) {
        return new MySearchPromotionModule_ProvideMySearchPromotionViewFactory(mySearchPromotionModule);
    }

    public static MySearchPromotionContract.View proxyProvideMySearchPromotionView(MySearchPromotionModule mySearchPromotionModule) {
        return (MySearchPromotionContract.View) Preconditions.checkNotNull(mySearchPromotionModule.provideMySearchPromotionView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
