package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.FeedBackDetailNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class FeedBackDetailNewPresenter_Factory implements Factory<FeedBackDetailNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<FeedBackDetailNewContract.Model> modelProvider;
    private final Provider<FeedBackDetailNewContract.View> rootViewProvider;

    public FeedBackDetailNewPresenter_Factory(Provider<FeedBackDetailNewContract.Model> provider, Provider<FeedBackDetailNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public FeedBackDetailNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static FeedBackDetailNewPresenter provideInstance(Provider<FeedBackDetailNewContract.Model> provider, Provider<FeedBackDetailNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        FeedBackDetailNewPresenter feedBackDetailNewPresenter = new FeedBackDetailNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(feedBackDetailNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(feedBackDetailNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(feedBackDetailNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(feedBackDetailNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(feedBackDetailNewPresenter, provider7.get());
        return feedBackDetailNewPresenter;
    }

    public static FeedBackDetailNewPresenter_Factory create(Provider<FeedBackDetailNewContract.Model> provider, Provider<FeedBackDetailNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new FeedBackDetailNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FeedBackDetailNewPresenter newFeedBackDetailNewPresenter(FeedBackDetailNewContract.Model model, FeedBackDetailNewContract.View view) {
        return new FeedBackDetailNewPresenter(model, view);
    }
}
