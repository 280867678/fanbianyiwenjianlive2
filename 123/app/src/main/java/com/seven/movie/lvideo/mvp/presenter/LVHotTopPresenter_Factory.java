package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVHotTopContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class LVHotTopPresenter_Factory implements Factory<LVHotTopPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVHotTopContract.Model> modelProvider;
    private final Provider<LVHotTopContract.View> rootViewProvider;

    public LVHotTopPresenter_Factory(Provider<LVHotTopContract.Model> provider, Provider<LVHotTopContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LVHotTopPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVHotTopPresenter provideInstance(Provider<LVHotTopContract.Model> provider, Provider<LVHotTopContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LVHotTopPresenter lVHotTopPresenter = new LVHotTopPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVHotTopPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVHotTopPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVHotTopPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVHotTopPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVHotTopPresenter, provider7.get());
        return lVHotTopPresenter;
    }

    public static LVHotTopPresenter_Factory create(Provider<LVHotTopContract.Model> provider, Provider<LVHotTopContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVHotTopPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVHotTopPresenter newLVHotTopPresenter(LVHotTopContract.Model model, LVHotTopContract.View view) {
        return new LVHotTopPresenter(model, view);
    }
}
