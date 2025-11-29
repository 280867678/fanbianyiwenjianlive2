package com.seven.movie.player.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.contract.BasePlayerContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class BasePlayerPresenter_Factory implements Factory<BasePlayerPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<BasePlayerContract.Model> modelProvider;
    private final Provider<BasePlayerContract.View> rootViewProvider;

    public BasePlayerPresenter_Factory(Provider<BasePlayerContract.Model> provider, Provider<BasePlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public BasePlayerPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static BasePlayerPresenter provideInstance(Provider<BasePlayerContract.Model> provider, Provider<BasePlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        BasePlayerPresenter basePlayerPresenter = new BasePlayerPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(basePlayerPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(basePlayerPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(basePlayerPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(basePlayerPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(basePlayerPresenter, provider7.get());
        return basePlayerPresenter;
    }

    public static BasePlayerPresenter_Factory create(Provider<BasePlayerContract.Model> provider, Provider<BasePlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new BasePlayerPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static BasePlayerPresenter newBasePlayerPresenter(BasePlayerContract.Model model, BasePlayerContract.View view) {
        return new BasePlayerPresenter(model, view);
    }
}
