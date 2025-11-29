package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MyCustomerServiceContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.MyCustomerServiceModule_ProvideMyCustomerServiceViewFactory */
/* loaded from: classes6.dex */
public final class MyCustomerServiceModule_ProvideMyCustomerServiceViewFactory implements Factory<MyCustomerServiceContract.View> {
    private final MyCustomerServiceModule module;

    public MyCustomerServiceModule_ProvideMyCustomerServiceViewFactory(MyCustomerServiceModule myCustomerServiceModule) {
        this.module = myCustomerServiceModule;
    }

    @Override // javax.inject.Provider
    public MyCustomerServiceContract.View get() {
        return provideInstance(this.module);
    }

    public static MyCustomerServiceContract.View provideInstance(MyCustomerServiceModule myCustomerServiceModule) {
        return proxyProvideMyCustomerServiceView(myCustomerServiceModule);
    }

    public static MyCustomerServiceModule_ProvideMyCustomerServiceViewFactory create(MyCustomerServiceModule myCustomerServiceModule) {
        return new MyCustomerServiceModule_ProvideMyCustomerServiceViewFactory(myCustomerServiceModule);
    }

    public static MyCustomerServiceContract.View proxyProvideMyCustomerServiceView(MyCustomerServiceModule myCustomerServiceModule) {
        return (MyCustomerServiceContract.View) Preconditions.checkNotNull(myCustomerServiceModule.provideMyCustomerServiceView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
