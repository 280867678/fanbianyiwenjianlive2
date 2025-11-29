package com.seven.movie.imgsearch.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes13.dex */
public final class ImgSearchResultPresenter_Factory implements Factory<ImgSearchResultPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ImgSearchResultContract.Model> modelProvider;
    private final Provider<ImgSearchResultContract.View> rootViewProvider;

    public ImgSearchResultPresenter_Factory(Provider<ImgSearchResultContract.Model> provider, Provider<ImgSearchResultContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ImgSearchResultPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ImgSearchResultPresenter provideInstance(Provider<ImgSearchResultContract.Model> provider, Provider<ImgSearchResultContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ImgSearchResultPresenter imgSearchResultPresenter = new ImgSearchResultPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(imgSearchResultPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(imgSearchResultPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(imgSearchResultPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(imgSearchResultPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(imgSearchResultPresenter, provider7.get());
        return imgSearchResultPresenter;
    }

    public static ImgSearchResultPresenter_Factory create(Provider<ImgSearchResultContract.Model> provider, Provider<ImgSearchResultContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ImgSearchResultPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ImgSearchResultPresenter newImgSearchResultPresenter(ImgSearchResultContract.Model model, ImgSearchResultContract.View view) {
        return new ImgSearchResultPresenter(model, view);
    }
}
