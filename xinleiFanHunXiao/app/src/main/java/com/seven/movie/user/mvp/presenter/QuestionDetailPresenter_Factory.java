package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.QuestionDetailContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class QuestionDetailPresenter_Factory implements Factory<QuestionDetailPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<QuestionDetailContract.Model> modelProvider;
    private final Provider<QuestionDetailContract.View> rootViewProvider;

    public QuestionDetailPresenter_Factory(Provider<QuestionDetailContract.Model> provider, Provider<QuestionDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public QuestionDetailPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static QuestionDetailPresenter provideInstance(Provider<QuestionDetailContract.Model> provider, Provider<QuestionDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        QuestionDetailPresenter questionDetailPresenter = new QuestionDetailPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(questionDetailPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(questionDetailPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(questionDetailPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(questionDetailPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(questionDetailPresenter, provider7.get());
        return questionDetailPresenter;
    }

    public static QuestionDetailPresenter_Factory create(Provider<QuestionDetailContract.Model> provider, Provider<QuestionDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new QuestionDetailPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static QuestionDetailPresenter newQuestionDetailPresenter(QuestionDetailContract.Model model, QuestionDetailContract.View view) {
        return new QuestionDetailPresenter(model, view);
    }
}
