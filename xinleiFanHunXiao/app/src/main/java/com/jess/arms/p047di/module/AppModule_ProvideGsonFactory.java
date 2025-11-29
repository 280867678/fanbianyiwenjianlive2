package com.jess.arms.p047di.module;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.p047di.module.AppModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.jess.arms.di.module.AppModule_ProvideGsonFactory */
/* loaded from: classes7.dex */
public final class AppModule_ProvideGsonFactory implements Factory<Gson> {
    private final Provider<Application> applicationProvider;
    private final Provider<AppModule.GsonConfiguration> configurationProvider;

    public AppModule_ProvideGsonFactory(Provider<Application> provider, Provider<AppModule.GsonConfiguration> provider2) {
        this.applicationProvider = provider;
        this.configurationProvider = provider2;
    }

    @Override // javax.inject.Provider
    public Gson get() {
        return provideInstance(this.applicationProvider, this.configurationProvider);
    }

    public static Gson provideInstance(Provider<Application> provider, Provider<AppModule.GsonConfiguration> provider2) {
        return proxyProvideGson(provider.get(), provider2.get());
    }

    public static AppModule_ProvideGsonFactory create(Provider<Application> provider, Provider<AppModule.GsonConfiguration> provider2) {
        return new AppModule_ProvideGsonFactory(provider, provider2);
    }

    public static Gson proxyProvideGson(Application application, AppModule.GsonConfiguration gsonConfiguration) {
        return (Gson) Preconditions.checkNotNull(AppModule.provideGson(application, gsonConfiguration), "Cannot return null from a non-@Nullable @Provides method");
    }
}
