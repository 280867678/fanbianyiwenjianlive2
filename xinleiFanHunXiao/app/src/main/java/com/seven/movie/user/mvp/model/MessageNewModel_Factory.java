package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MessageNewModel_Factory implements Factory<MessageNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MessageNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MessageNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MessageNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MessageNewModel messageNewModel = new MessageNewModel(provider.get());
        MessageNewModel_MembersInjector.injectMGson(messageNewModel, provider2.get());
        MessageNewModel_MembersInjector.injectMApplication(messageNewModel, provider3.get());
        return messageNewModel;
    }

    public static MessageNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MessageNewModel_Factory(provider, provider2, provider3);
    }

    public static MessageNewModel newMessageNewModel(IRepositoryManager iRepositoryManager) {
        return new MessageNewModel(iRepositoryManager);
    }
}
