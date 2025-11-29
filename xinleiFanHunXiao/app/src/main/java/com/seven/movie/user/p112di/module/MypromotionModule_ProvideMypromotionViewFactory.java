package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MypromotionContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.MypromotionModule_ProvideMypromotionViewFactory */
/* loaded from: classes6.dex */
public final class MypromotionModule_ProvideMypromotionViewFactory implements Factory<MypromotionContract.View> {
    private final MypromotionModule module;

    public MypromotionModule_ProvideMypromotionViewFactory(MypromotionModule mypromotionModule) {
        this.module = mypromotionModule;
    }

    @Override // javax.inject.Provider
    public MypromotionContract.View get() {
        return provideInstance(this.module);
    }

    public static MypromotionContract.View provideInstance(MypromotionModule mypromotionModule) {
        return proxyProvideMypromotionView(mypromotionModule);
    }

    public static MypromotionModule_ProvideMypromotionViewFactory create(MypromotionModule mypromotionModule) {
        return new MypromotionModule_ProvideMypromotionViewFactory(mypromotionModule);
    }

    public static MypromotionContract.View proxyProvideMypromotionView(MypromotionModule mypromotionModule) {
        return (MypromotionContract.View) Preconditions.checkNotNull(mypromotionModule.provideMypromotionView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
