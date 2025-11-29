package com.jess.arms.di.module;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.di.module.AppModule.GsonConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class AppModule_ProvideGsonFactory implements Factory<Gson> {
    private final Provider<Application> applicationProvider;
    private final Provider<GsonConfiguration> configurationProvider;

    public AppModule_ProvideGsonFactory(Provider<Application> provider, Provider<GsonConfiguration> provider2) {
        this.applicationProvider = provider;
        this.configurationProvider = provider2;
    }

    public Gson get() {
        return provideInstance(this.applicationProvider, this.configurationProvider);
    }

    public static Gson provideInstance(Provider<Application> provider, Provider<GsonConfiguration> provider2) {
        return proxyProvideGson((Application) provider.get(), (GsonConfiguration) provider2.get());
    }

    public static AppModule_ProvideGsonFactory create(Provider<Application> provider, Provider<GsonConfiguration> provider2) {
        return new AppModule_ProvideGsonFactory(provider, provider2);
    }

    public static Gson proxyProvideGson(Application application, GsonConfiguration gsonConfiguration) {
        return (Gson) Preconditions.checkNotNull(AppModule.provideGson(application, gsonConfiguration), "Cannot return null from a non-@Nullable @Provides method");
    }
}
