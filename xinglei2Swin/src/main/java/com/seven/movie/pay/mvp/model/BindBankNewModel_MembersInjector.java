package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class BindBankNewModel_MembersInjector implements MembersInjector<BindBankNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public BindBankNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<BindBankNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new BindBankNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(BindBankNewModel bindBankNewModel) {
        HBaseModel_MembersInjector.injectMGson(bindBankNewModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(bindBankNewModel, (Application) this.mApplicationProvider.get());
    }
}
