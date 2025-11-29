package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class InvitationCodeModel_Factory implements Factory<InvitationCodeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public InvitationCodeModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public InvitationCodeModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static InvitationCodeModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        InvitationCodeModel invitationCodeModel = new InvitationCodeModel(provider.get());
        InvitationCodeModel_MembersInjector.injectMGson(invitationCodeModel, provider2.get());
        InvitationCodeModel_MembersInjector.injectMApplication(invitationCodeModel, provider3.get());
        return invitationCodeModel;
    }

    public static InvitationCodeModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new InvitationCodeModel_Factory(provider, provider2, provider3);
    }

    public static InvitationCodeModel newInvitationCodeModel(IRepositoryManager iRepositoryManager) {
        return new InvitationCodeModel(iRepositoryManager);
    }
}
