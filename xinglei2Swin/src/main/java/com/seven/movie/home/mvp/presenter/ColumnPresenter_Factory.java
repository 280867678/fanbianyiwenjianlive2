package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.ColumnContract$Model;
import com.seven.movie.home.mvp.contract.ColumnContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class ColumnPresenter_Factory implements Factory<ColumnPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ColumnContract$Model> modelProvider;
    private final Provider<ColumnContract$View> rootViewProvider;

    public ColumnPresenter_Factory(Provider<ColumnContract$Model> provider, Provider<ColumnContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public ColumnPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ColumnPresenter provideInstance(Provider<ColumnContract$Model> provider, Provider<ColumnContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter columnPresenter = new ColumnPresenter((ColumnContract$Model) provider.get(), (ColumnContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(columnPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(columnPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(columnPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(columnPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(columnPresenter, (IRepositoryManager) provider7.get());
        return columnPresenter;
    }

    public static ColumnPresenter_Factory create(Provider<ColumnContract$Model> provider, Provider<ColumnContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ColumnPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ColumnPresenter newColumnPresenter(ColumnContract$Model columnContract$Model, ColumnContract$View columnContract$View) {
        return new ColumnPresenter(columnContract$Model, columnContract$View);
    }
}
