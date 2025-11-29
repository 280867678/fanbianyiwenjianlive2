package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class QuestionDetailModel_Factory implements Factory<QuestionDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public QuestionDetailModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public QuestionDetailModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static QuestionDetailModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        QuestionDetailModel questionDetailModel = new QuestionDetailModel(provider.get());
        QuestionDetailModel_MembersInjector.injectMGson(questionDetailModel, provider2.get());
        QuestionDetailModel_MembersInjector.injectMApplication(questionDetailModel, provider3.get());
        return questionDetailModel;
    }

    public static QuestionDetailModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new QuestionDetailModel_Factory(provider, provider2, provider3);
    }

    public static QuestionDetailModel newQuestionDetailModel(IRepositoryManager iRepositoryManager) {
        return new QuestionDetailModel(iRepositoryManager);
    }
}
