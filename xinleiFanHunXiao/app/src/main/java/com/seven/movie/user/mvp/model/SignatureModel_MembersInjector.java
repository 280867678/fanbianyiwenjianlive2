package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class SignatureModel_MembersInjector implements MembersInjector<SignatureModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SignatureModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SignatureModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SignatureModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SignatureModel signatureModel) {
        injectMGson(signatureModel, this.mGsonProvider.get());
        injectMApplication(signatureModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SignatureModel signatureModel, Gson gson) {
        signatureModel.mGson = gson;
    }

    public static void injectMApplication(SignatureModel signatureModel, Application application) {
        signatureModel.mApplication = application;
    }
}
