package com.seven.movie.smallweb.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.smallweb.mvp.contract.SmallWebContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class SmallWebPresenter_Factory implements Factory<SmallWebPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SmallWebContract.Model> modelProvider;
    private final Provider<SmallWebContract.View> rootViewProvider;

    public SmallWebPresenter_Factory(Provider<SmallWebContract.Model> provider, Provider<SmallWebContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SmallWebPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SmallWebPresenter provideInstance(Provider<SmallWebContract.Model> provider, Provider<SmallWebContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SmallWebPresenter smallWebPresenter = new SmallWebPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(smallWebPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(smallWebPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(smallWebPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(smallWebPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(smallWebPresenter, provider7.get());
        return smallWebPresenter;
    }

    public static SmallWebPresenter_Factory create(Provider<SmallWebContract.Model> provider, Provider<SmallWebContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SmallWebPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SmallWebPresenter newSmallWebPresenter(SmallWebContract.Model model, SmallWebContract.View view) {
        return new SmallWebPresenter(model, view);
    }
}
