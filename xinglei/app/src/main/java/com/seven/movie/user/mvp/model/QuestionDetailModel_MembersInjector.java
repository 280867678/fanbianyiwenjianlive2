package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class QuestionDetailModel_MembersInjector implements MembersInjector<QuestionDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public QuestionDetailModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<QuestionDetailModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new QuestionDetailModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(QuestionDetailModel questionDetailModel) {
        injectMGson(questionDetailModel, this.mGsonProvider.get());
        injectMApplication(questionDetailModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(QuestionDetailModel questionDetailModel, Gson gson) {
        questionDetailModel.mGson = gson;
    }

    public static void injectMApplication(QuestionDetailModel questionDetailModel, Application application) {
        questionDetailModel.mApplication = application;
    }
}
