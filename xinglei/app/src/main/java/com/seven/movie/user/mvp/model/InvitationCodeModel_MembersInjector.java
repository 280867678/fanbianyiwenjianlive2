package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class InvitationCodeModel_MembersInjector implements MembersInjector<InvitationCodeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public InvitationCodeModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<InvitationCodeModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new InvitationCodeModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(InvitationCodeModel invitationCodeModel) {
        injectMGson(invitationCodeModel, this.mGsonProvider.get());
        injectMApplication(invitationCodeModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(InvitationCodeModel invitationCodeModel, Gson gson) {
        invitationCodeModel.mGson = gson;
    }

    public static void injectMApplication(InvitationCodeModel invitationCodeModel, Application application) {
        invitationCodeModel.mApplication = application;
    }
}
