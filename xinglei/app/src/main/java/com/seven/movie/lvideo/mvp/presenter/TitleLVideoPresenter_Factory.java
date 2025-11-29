package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class TitleLVideoPresenter_Factory implements Factory<TitleLVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<TitleLVideoContract.Model> modelProvider;
    private final Provider<TitleLVideoContract.View> rootViewProvider;

    public TitleLVideoPresenter_Factory(Provider<TitleLVideoContract.Model> provider, Provider<TitleLVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public TitleLVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static TitleLVideoPresenter provideInstance(Provider<TitleLVideoContract.Model> provider, Provider<TitleLVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        TitleLVideoPresenter titleLVideoPresenter = new TitleLVideoPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(titleLVideoPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(titleLVideoPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(titleLVideoPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(titleLVideoPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(titleLVideoPresenter, provider7.get());
        return titleLVideoPresenter;
    }

    public static TitleLVideoPresenter_Factory create(Provider<TitleLVideoContract.Model> provider, Provider<TitleLVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new TitleLVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static TitleLVideoPresenter newTitleLVideoPresenter(TitleLVideoContract.Model model, TitleLVideoContract.View view) {
        return new TitleLVideoPresenter(model, view);
    }
}
