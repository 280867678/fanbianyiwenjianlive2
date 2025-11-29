package com.jess.arms.p047di.module;

import android.app.Application;
import com.jess.arms.integration.AppManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.jess.arms.di.module.AppModule_ProvideAppManagerFactory */
/* loaded from: classes7.dex */
public final class AppModule_ProvideAppManagerFactory implements Factory<AppManager> {
    private final Provider<Application> applicationProvider;

    public AppModule_ProvideAppManagerFactory(Provider<Application> provider) {
        this.applicationProvider = provider;
    }

    @Override // javax.inject.Provider
    public AppManager get() {
        return provideInstance(this.applicationProvider);
    }

    public static AppManager provideInstance(Provider<Application> provider) {
        return proxyProvideAppManager(provider.get());
    }

    public static AppModule_ProvideAppManagerFactory create(Provider<Application> provider) {
        return new AppModule_ProvideAppManagerFactory(provider);
    }

    public static AppManager proxyProvideAppManager(Application application) {
        return (AppManager) Preconditions.checkNotNull(AppModule.provideAppManager(application), "Cannot return null from a non-@Nullable @Provides method");
    }
}
