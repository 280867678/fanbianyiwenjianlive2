package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVHotContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class LVHotPresenter_Factory implements Factory<LVHotPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVHotContract.Model> modelProvider;
    private final Provider<LVHotContract.View> rootViewProvider;

    public LVHotPresenter_Factory(Provider<LVHotContract.Model> provider, Provider<LVHotContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LVHotPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVHotPresenter provideInstance(Provider<LVHotContract.Model> provider, Provider<LVHotContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LVHotPresenter lVHotPresenter = new LVHotPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVHotPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVHotPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVHotPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVHotPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVHotPresenter, provider7.get());
        return lVHotPresenter;
    }

    public static LVHotPresenter_Factory create(Provider<LVHotContract.Model> provider, Provider<LVHotContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVHotPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVHotPresenter newLVHotPresenter(LVHotContract.Model model, LVHotContract.View view) {
        return new LVHotPresenter(model, view);
    }
}
