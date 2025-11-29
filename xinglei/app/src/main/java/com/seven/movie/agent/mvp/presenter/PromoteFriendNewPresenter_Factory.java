package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.PromoteFriendNewContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class PromoteFriendNewPresenter_Factory implements Factory<PromoteFriendNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PromoteFriendNewContract.Model> modelProvider;
    private final Provider<PromoteFriendNewContract.View> rootViewProvider;

    public PromoteFriendNewPresenter_Factory(Provider<PromoteFriendNewContract.Model> provider, Provider<PromoteFriendNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PromoteFriendNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PromoteFriendNewPresenter provideInstance(Provider<PromoteFriendNewContract.Model> provider, Provider<PromoteFriendNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PromoteFriendNewPresenter promoteFriendNewPresenter = new PromoteFriendNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(promoteFriendNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(promoteFriendNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(promoteFriendNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(promoteFriendNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(promoteFriendNewPresenter, provider7.get());
        return promoteFriendNewPresenter;
    }

    public static PromoteFriendNewPresenter_Factory create(Provider<PromoteFriendNewContract.Model> provider, Provider<PromoteFriendNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PromoteFriendNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PromoteFriendNewPresenter newPromoteFriendNewPresenter(PromoteFriendNewContract.Model model, PromoteFriendNewContract.View view) {
        return new PromoteFriendNewPresenter(model, view);
    }
}
