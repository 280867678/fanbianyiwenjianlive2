package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class SignatureModel_Factory implements Factory<SignatureModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SignatureModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SignatureModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SignatureModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SignatureModel signatureModel = new SignatureModel(provider.get());
        SignatureModel_MembersInjector.injectMGson(signatureModel, provider2.get());
        SignatureModel_MembersInjector.injectMApplication(signatureModel, provider3.get());
        return signatureModel;
    }

    public static SignatureModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SignatureModel_Factory(provider, provider2, provider3);
    }

    public static SignatureModel newSignatureModel(IRepositoryManager iRepositoryManager) {
        return new SignatureModel(iRepositoryManager);
    }
}
