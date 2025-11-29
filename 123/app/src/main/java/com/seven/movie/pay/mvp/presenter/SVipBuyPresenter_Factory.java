package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.SVipBuyContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class SVipBuyPresenter_Factory implements Factory<SVipBuyPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SVipBuyContract.Model> modelProvider;
    private final Provider<SVipBuyContract.View> rootViewProvider;

    public SVipBuyPresenter_Factory(Provider<SVipBuyContract.Model> provider, Provider<SVipBuyContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SVipBuyPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SVipBuyPresenter provideInstance(Provider<SVipBuyContract.Model> provider, Provider<SVipBuyContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SVipBuyPresenter sVipBuyPresenter = new SVipBuyPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(sVipBuyPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(sVipBuyPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(sVipBuyPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(sVipBuyPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(sVipBuyPresenter, provider7.get());
        return sVipBuyPresenter;
    }

    public static SVipBuyPresenter_Factory create(Provider<SVipBuyContract.Model> provider, Provider<SVipBuyContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SVipBuyPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SVipBuyPresenter newSVipBuyPresenter(SVipBuyContract.Model model, SVipBuyContract.View view) {
        return new SVipBuyPresenter(model, view);
    }
}
