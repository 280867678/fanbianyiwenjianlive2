package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.QuestionContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.QuestionModule_ProvideQuestionViewFactory */
/* loaded from: classes6.dex */
public final class QuestionModule_ProvideQuestionViewFactory implements Factory<QuestionContract.View> {
    private final QuestionModule module;

    public QuestionModule_ProvideQuestionViewFactory(QuestionModule questionModule) {
        this.module = questionModule;
    }

    @Override // javax.inject.Provider
    public QuestionContract.View get() {
        return provideInstance(this.module);
    }

    public static QuestionContract.View provideInstance(QuestionModule questionModule) {
        return proxyProvideQuestionView(questionModule);
    }

    public static QuestionModule_ProvideQuestionViewFactory create(QuestionModule questionModule) {
        return new QuestionModule_ProvideQuestionViewFactory(questionModule);
    }

    public static QuestionContract.View proxyProvideQuestionView(QuestionModule questionModule) {
        return (QuestionContract.View) Preconditions.checkNotNull(questionModule.provideQuestionView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
