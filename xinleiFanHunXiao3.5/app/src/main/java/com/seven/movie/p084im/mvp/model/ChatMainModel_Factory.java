package com.seven.movie.p084im.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* renamed from: com.seven.movie.im.mvp.model.ChatMainModel_Factory */
/* loaded from: classes13.dex */
public final class ChatMainModel_Factory implements Factory<ChatMainModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ChatMainModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ChatMainModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ChatMainModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ChatMainModel chatMainModel = new ChatMainModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(chatMainModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(chatMainModel, provider3.get());
        ChatMainModel_MembersInjector.injectMGson(chatMainModel, provider2.get());
        ChatMainModel_MembersInjector.injectMApplication(chatMainModel, provider3.get());
        return chatMainModel;
    }

    public static ChatMainModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ChatMainModel_Factory(provider, provider2, provider3);
    }

    public static ChatMainModel newChatMainModel(IRepositoryManager iRepositoryManager) {
        return new ChatMainModel(iRepositoryManager);
    }
}
