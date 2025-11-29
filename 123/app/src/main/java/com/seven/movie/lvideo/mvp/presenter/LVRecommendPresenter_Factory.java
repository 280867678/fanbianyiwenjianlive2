package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class LVRecommendPresenter_Factory implements Factory<LVRecommendPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVRecommendContract.Model> modelProvider;
    private final Provider<LVRecommendContract.View> rootViewProvider;

    public LVRecommendPresenter_Factory(Provider<LVRecommendContract.Model> provider, Provider<LVRecommendContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LVRecommendPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVRecommendPresenter provideInstance(Provider<LVRecommendContract.Model> provider, Provider<LVRecommendContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LVRecommendPresenter lVRecommendPresenter = new LVRecommendPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVRecommendPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVRecommendPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVRecommendPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVRecommendPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVRecommendPresenter, provider7.get());
        return lVRecommendPresenter;
    }

    public static LVRecommendPresenter_Factory create(Provider<LVRecommendContract.Model> provider, Provider<LVRecommendContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVRecommendPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVRecommendPresenter newLVRecommendPresenter(LVRecommendContract.Model model, LVRecommendContract.View view) {
        return new LVRecommendPresenter(model, view);
    }
}
