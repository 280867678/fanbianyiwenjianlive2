package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.ScanLoginContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class ScanLoginPresenter_Factory implements Factory<ScanLoginPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ScanLoginContract.Model> modelProvider;
    private final Provider<ScanLoginContract.View> rootViewProvider;

    public ScanLoginPresenter_Factory(Provider<ScanLoginContract.Model> provider, Provider<ScanLoginContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ScanLoginPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ScanLoginPresenter provideInstance(Provider<ScanLoginContract.Model> provider, Provider<ScanLoginContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ScanLoginPresenter scanLoginPresenter = new ScanLoginPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(scanLoginPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(scanLoginPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(scanLoginPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(scanLoginPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(scanLoginPresenter, provider7.get());
        return scanLoginPresenter;
    }

    public static ScanLoginPresenter_Factory create(Provider<ScanLoginContract.Model> provider, Provider<ScanLoginContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ScanLoginPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ScanLoginPresenter newScanLoginPresenter(ScanLoginContract.Model model, ScanLoginContract.View view) {
        return new ScanLoginPresenter(model, view);
    }
}
