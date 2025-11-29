package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.ColumnFlowContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes12.dex */
public final class ColumnFlowPresenter_Factory implements Factory<ColumnFlowPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ColumnFlowContract.Model> modelProvider;
    private final Provider<ColumnFlowContract.View> rootViewProvider;

    public ColumnFlowPresenter_Factory(Provider<ColumnFlowContract.Model> provider, Provider<ColumnFlowContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ColumnFlowPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ColumnFlowPresenter provideInstance(Provider<ColumnFlowContract.Model> provider, Provider<ColumnFlowContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ColumnFlowPresenter columnFlowPresenter = new ColumnFlowPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(columnFlowPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(columnFlowPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(columnFlowPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(columnFlowPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(columnFlowPresenter, provider7.get());
        return columnFlowPresenter;
    }

    public static ColumnFlowPresenter_Factory create(Provider<ColumnFlowContract.Model> provider, Provider<ColumnFlowContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ColumnFlowPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ColumnFlowPresenter newColumnFlowPresenter(ColumnFlowContract.Model model, ColumnFlowContract.View view) {
        return new ColumnFlowPresenter(model, view);
    }
}
