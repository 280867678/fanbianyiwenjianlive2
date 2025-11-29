package com.seven.movie.actress.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.actress.mvp.contract.ActressInfoContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes8.dex */
public final class ActressInfoPresenter_Factory implements Factory<ActressInfoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ActressInfoContract.Model> modelProvider;
    private final Provider<ActressInfoContract.View> rootViewProvider;

    public ActressInfoPresenter_Factory(Provider<ActressInfoContract.Model> provider, Provider<ActressInfoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ActressInfoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ActressInfoPresenter provideInstance(Provider<ActressInfoContract.Model> provider, Provider<ActressInfoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ActressInfoPresenter actressInfoPresenter = new ActressInfoPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(actressInfoPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(actressInfoPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(actressInfoPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(actressInfoPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(actressInfoPresenter, provider7.get());
        return actressInfoPresenter;
    }

    public static ActressInfoPresenter_Factory create(Provider<ActressInfoContract.Model> provider, Provider<ActressInfoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ActressInfoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ActressInfoPresenter newActressInfoPresenter(ActressInfoContract.Model model, ActressInfoContract.View view) {
        return new ActressInfoPresenter(model, view);
    }
}
