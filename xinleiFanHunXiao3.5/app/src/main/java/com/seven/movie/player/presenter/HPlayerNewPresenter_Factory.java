package com.seven.movie.player.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.contract.HPlayerContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class HPlayerNewPresenter_Factory implements Factory<HPlayerNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<HPlayerContract.Model> modelProvider;
    private final Provider<HPlayerContract.View> rootViewProvider;

    public HPlayerNewPresenter_Factory(Provider<HPlayerContract.Model> provider, Provider<HPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public HPlayerNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static HPlayerNewPresenter provideInstance(Provider<HPlayerContract.Model> provider, Provider<HPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HPlayerNewPresenter hPlayerNewPresenter = new HPlayerNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(hPlayerNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(hPlayerNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(hPlayerNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(hPlayerNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(hPlayerNewPresenter, provider7.get());
        return hPlayerNewPresenter;
    }

    public static HPlayerNewPresenter_Factory create(Provider<HPlayerContract.Model> provider, Provider<HPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new HPlayerNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static HPlayerNewPresenter newHPlayerNewPresenter(HPlayerContract.Model model, HPlayerContract.View view) {
        return new HPlayerNewPresenter(model, view);
    }
}
