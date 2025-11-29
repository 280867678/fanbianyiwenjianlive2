package com.seven.movie.im.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ChatMainModel_Factory implements Factory<ChatMainModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ChatMainModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public ChatMainModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ChatMainModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel chatMainModel = new ChatMainModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(chatMainModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(chatMainModel, (Application) provider3.get());
        ChatMainModel_MembersInjector.injectMGson(chatMainModel, (Gson) provider2.get());
        ChatMainModel_MembersInjector.injectMApplication(chatMainModel, (Application) provider3.get());
        return chatMainModel;
    }

    public static ChatMainModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ChatMainModel_Factory(provider, provider2, provider3);
    }

    public static ChatMainModel newChatMainModel(IRepositoryManager iRepositoryManager) {
        return new ChatMainModel(iRepositoryManager);
    }
}
