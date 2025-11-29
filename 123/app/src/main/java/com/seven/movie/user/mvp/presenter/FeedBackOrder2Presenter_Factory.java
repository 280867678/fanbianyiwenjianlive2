package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.FeedBackOrder2Contract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class FeedBackOrder2Presenter_Factory implements Factory<FeedBackOrder2Presenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<FeedBackOrder2Contract.Model> modelProvider;
    private final Provider<FeedBackOrder2Contract.View> rootViewProvider;

    public FeedBackOrder2Presenter_Factory(Provider<FeedBackOrder2Contract.Model> provider, Provider<FeedBackOrder2Contract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public FeedBackOrder2Presenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static FeedBackOrder2Presenter provideInstance(Provider<FeedBackOrder2Contract.Model> provider, Provider<FeedBackOrder2Contract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        FeedBackOrder2Presenter feedBackOrder2Presenter = new FeedBackOrder2Presenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(feedBackOrder2Presenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(feedBackOrder2Presenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(feedBackOrder2Presenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(feedBackOrder2Presenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(feedBackOrder2Presenter, provider7.get());
        return feedBackOrder2Presenter;
    }

    public static FeedBackOrder2Presenter_Factory create(Provider<FeedBackOrder2Contract.Model> provider, Provider<FeedBackOrder2Contract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new FeedBackOrder2Presenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FeedBackOrder2Presenter newFeedBackOrder2Presenter(FeedBackOrder2Contract.Model model, FeedBackOrder2Contract.View view) {
        return new FeedBackOrder2Presenter(model, view);
    }
}
