package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.FeedBackDetailContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class FeedBackDetailPresenter_Factory implements Factory<FeedBackDetailPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<FeedBackDetailContract.Model> modelProvider;
    private final Provider<FeedBackDetailContract.View> rootViewProvider;

    public FeedBackDetailPresenter_Factory(Provider<FeedBackDetailContract.Model> provider, Provider<FeedBackDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public FeedBackDetailPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static FeedBackDetailPresenter provideInstance(Provider<FeedBackDetailContract.Model> provider, Provider<FeedBackDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        FeedBackDetailPresenter feedBackDetailPresenter = new FeedBackDetailPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(feedBackDetailPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(feedBackDetailPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(feedBackDetailPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(feedBackDetailPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(feedBackDetailPresenter, provider7.get());
        FeedBackDetailPresenter_MembersInjector.injectMErrorHandler(feedBackDetailPresenter, provider3.get());
        FeedBackDetailPresenter_MembersInjector.injectMApplication(feedBackDetailPresenter, provider4.get());
        FeedBackDetailPresenter_MembersInjector.injectMImageLoader(feedBackDetailPresenter, provider5.get());
        FeedBackDetailPresenter_MembersInjector.injectMAppManager(feedBackDetailPresenter, provider6.get());
        return feedBackDetailPresenter;
    }

    public static FeedBackDetailPresenter_Factory create(Provider<FeedBackDetailContract.Model> provider, Provider<FeedBackDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new FeedBackDetailPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FeedBackDetailPresenter newFeedBackDetailPresenter(FeedBackDetailContract.Model model, FeedBackDetailContract.View view) {
        return new FeedBackDetailPresenter(model, view);
    }
}
