package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class ReviewLVideoPresenter_Factory implements Factory<ReviewLVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ReviewLVideoContract$Model> modelProvider;
    private final Provider<ReviewLVideoContract$View> rootViewProvider;

    public ReviewLVideoPresenter_Factory(Provider<ReviewLVideoContract$Model> provider, Provider<ReviewLVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public ReviewLVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ReviewLVideoPresenter provideInstance(Provider<ReviewLVideoContract$Model> provider, Provider<ReviewLVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter reviewLVideoPresenter = new ReviewLVideoPresenter((ReviewLVideoContract$Model) provider.get(), (ReviewLVideoContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(reviewLVideoPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(reviewLVideoPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(reviewLVideoPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(reviewLVideoPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(reviewLVideoPresenter, (IRepositoryManager) provider7.get());
        return reviewLVideoPresenter;
    }

    public static ReviewLVideoPresenter_Factory create(Provider<ReviewLVideoContract$Model> provider, Provider<ReviewLVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ReviewLVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ReviewLVideoPresenter newReviewLVideoPresenter(ReviewLVideoContract$Model reviewLVideoContract$Model, ReviewLVideoContract$View reviewLVideoContract$View) {
        return new ReviewLVideoPresenter(reviewLVideoContract$Model, reviewLVideoContract$View);
    }
}
