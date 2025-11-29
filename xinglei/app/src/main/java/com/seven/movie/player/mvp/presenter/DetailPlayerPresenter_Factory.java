package com.seven.movie.player.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.contract.DetailPlayerContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class DetailPlayerPresenter_Factory implements Factory<DetailPlayerPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<DetailPlayerContract.Model> modelProvider;
    private final Provider<DetailPlayerContract.View> rootViewProvider;

    public DetailPlayerPresenter_Factory(Provider<DetailPlayerContract.Model> provider, Provider<DetailPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public DetailPlayerPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static DetailPlayerPresenter provideInstance(Provider<DetailPlayerContract.Model> provider, Provider<DetailPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        DetailPlayerPresenter detailPlayerPresenter = new DetailPlayerPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(detailPlayerPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(detailPlayerPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(detailPlayerPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(detailPlayerPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(detailPlayerPresenter, provider7.get());
        return detailPlayerPresenter;
    }

    public static DetailPlayerPresenter_Factory create(Provider<DetailPlayerContract.Model> provider, Provider<DetailPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new DetailPlayerPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static DetailPlayerPresenter newDetailPlayerPresenter(DetailPlayerContract.Model model, DetailPlayerContract.View view) {
        return new DetailPlayerPresenter(model, view);
    }
}
