package com.jess.arms.di.module;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.di.module.ClientModule.RetrofitConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.Retrofit.Builder;

public final class ClientModule_ProvideRetrofitFactory implements Factory<Retrofit> {
    private final Provider<Application> applicationProvider;
    private final Provider<Builder> builderProvider;
    private final Provider<OkHttpClient> clientProvider;
    private final Provider<RetrofitConfiguration> configurationProvider;
    private final Provider<Gson> gsonProvider;
    private final Provider<HttpUrl> httpUrlProvider;

    public ClientModule_ProvideRetrofitFactory(Provider<Application> provider, Provider<RetrofitConfiguration> provider2, Provider<Builder> provider3, Provider<OkHttpClient> provider4, Provider<HttpUrl> provider5, Provider<Gson> provider6) {
        this.applicationProvider = provider;
        this.configurationProvider = provider2;
        this.builderProvider = provider3;
        this.clientProvider = provider4;
        this.httpUrlProvider = provider5;
        this.gsonProvider = provider6;
    }

    public Retrofit get() {
        return provideInstance(this.applicationProvider, this.configurationProvider, this.builderProvider, this.clientProvider, this.httpUrlProvider, this.gsonProvider);
    }

    public static Retrofit provideInstance(Provider<Application> provider, Provider<RetrofitConfiguration> provider2, Provider<Builder> provider3, Provider<OkHttpClient> provider4, Provider<HttpUrl> provider5, Provider<Gson> provider6) {
        return proxyProvideRetrofit((Application) provider.get(), (RetrofitConfiguration) provider2.get(), (Builder) provider3.get(), (OkHttpClient) provider4.get(), (HttpUrl) provider5.get(), (Gson) provider6.get());
    }

    public static ClientModule_ProvideRetrofitFactory create(Provider<Application> provider, Provider<RetrofitConfiguration> provider2, Provider<Builder> provider3, Provider<OkHttpClient> provider4, Provider<HttpUrl> provider5, Provider<Gson> provider6) {
        return new ClientModule_ProvideRetrofitFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static Retrofit proxyProvideRetrofit(Application application, RetrofitConfiguration retrofitConfiguration, Builder builder, OkHttpClient okHttpClient, HttpUrl httpUrl, Gson gson) {
        return (Retrofit) Preconditions.checkNotNull(ClientModule.provideRetrofit(application, retrofitConfiguration, builder, okHttpClient, httpUrl, gson), "Cannot return null from a non-@Nullable @Provides method");
    }
}
