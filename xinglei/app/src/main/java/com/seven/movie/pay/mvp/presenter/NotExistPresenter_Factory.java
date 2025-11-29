package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.NotExistContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class NotExistPresenter_Factory implements Factory<NotExistPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<NotExistContract.Model> modelProvider;
    private final Provider<NotExistContract.View> rootViewProvider;

    public NotExistPresenter_Factory(Provider<NotExistContract.Model> provider, Provider<NotExistContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public NotExistPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static NotExistPresenter provideInstance(Provider<NotExistContract.Model> provider, Provider<NotExistContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        NotExistPresenter notExistPresenter = new NotExistPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(notExistPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(notExistPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(notExistPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(notExistPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(notExistPresenter, provider7.get());
        return notExistPresenter;
    }

    public static NotExistPresenter_Factory create(Provider<NotExistContract.Model> provider, Provider<NotExistContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new NotExistPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static NotExistPresenter newNotExistPresenter(NotExistContract.Model model, NotExistContract.View view) {
        return new NotExistPresenter(model, view);
    }
}
