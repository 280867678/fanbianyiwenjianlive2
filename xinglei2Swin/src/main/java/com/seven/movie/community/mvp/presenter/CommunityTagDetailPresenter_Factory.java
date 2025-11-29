package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityTagDetailContract$Model;
import com.seven.movie.community.mvp.contract.CommunityTagDetailContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommunityTagDetailPresenter_Factory implements Factory<CommunityTagDetailPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityTagDetailContract$Model> modelProvider;
    private final Provider<CommunityTagDetailContract$View> rootViewProvider;

    public CommunityTagDetailPresenter_Factory(Provider<CommunityTagDetailContract$Model> provider, Provider<CommunityTagDetailContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommunityTagDetailPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityTagDetailPresenter provideInstance(Provider<CommunityTagDetailContract$Model> provider, Provider<CommunityTagDetailContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter communityTagDetailPresenter = new CommunityTagDetailPresenter((CommunityTagDetailContract$Model) provider.get(), (CommunityTagDetailContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityTagDetailPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityTagDetailPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityTagDetailPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityTagDetailPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityTagDetailPresenter, (IRepositoryManager) provider7.get());
        return communityTagDetailPresenter;
    }

    public static CommunityTagDetailPresenter_Factory create(Provider<CommunityTagDetailContract$Model> provider, Provider<CommunityTagDetailContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityTagDetailPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityTagDetailPresenter newCommunityTagDetailPresenter(CommunityTagDetailContract$Model communityTagDetailContract$Model, CommunityTagDetailContract$View communityTagDetailContract$View) {
        return new CommunityTagDetailPresenter(communityTagDetailContract$Model, communityTagDetailContract$View);
    }
}
