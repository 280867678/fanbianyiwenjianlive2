package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.QuestionContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class QuestionPresenter_Factory implements Factory<QuestionPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<QuestionContract.Model> modelProvider;
    private final Provider<QuestionContract.View> rootViewProvider;

    public QuestionPresenter_Factory(Provider<QuestionContract.Model> provider, Provider<QuestionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public QuestionPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static QuestionPresenter provideInstance(Provider<QuestionContract.Model> provider, Provider<QuestionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        QuestionPresenter questionPresenter = new QuestionPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(questionPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(questionPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(questionPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(questionPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(questionPresenter, provider7.get());
        return questionPresenter;
    }

    public static QuestionPresenter_Factory create(Provider<QuestionContract.Model> provider, Provider<QuestionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new QuestionPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static QuestionPresenter newQuestionPresenter(QuestionContract.Model model, QuestionContract.View view) {
        return new QuestionPresenter(model, view);
    }
}
