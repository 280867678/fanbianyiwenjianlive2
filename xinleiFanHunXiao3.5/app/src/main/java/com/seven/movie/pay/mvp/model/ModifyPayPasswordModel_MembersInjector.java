package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class ModifyPayPasswordModel_MembersInjector implements MembersInjector<ModifyPayPasswordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ModifyPayPasswordModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ModifyPayPasswordModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ModifyPayPasswordModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ModifyPayPasswordModel modifyPayPasswordModel) {
        HBaseModel_MembersInjector.injectMGson(modifyPayPasswordModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(modifyPayPasswordModel, this.mApplicationProvider.get());
    }
}
