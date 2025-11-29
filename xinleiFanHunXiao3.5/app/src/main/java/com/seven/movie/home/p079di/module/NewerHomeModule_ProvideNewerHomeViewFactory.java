package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.NewerHomeContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.home.di.module.NewerHomeModule_ProvideNewerHomeViewFactory */
/* loaded from: classes12.dex */
public final class NewerHomeModule_ProvideNewerHomeViewFactory implements Factory<NewerHomeContract.View> {
    private final NewerHomeModule module;

    public NewerHomeModule_ProvideNewerHomeViewFactory(NewerHomeModule newerHomeModule) {
        this.module = newerHomeModule;
    }

    @Override // javax.inject.Provider
    public NewerHomeContract.View get() {
        return provideInstance(this.module);
    }

    public static NewerHomeContract.View provideInstance(NewerHomeModule newerHomeModule) {
        return proxyProvideNewerHomeView(newerHomeModule);
    }

    public static NewerHomeModule_ProvideNewerHomeViewFactory create(NewerHomeModule newerHomeModule) {
        return new NewerHomeModule_ProvideNewerHomeViewFactory(newerHomeModule);
    }

    public static NewerHomeContract.View proxyProvideNewerHomeView(NewerHomeModule newerHomeModule) {
        return (NewerHomeContract.View) Preconditions.checkNotNull(newerHomeModule.provideNewerHomeView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
