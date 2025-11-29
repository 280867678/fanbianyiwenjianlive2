package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class UserMessageModel_Factory implements Factory<UserMessageModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UserMessageModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public UserMessageModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UserMessageModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        UserMessageModel userMessageModel = new UserMessageModel(provider.get());
        UserMessageModel_MembersInjector.injectMGson(userMessageModel, provider2.get());
        UserMessageModel_MembersInjector.injectMApplication(userMessageModel, provider3.get());
        return userMessageModel;
    }

    public static UserMessageModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UserMessageModel_Factory(provider, provider2, provider3);
    }

    public static UserMessageModel newUserMessageModel(IRepositoryManager iRepositoryManager) {
        return new UserMessageModel(iRepositoryManager);
    }
}
