package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.FeedBackHistoryContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class FeedBackHistoryPresenter_Factory implements Factory<FeedBackHistoryPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<FeedBackHistoryContract.Model> modelProvider;
    private final Provider<FeedBackHistoryContract.View> rootViewProvider;

    public FeedBackHistoryPresenter_Factory(Provider<FeedBackHistoryContract.Model> provider, Provider<FeedBackHistoryContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public FeedBackHistoryPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static FeedBackHistoryPresenter provideInstance(Provider<FeedBackHistoryContract.Model> provider, Provider<FeedBackHistoryContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        FeedBackHistoryPresenter feedBackHistoryPresenter = new FeedBackHistoryPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(feedBackHistoryPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(feedBackHistoryPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(feedBackHistoryPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(feedBackHistoryPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(feedBackHistoryPresenter, provider7.get());
        return feedBackHistoryPresenter;
    }

    public static FeedBackHistoryPresenter_Factory create(Provider<FeedBackHistoryContract.Model> provider, Provider<FeedBackHistoryContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new FeedBackHistoryPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FeedBackHistoryPresenter newFeedBackHistoryPresenter(FeedBackHistoryContract.Model model, FeedBackHistoryContract.View view) {
        return new FeedBackHistoryPresenter(model, view);
    }
}
