package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.ColumnUpContract$Model;
import com.seven.movie.home.mvp.contract.ColumnUpContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class ColumnUpPresenter_Factory implements Factory<ColumnUpPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ColumnUpContract$Model> modelProvider;
    private final Provider<ColumnUpContract$View> rootViewProvider;

    public ColumnUpPresenter_Factory(Provider<ColumnUpContract$Model> provider, Provider<ColumnUpContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public ColumnUpPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ColumnUpPresenter provideInstance(Provider<ColumnUpContract$Model> provider, Provider<ColumnUpContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter columnUpPresenter = new ColumnUpPresenter((ColumnUpContract$Model) provider.get(), (ColumnUpContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(columnUpPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(columnUpPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(columnUpPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(columnUpPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(columnUpPresenter, (IRepositoryManager) provider7.get());
        return columnUpPresenter;
    }

    public static ColumnUpPresenter_Factory create(Provider<ColumnUpContract$Model> provider, Provider<ColumnUpContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ColumnUpPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ColumnUpPresenter newColumnUpPresenter(ColumnUpContract$Model columnUpContract$Model, ColumnUpContract$View columnUpContract$View) {
        return new ColumnUpPresenter(columnUpContract$Model, columnUpContract$View);
    }
}
