package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class LVideoDetaiPresenter_Factory implements Factory<LVideoDetaiPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVideoDetaiContract.Model> modelProvider;
    private final Provider<LVideoDetaiContract.View> rootViewProvider;

    public LVideoDetaiPresenter_Factory(Provider<LVideoDetaiContract.Model> provider, Provider<LVideoDetaiContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LVideoDetaiPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVideoDetaiPresenter provideInstance(Provider<LVideoDetaiContract.Model> provider, Provider<LVideoDetaiContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LVideoDetaiPresenter lVideoDetaiPresenter = new LVideoDetaiPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVideoDetaiPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVideoDetaiPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVideoDetaiPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVideoDetaiPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVideoDetaiPresenter, provider7.get());
        return lVideoDetaiPresenter;
    }

    public static LVideoDetaiPresenter_Factory create(Provider<LVideoDetaiContract.Model> provider, Provider<LVideoDetaiContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVideoDetaiPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVideoDetaiPresenter newLVideoDetaiPresenter(LVideoDetaiContract.Model model, LVideoDetaiContract.View view) {
        return new LVideoDetaiPresenter(model, view);
    }
}
