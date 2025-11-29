package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class LVideoInfoPresenter_Factory implements Factory<LVideoInfoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVideoInfoContract.Model> modelProvider;
    private final Provider<LVideoInfoContract.View> rootViewProvider;

    public LVideoInfoPresenter_Factory(Provider<LVideoInfoContract.Model> provider, Provider<LVideoInfoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LVideoInfoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVideoInfoPresenter provideInstance(Provider<LVideoInfoContract.Model> provider, Provider<LVideoInfoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LVideoInfoPresenter lVideoInfoPresenter = new LVideoInfoPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVideoInfoPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVideoInfoPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVideoInfoPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVideoInfoPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVideoInfoPresenter, provider7.get());
        return lVideoInfoPresenter;
    }

    public static LVideoInfoPresenter_Factory create(Provider<LVideoInfoContract.Model> provider, Provider<LVideoInfoContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVideoInfoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVideoInfoPresenter newLVideoInfoPresenter(LVideoInfoContract.Model model, LVideoInfoContract.View view) {
        return new LVideoInfoPresenter(model, view);
    }
}
