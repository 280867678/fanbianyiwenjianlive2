package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.QuestionDetailContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.QuestionDetailModule_ProvideQuestionDetailViewFactory */
/* loaded from: classes6.dex */
public final class QuestionDetailModule_ProvideQuestionDetailViewFactory implements Factory<QuestionDetailContract.View> {
    private final QuestionDetailModule module;

    public QuestionDetailModule_ProvideQuestionDetailViewFactory(QuestionDetailModule questionDetailModule) {
        this.module = questionDetailModule;
    }

    @Override // javax.inject.Provider
    public QuestionDetailContract.View get() {
        return provideInstance(this.module);
    }

    public static QuestionDetailContract.View provideInstance(QuestionDetailModule questionDetailModule) {
        return proxyProvideQuestionDetailView(questionDetailModule);
    }

    public static QuestionDetailModule_ProvideQuestionDetailViewFactory create(QuestionDetailModule questionDetailModule) {
        return new QuestionDetailModule_ProvideQuestionDetailViewFactory(questionDetailModule);
    }

    public static QuestionDetailContract.View proxyProvideQuestionDetailView(QuestionDetailModule questionDetailModule) {
        return (QuestionDetailContract.View) Preconditions.checkNotNull(questionDetailModule.provideQuestionDetailView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
