package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.FeedBackDetail2Contract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class FeedBackDetail2Presenter_Factory implements Factory<FeedBackDetail2Presenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<FeedBackDetail2Contract.Model> modelProvider;
    private final Provider<FeedBackDetail2Contract.View> rootViewProvider;

    public FeedBackDetail2Presenter_Factory(Provider<FeedBackDetail2Contract.Model> provider, Provider<FeedBackDetail2Contract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public FeedBackDetail2Presenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static FeedBackDetail2Presenter provideInstance(Provider<FeedBackDetail2Contract.Model> provider, Provider<FeedBackDetail2Contract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        FeedBackDetail2Presenter feedBackDetail2Presenter = new FeedBackDetail2Presenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(feedBackDetail2Presenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(feedBackDetail2Presenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(feedBackDetail2Presenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(feedBackDetail2Presenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(feedBackDetail2Presenter, provider7.get());
        return feedBackDetail2Presenter;
    }

    public static FeedBackDetail2Presenter_Factory create(Provider<FeedBackDetail2Contract.Model> provider, Provider<FeedBackDetail2Contract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new FeedBackDetail2Presenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FeedBackDetail2Presenter newFeedBackDetail2Presenter(FeedBackDetail2Contract.Model model, FeedBackDetail2Contract.View view) {
        return new FeedBackDetail2Presenter(model, view);
    }
}
