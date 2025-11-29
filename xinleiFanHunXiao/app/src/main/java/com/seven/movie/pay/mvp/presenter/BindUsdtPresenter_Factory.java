package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.BindUsdtContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class BindUsdtPresenter_Factory implements Factory<BindUsdtPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<BindUsdtContract.Model> modelProvider;
    private final Provider<BindUsdtContract.View> rootViewProvider;

    public BindUsdtPresenter_Factory(Provider<BindUsdtContract.Model> provider, Provider<BindUsdtContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public BindUsdtPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static BindUsdtPresenter provideInstance(Provider<BindUsdtContract.Model> provider, Provider<BindUsdtContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        BindUsdtPresenter bindUsdtPresenter = new BindUsdtPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(bindUsdtPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(bindUsdtPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(bindUsdtPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(bindUsdtPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(bindUsdtPresenter, provider7.get());
        return bindUsdtPresenter;
    }

    public static BindUsdtPresenter_Factory create(Provider<BindUsdtContract.Model> provider, Provider<BindUsdtContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new BindUsdtPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static BindUsdtPresenter newBindUsdtPresenter(BindUsdtContract.Model model, BindUsdtContract.View view) {
        return new BindUsdtPresenter(model, view);
    }
}
