package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.QuestionContract;
import com.seven.movie.user.mvp.model.QuestionModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.QuestionModule_ProvideQuestionModelFactory */
/* loaded from: classes6.dex */
public final class QuestionModule_ProvideQuestionModelFactory implements Factory<QuestionContract.Model> {
    private final Provider<QuestionModel> modelProvider;
    private final QuestionModule module;

    public QuestionModule_ProvideQuestionModelFactory(QuestionModule questionModule, Provider<QuestionModel> provider) {
        this.module = questionModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public QuestionContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static QuestionContract.Model provideInstance(QuestionModule questionModule, Provider<QuestionModel> provider) {
        return proxyProvideQuestionModel(questionModule, provider.get());
    }

    public static QuestionModule_ProvideQuestionModelFactory create(QuestionModule questionModule, Provider<QuestionModel> provider) {
        return new QuestionModule_ProvideQuestionModelFactory(questionModule, provider);
    }

    public static QuestionContract.Model proxyProvideQuestionModel(QuestionModule questionModule, QuestionModel questionModel) {
        return (QuestionContract.Model) Preconditions.checkNotNull(questionModule.provideQuestionModel(questionModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
