package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LongVideoContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class LongVideoPresenter_Factory implements Factory<LongVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LongVideoContract.Model> modelProvider;
    private final Provider<LongVideoContract.View> rootViewProvider;

    public LongVideoPresenter_Factory(Provider<LongVideoContract.Model> provider, Provider<LongVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LongVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LongVideoPresenter provideInstance(Provider<LongVideoContract.Model> provider, Provider<LongVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LongVideoPresenter longVideoPresenter = new LongVideoPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(longVideoPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(longVideoPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(longVideoPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(longVideoPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(longVideoPresenter, provider7.get());
        return longVideoPresenter;
    }

    public static LongVideoPresenter_Factory create(Provider<LongVideoContract.Model> provider, Provider<LongVideoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LongVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LongVideoPresenter newLongVideoPresenter(LongVideoContract.Model model, LongVideoContract.View view) {
        return new LongVideoPresenter(model, view);
    }
}
