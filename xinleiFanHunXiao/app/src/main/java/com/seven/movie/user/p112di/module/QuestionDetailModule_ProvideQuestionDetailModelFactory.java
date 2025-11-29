package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.QuestionDetailContract;
import com.seven.movie.user.mvp.model.QuestionDetailModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.QuestionDetailModule_ProvideQuestionDetailModelFactory */
/* loaded from: classes6.dex */
public final class QuestionDetailModule_ProvideQuestionDetailModelFactory implements Factory<QuestionDetailContract.Model> {
    private final Provider<QuestionDetailModel> modelProvider;
    private final QuestionDetailModule module;

    public QuestionDetailModule_ProvideQuestionDetailModelFactory(QuestionDetailModule questionDetailModule, Provider<QuestionDetailModel> provider) {
        this.module = questionDetailModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public QuestionDetailContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static QuestionDetailContract.Model provideInstance(QuestionDetailModule questionDetailModule, Provider<QuestionDetailModel> provider) {
        return proxyProvideQuestionDetailModel(questionDetailModule, provider.get());
    }

    public static QuestionDetailModule_ProvideQuestionDetailModelFactory create(QuestionDetailModule questionDetailModule, Provider<QuestionDetailModel> provider) {
        return new QuestionDetailModule_ProvideQuestionDetailModelFactory(questionDetailModule, provider);
    }

    public static QuestionDetailContract.Model proxyProvideQuestionDetailModel(QuestionDetailModule questionDetailModule, QuestionDetailModel questionDetailModel) {
        return (QuestionDetailContract.Model) Preconditions.checkNotNull(questionDetailModule.provideQuestionDetailModel(questionDetailModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
