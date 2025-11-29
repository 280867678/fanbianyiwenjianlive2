package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class UpLongVideoPresenter_Factory implements Factory<UpLongVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UpLongVideoContract.Model> modelProvider;
    private final Provider<UpLongVideoContract.View> rootViewProvider;

    public UpLongVideoPresenter_Factory(Provider<UpLongVideoContract.Model> provider, Provider<UpLongVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public UpLongVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UpLongVideoPresenter provideInstance(Provider<UpLongVideoContract.Model> provider, Provider<UpLongVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        UpLongVideoPresenter upLongVideoPresenter = new UpLongVideoPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(upLongVideoPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(upLongVideoPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(upLongVideoPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(upLongVideoPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(upLongVideoPresenter, provider7.get());
        return upLongVideoPresenter;
    }

    public static UpLongVideoPresenter_Factory create(Provider<UpLongVideoContract.Model> provider, Provider<UpLongVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UpLongVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UpLongVideoPresenter newUpLongVideoPresenter(UpLongVideoContract.Model model, UpLongVideoContract.View view) {
        return new UpLongVideoPresenter(model, view);
    }
}
