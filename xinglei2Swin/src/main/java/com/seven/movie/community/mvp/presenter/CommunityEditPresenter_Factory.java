package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityEditContract$Model;
import com.seven.movie.community.mvp.contract.CommunityEditContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommunityEditPresenter_Factory implements Factory<CommunityEditPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityEditContract$Model> modelProvider;
    private final Provider<CommunityEditContract$View> rootViewProvider;

    public CommunityEditPresenter_Factory(Provider<CommunityEditContract$Model> provider, Provider<CommunityEditContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommunityEditPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityEditPresenter provideInstance(Provider<CommunityEditContract$Model> provider, Provider<CommunityEditContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter communityEditPresenter = new CommunityEditPresenter((CommunityEditContract$Model) provider.get(), (CommunityEditContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityEditPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityEditPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityEditPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityEditPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityEditPresenter, (IRepositoryManager) provider7.get());
        return communityEditPresenter;
    }

    public static CommunityEditPresenter_Factory create(Provider<CommunityEditContract$Model> provider, Provider<CommunityEditContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityEditPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityEditPresenter newCommunityEditPresenter(CommunityEditContract$Model communityEditContract$Model, CommunityEditContract$View communityEditContract$View) {
        return new CommunityEditPresenter(communityEditContract$Model, communityEditContract$View);
    }
}
