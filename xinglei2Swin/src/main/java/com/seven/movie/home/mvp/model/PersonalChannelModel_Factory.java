package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class PersonalChannelModel_Factory implements Factory<PersonalChannelModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PersonalChannelModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public PersonalChannelModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PersonalChannelModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel personalChannelModel = new PersonalChannelModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(personalChannelModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(personalChannelModel, (Application) provider3.get());
        PersonalChannelModel_MembersInjector.injectMGson(personalChannelModel, (Gson) provider2.get());
        PersonalChannelModel_MembersInjector.injectMApplication(personalChannelModel, (Application) provider3.get());
        return personalChannelModel;
    }

    public static PersonalChannelModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PersonalChannelModel_Factory(provider, provider2, provider3);
    }

    public static PersonalChannelModel newPersonalChannelModel(IRepositoryManager iRepositoryManager) {
        return new PersonalChannelModel(iRepositoryManager);
    }
}
