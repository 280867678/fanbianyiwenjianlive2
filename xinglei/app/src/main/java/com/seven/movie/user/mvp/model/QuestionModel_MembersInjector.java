package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class QuestionModel_MembersInjector implements MembersInjector<QuestionModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public QuestionModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<QuestionModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new QuestionModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(QuestionModel questionModel) {
        HBaseModel_MembersInjector.injectMGson(questionModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(questionModel, this.mApplicationProvider.get());
        injectMGson(questionModel, this.mGsonProvider.get());
        injectMApplication(questionModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(QuestionModel questionModel, Gson gson) {
        questionModel.mGson = gson;
    }

    public static void injectMApplication(QuestionModel questionModel, Application application) {
        questionModel.mApplication = application;
    }
}
