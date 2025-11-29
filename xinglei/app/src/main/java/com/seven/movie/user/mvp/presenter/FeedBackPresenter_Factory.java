package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.FeedBackContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class FeedBackPresenter_Factory implements Factory<FeedBackPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<FeedBackContract.Model> modelProvider;
    private final Provider<FeedBackContract.View> rootViewProvider;

    public FeedBackPresenter_Factory(Provider<FeedBackContract.Model> provider, Provider<FeedBackContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public FeedBackPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static FeedBackPresenter provideInstance(Provider<FeedBackContract.Model> provider, Provider<FeedBackContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        FeedBackPresenter feedBackPresenter = new FeedBackPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(feedBackPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(feedBackPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(feedBackPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(feedBackPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(feedBackPresenter, provider7.get());
        FeedBackPresenter_MembersInjector.injectMErrorHandler(feedBackPresenter, provider3.get());
        FeedBackPresenter_MembersInjector.injectMApplication(feedBackPresenter, provider4.get());
        FeedBackPresenter_MembersInjector.injectMImageLoader(feedBackPresenter, provider5.get());
        FeedBackPresenter_MembersInjector.injectMAppManager(feedBackPresenter, provider6.get());
        return feedBackPresenter;
    }

    public static FeedBackPresenter_Factory create(Provider<FeedBackContract.Model> provider, Provider<FeedBackContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new FeedBackPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FeedBackPresenter newFeedBackPresenter(FeedBackContract.Model model, FeedBackContract.View view) {
        return new FeedBackPresenter(model, view);
    }
}
