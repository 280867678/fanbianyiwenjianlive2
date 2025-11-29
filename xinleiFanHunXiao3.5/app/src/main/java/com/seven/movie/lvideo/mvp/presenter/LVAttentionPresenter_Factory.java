package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.LVAttentionContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class LVAttentionPresenter_Factory implements Factory<LVAttentionPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<LVAttentionContract.Model> modelProvider;
    private final Provider<LVAttentionContract.View> rootViewProvider;

    public LVAttentionPresenter_Factory(Provider<LVAttentionContract.Model> provider, Provider<LVAttentionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public LVAttentionPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static LVAttentionPresenter provideInstance(Provider<LVAttentionContract.Model> provider, Provider<LVAttentionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        LVAttentionPresenter lVAttentionPresenter = new LVAttentionPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(lVAttentionPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(lVAttentionPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(lVAttentionPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(lVAttentionPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(lVAttentionPresenter, provider7.get());
        return lVAttentionPresenter;
    }

    public static LVAttentionPresenter_Factory create(Provider<LVAttentionContract.Model> provider, Provider<LVAttentionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new LVAttentionPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static LVAttentionPresenter newLVAttentionPresenter(LVAttentionContract.Model model, LVAttentionContract.View view) {
        return new LVAttentionPresenter(model, view);
    }
}
