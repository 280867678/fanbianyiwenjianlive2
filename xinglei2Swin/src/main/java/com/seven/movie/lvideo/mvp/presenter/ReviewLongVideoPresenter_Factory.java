package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.ReviewLongVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.ReviewLongVideoContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class ReviewLongVideoPresenter_Factory implements Factory<ReviewLongVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ReviewLongVideoContract$Model> modelProvider;
    private final Provider<ReviewLongVideoContract$View> rootViewProvider;

    public ReviewLongVideoPresenter_Factory(Provider<ReviewLongVideoContract$Model> provider, Provider<ReviewLongVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public ReviewLongVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ReviewLongVideoPresenter provideInstance(Provider<ReviewLongVideoContract$Model> provider, Provider<ReviewLongVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter reviewLongVideoPresenter = new ReviewLongVideoPresenter((ReviewLongVideoContract$Model) provider.get(), (ReviewLongVideoContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(reviewLongVideoPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(reviewLongVideoPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(reviewLongVideoPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(reviewLongVideoPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(reviewLongVideoPresenter, (IRepositoryManager) provider7.get());
        return reviewLongVideoPresenter;
    }

    public static ReviewLongVideoPresenter_Factory create(Provider<ReviewLongVideoContract$Model> provider, Provider<ReviewLongVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ReviewLongVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ReviewLongVideoPresenter newReviewLongVideoPresenter(ReviewLongVideoContract$Model reviewLongVideoContract$Model, ReviewLongVideoContract$View reviewLongVideoContract$View) {
        return new ReviewLongVideoPresenter(reviewLongVideoContract$Model, reviewLongVideoContract$View);
    }
}
