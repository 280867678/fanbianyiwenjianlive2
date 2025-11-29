package com.seven.movie.svideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.svideo.mvp.contract.SvPlayerContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes5.dex */
public final class SvPlayerPresenter_Factory implements Factory<SvPlayerPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SvPlayerContract.Model> modelProvider;
    private final Provider<SvPlayerContract.View> rootViewProvider;

    public SvPlayerPresenter_Factory(Provider<SvPlayerContract.Model> provider, Provider<SvPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SvPlayerPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SvPlayerPresenter provideInstance(Provider<SvPlayerContract.Model> provider, Provider<SvPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SvPlayerPresenter svPlayerPresenter = new SvPlayerPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(svPlayerPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(svPlayerPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(svPlayerPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(svPlayerPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(svPlayerPresenter, provider7.get());
        return svPlayerPresenter;
    }

    public static SvPlayerPresenter_Factory create(Provider<SvPlayerContract.Model> provider, Provider<SvPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SvPlayerPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SvPlayerPresenter newSvPlayerPresenter(SvPlayerContract.Model model, SvPlayerContract.View view) {
        return new SvPlayerPresenter(model, view);
    }
}
