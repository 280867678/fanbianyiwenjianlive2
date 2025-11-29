package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.SystemMessageContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class SystemMessagePresenter_Factory implements Factory<SystemMessagePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SystemMessageContract.Model> modelProvider;
    private final Provider<SystemMessageContract.View> rootViewProvider;

    public SystemMessagePresenter_Factory(Provider<SystemMessageContract.Model> provider, Provider<SystemMessageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SystemMessagePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SystemMessagePresenter provideInstance(Provider<SystemMessageContract.Model> provider, Provider<SystemMessageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SystemMessagePresenter systemMessagePresenter = new SystemMessagePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(systemMessagePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(systemMessagePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(systemMessagePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(systemMessagePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(systemMessagePresenter, provider7.get());
        SystemMessagePresenter_MembersInjector.injectMErrorHandler(systemMessagePresenter, provider3.get());
        SystemMessagePresenter_MembersInjector.injectMApplication(systemMessagePresenter, provider4.get());
        SystemMessagePresenter_MembersInjector.injectMImageLoader(systemMessagePresenter, provider5.get());
        SystemMessagePresenter_MembersInjector.injectMAppManager(systemMessagePresenter, provider6.get());
        return systemMessagePresenter;
    }

    public static SystemMessagePresenter_Factory create(Provider<SystemMessageContract.Model> provider, Provider<SystemMessageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SystemMessagePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SystemMessagePresenter newSystemMessagePresenter(SystemMessageContract.Model model, SystemMessageContract.View view) {
        return new SystemMessagePresenter(model, view);
    }
}
