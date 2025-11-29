package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class BindAlipayNewModel_MembersInjector implements MembersInjector<BindAlipayNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public BindAlipayNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<BindAlipayNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new BindAlipayNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(BindAlipayNewModel bindAlipayNewModel) {
        HBaseModel_MembersInjector.injectMGson(bindAlipayNewModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(bindAlipayNewModel, this.mApplicationProvider.get());
    }
}
