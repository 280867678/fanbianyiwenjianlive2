package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityDetailContract$Model;
import com.seven.movie.community.mvp.contract.CommunityDetailContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommunityDetailPresenter_Factory implements Factory<CommunityDetailPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityDetailContract$Model> modelProvider;
    private final Provider<CommunityDetailContract$View> rootViewProvider;

    public CommunityDetailPresenter_Factory(Provider<CommunityDetailContract$Model> provider, Provider<CommunityDetailContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommunityDetailPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityDetailPresenter provideInstance(Provider<CommunityDetailContract$Model> provider, Provider<CommunityDetailContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter communityDetailPresenter = new CommunityDetailPresenter((CommunityDetailContract$Model) provider.get(), (CommunityDetailContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityDetailPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityDetailPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityDetailPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityDetailPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityDetailPresenter, (IRepositoryManager) provider7.get());
        return communityDetailPresenter;
    }

    public static CommunityDetailPresenter_Factory create(Provider<CommunityDetailContract$Model> provider, Provider<CommunityDetailContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityDetailPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityDetailPresenter newCommunityDetailPresenter(CommunityDetailContract$Model communityDetailContract$Model, CommunityDetailContract$View communityDetailContract$View) {
        return new CommunityDetailPresenter(communityDetailContract$Model, communityDetailContract$View);
    }
}
