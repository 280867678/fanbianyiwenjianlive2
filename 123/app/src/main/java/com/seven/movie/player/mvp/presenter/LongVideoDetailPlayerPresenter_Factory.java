package com.seven.movie.player.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class LongVideoDetailPlayerPresenter_Factory implements Factory<LongVideoDetailPlayerPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LongVideoDetailPlayerContract.Model> modelProvider;
    private final Provider<LongVideoDetailPlayerContract.View> rootViewProvider;

    public LongVideoDetailPlayerPresenter_Factory(Provider<LongVideoDetailPlayerContract.Model> provider, Provider<LongVideoDetailPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LongVideoDetailPlayerPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LongVideoDetailPlayerPresenter provideInstance(Provider<LongVideoDetailPlayerContract.Model> provider, Provider<LongVideoDetailPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LongVideoDetailPlayerPresenter longVideoDetailPlayerPresenter = new LongVideoDetailPlayerPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(longVideoDetailPlayerPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(longVideoDetailPlayerPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(longVideoDetailPlayerPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(longVideoDetailPlayerPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(longVideoDetailPlayerPresenter, provider7.get());
        return longVideoDetailPlayerPresenter;
    }

    public static LongVideoDetailPlayerPresenter_Factory create(Provider<LongVideoDetailPlayerContract.Model> provider, Provider<LongVideoDetailPlayerContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LongVideoDetailPlayerPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LongVideoDetailPlayerPresenter newLongVideoDetailPlayerPresenter(LongVideoDetailPlayerContract.Model model, LongVideoDetailPlayerContract.View view) {
        return new LongVideoDetailPlayerPresenter(model, view);
    }
}
