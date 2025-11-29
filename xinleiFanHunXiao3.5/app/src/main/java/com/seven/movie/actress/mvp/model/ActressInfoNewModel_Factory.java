package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes8.dex */
public final class ActressInfoNewModel_Factory implements Factory<ActressInfoNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ActressInfoNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ActressInfoNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ActressInfoNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ActressInfoNewModel actressInfoNewModel = new ActressInfoNewModel(provider.get());
        ActressInfoNewModel_MembersInjector.injectMGson(actressInfoNewModel, provider2.get());
        ActressInfoNewModel_MembersInjector.injectMApplication(actressInfoNewModel, provider3.get());
        return actressInfoNewModel;
    }

    public static ActressInfoNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ActressInfoNewModel_Factory(provider, provider2, provider3);
    }

    public static ActressInfoNewModel newActressInfoNewModel(IRepositoryManager iRepositoryManager) {
        return new ActressInfoNewModel(iRepositoryManager);
    }
}
