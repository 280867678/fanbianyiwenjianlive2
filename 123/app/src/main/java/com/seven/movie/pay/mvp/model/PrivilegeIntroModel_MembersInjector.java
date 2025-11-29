package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class PrivilegeIntroModel_MembersInjector implements MembersInjector<PrivilegeIntroModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public PrivilegeIntroModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<PrivilegeIntroModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new PrivilegeIntroModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(PrivilegeIntroModel privilegeIntroModel) {
        HBaseModel_MembersInjector.injectMGson(privilegeIntroModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(privilegeIntroModel, this.mApplicationProvider.get());
    }
}
