package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.BindFlashUsdtContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class BindFlashUsdtPresenter_Factory implements Factory<BindFlashUsdtPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<BindFlashUsdtContract.Model> modelProvider;
    private final Provider<BindFlashUsdtContract.View> rootViewProvider;

    public BindFlashUsdtPresenter_Factory(Provider<BindFlashUsdtContract.Model> provider, Provider<BindFlashUsdtContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public BindFlashUsdtPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static BindFlashUsdtPresenter provideInstance(Provider<BindFlashUsdtContract.Model> provider, Provider<BindFlashUsdtContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        BindFlashUsdtPresenter bindFlashUsdtPresenter = new BindFlashUsdtPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(bindFlashUsdtPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(bindFlashUsdtPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(bindFlashUsdtPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(bindFlashUsdtPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(bindFlashUsdtPresenter, provider7.get());
        return bindFlashUsdtPresenter;
    }

    public static BindFlashUsdtPresenter_Factory create(Provider<BindFlashUsdtContract.Model> provider, Provider<BindFlashUsdtContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new BindFlashUsdtPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static BindFlashUsdtPresenter newBindFlashUsdtPresenter(BindFlashUsdtContract.Model model, BindFlashUsdtContract.View view) {
        return new BindFlashUsdtPresenter(model, view);
    }
}
