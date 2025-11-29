package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.ClearCacheContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class ClearCachePresenter_Factory implements Factory<ClearCachePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ClearCacheContract.Model> modelProvider;
    private final Provider<ClearCacheContract.View> rootViewProvider;

    public ClearCachePresenter_Factory(Provider<ClearCacheContract.Model> provider, Provider<ClearCacheContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ClearCachePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ClearCachePresenter provideInstance(Provider<ClearCacheContract.Model> provider, Provider<ClearCacheContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ClearCachePresenter clearCachePresenter = new ClearCachePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(clearCachePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(clearCachePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(clearCachePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(clearCachePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(clearCachePresenter, provider7.get());
        ClearCachePresenter_MembersInjector.injectMErrorHandler(clearCachePresenter, provider3.get());
        ClearCachePresenter_MembersInjector.injectMApplication(clearCachePresenter, provider4.get());
        ClearCachePresenter_MembersInjector.injectMImageLoader(clearCachePresenter, provider5.get());
        ClearCachePresenter_MembersInjector.injectMAppManager(clearCachePresenter, provider6.get());
        return clearCachePresenter;
    }

    public static ClearCachePresenter_Factory create(Provider<ClearCacheContract.Model> provider, Provider<ClearCacheContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ClearCachePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ClearCachePresenter newClearCachePresenter(ClearCacheContract.Model model, ClearCacheContract.View view) {
        return new ClearCachePresenter(model, view);
    }
}
