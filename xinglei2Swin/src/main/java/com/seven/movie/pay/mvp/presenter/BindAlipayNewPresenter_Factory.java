package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract.Model;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class BindAlipayNewPresenter_Factory implements Factory<BindAlipayNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<Model> modelProvider;
    private final Provider<View> rootViewProvider;

    public BindAlipayNewPresenter_Factory(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public BindAlipayNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static BindAlipayNewPresenter provideInstance(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter bindAlipayNewPresenter = new BindAlipayNewPresenter((Model) provider.get(), (View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(bindAlipayNewPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(bindAlipayNewPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(bindAlipayNewPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(bindAlipayNewPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(bindAlipayNewPresenter, (IRepositoryManager) provider7.get());
        return bindAlipayNewPresenter;
    }

    public static BindAlipayNewPresenter_Factory create(Provider<Model> provider, Provider<View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new BindAlipayNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static BindAlipayNewPresenter newBindAlipayNewPresenter(Model model, View view) {
        return new BindAlipayNewPresenter(model, view);
    }
}
