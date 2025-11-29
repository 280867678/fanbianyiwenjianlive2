package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes4.dex */
public final class SVideoSingleClassifyListPresenter_Factory implements Factory<SVideoSingleClassifyListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SVideoSingleClassifyListContract.Model> modelProvider;
    private final Provider<SVideoSingleClassifyListContract.View> rootViewProvider;

    public SVideoSingleClassifyListPresenter_Factory(Provider<SVideoSingleClassifyListContract.Model> provider, Provider<SVideoSingleClassifyListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SVideoSingleClassifyListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SVideoSingleClassifyListPresenter provideInstance(Provider<SVideoSingleClassifyListContract.Model> provider, Provider<SVideoSingleClassifyListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SVideoSingleClassifyListPresenter sVideoSingleClassifyListPresenter = new SVideoSingleClassifyListPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(sVideoSingleClassifyListPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(sVideoSingleClassifyListPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(sVideoSingleClassifyListPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(sVideoSingleClassifyListPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(sVideoSingleClassifyListPresenter, provider7.get());
        SVideoSingleClassifyListPresenter_MembersInjector.injectMErrorHandler(sVideoSingleClassifyListPresenter, provider3.get());
        SVideoSingleClassifyListPresenter_MembersInjector.injectMApplication(sVideoSingleClassifyListPresenter, provider4.get());
        SVideoSingleClassifyListPresenter_MembersInjector.injectMImageLoader(sVideoSingleClassifyListPresenter, provider5.get());
        SVideoSingleClassifyListPresenter_MembersInjector.injectMAppManager(sVideoSingleClassifyListPresenter, provider6.get());
        return sVideoSingleClassifyListPresenter;
    }

    public static SVideoSingleClassifyListPresenter_Factory create(Provider<SVideoSingleClassifyListContract.Model> provider, Provider<SVideoSingleClassifyListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SVideoSingleClassifyListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SVideoSingleClassifyListPresenter newSVideoSingleClassifyListPresenter(SVideoSingleClassifyListContract.Model model, SVideoSingleClassifyListContract.View view) {
        return new SVideoSingleClassifyListPresenter(model, view);
    }
}
