package com.seven.movie.splash.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.splash.mvp.contract.GuideContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes4.dex */
public final class GuidePresenter_Factory implements Factory<GuidePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GuideContract.Model> modelProvider;
    private final Provider<GuideContract.View> rootViewProvider;

    public GuidePresenter_Factory(Provider<GuideContract.Model> provider, Provider<GuideContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public GuidePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GuidePresenter provideInstance(Provider<GuideContract.Model> provider, Provider<GuideContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        GuidePresenter guidePresenter = new GuidePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(guidePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(guidePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(guidePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(guidePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(guidePresenter, provider7.get());
        GuidePresenter_MembersInjector.injectMErrorHandler(guidePresenter, provider3.get());
        GuidePresenter_MembersInjector.injectMApplication(guidePresenter, provider4.get());
        GuidePresenter_MembersInjector.injectMImageLoader(guidePresenter, provider5.get());
        GuidePresenter_MembersInjector.injectMAppManager(guidePresenter, provider6.get());
        return guidePresenter;
    }

    public static GuidePresenter_Factory create(Provider<GuideContract.Model> provider, Provider<GuideContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GuidePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GuidePresenter newGuidePresenter(GuideContract.Model model, GuideContract.View view) {
        return new GuidePresenter(model, view);
    }
}
