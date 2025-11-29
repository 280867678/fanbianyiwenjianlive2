package com.seven.movie.player.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.contract.HPlayerContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class HPlayerPresenter_Factory implements Factory<HPlayerPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<HPlayerContract.Model> modelProvider;
    private final Provider<HPlayerContract.View> rootViewProvider;

    public HPlayerPresenter_Factory(Provider<HPlayerContract.Model> provider, Provider<HPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public HPlayerPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static HPlayerPresenter provideInstance(Provider<HPlayerContract.Model> provider, Provider<HPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HPlayerPresenter hPlayerPresenter = new HPlayerPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(hPlayerPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(hPlayerPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(hPlayerPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(hPlayerPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(hPlayerPresenter, provider7.get());
        return hPlayerPresenter;
    }

    public static HPlayerPresenter_Factory create(Provider<HPlayerContract.Model> provider, Provider<HPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new HPlayerPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static HPlayerPresenter newHPlayerPresenter(HPlayerContract.Model model, HPlayerContract.View view) {
        return new HPlayerPresenter(model, view);
    }
}
