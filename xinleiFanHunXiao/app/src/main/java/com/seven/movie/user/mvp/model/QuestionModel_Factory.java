package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class QuestionModel_Factory implements Factory<QuestionModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public QuestionModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public QuestionModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static QuestionModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        QuestionModel questionModel = new QuestionModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(questionModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(questionModel, provider3.get());
        QuestionModel_MembersInjector.injectMGson(questionModel, provider2.get());
        QuestionModel_MembersInjector.injectMApplication(questionModel, provider3.get());
        return questionModel;
    }

    public static QuestionModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new QuestionModel_Factory(provider, provider2, provider3);
    }

    public static QuestionModel newQuestionModel(IRepositoryManager iRepositoryManager) {
        return new QuestionModel(iRepositoryManager);
    }
}
