package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.svideo.mvp.contract.SVideoClassifyListContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes4.dex */
public final class SVideoClassifyListPresenter_Factory implements Factory<SVideoClassifyListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SVideoClassifyListContract.Model> modelProvider;
    private final Provider<SVideoClassifyListContract.View> rootViewProvider;

    public SVideoClassifyListPresenter_Factory(Provider<SVideoClassifyListContract.Model> provider, Provider<SVideoClassifyListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SVideoClassifyListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SVideoClassifyListPresenter provideInstance(Provider<SVideoClassifyListContract.Model> provider, Provider<SVideoClassifyListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SVideoClassifyListPresenter sVideoClassifyListPresenter = new SVideoClassifyListPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(sVideoClassifyListPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(sVideoClassifyListPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(sVideoClassifyListPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(sVideoClassifyListPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(sVideoClassifyListPresenter, provider7.get());
        SVideoClassifyListPresenter_MembersInjector.injectMErrorHandler(sVideoClassifyListPresenter, provider3.get());
        SVideoClassifyListPresenter_MembersInjector.injectMApplication(sVideoClassifyListPresenter, provider4.get());
        SVideoClassifyListPresenter_MembersInjector.injectMImageLoader(sVideoClassifyListPresenter, provider5.get());
        SVideoClassifyListPresenter_MembersInjector.injectMAppManager(sVideoClassifyListPresenter, provider6.get());
        return sVideoClassifyListPresenter;
    }

    public static SVideoClassifyListPresenter_Factory create(Provider<SVideoClassifyListContract.Model> provider, Provider<SVideoClassifyListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SVideoClassifyListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SVideoClassifyListPresenter newSVideoClassifyListPresenter(SVideoClassifyListContract.Model model, SVideoClassifyListContract.View view) {
        return new SVideoClassifyListPresenter(model, view);
    }
}
