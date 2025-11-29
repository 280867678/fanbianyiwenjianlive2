package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityEditListContract$Model;
import com.seven.movie.community.mvp.contract.CommunityEditListContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommunityEditListPresenter_Factory implements Factory<CommunityEditListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityEditListContract$Model> modelProvider;
    private final Provider<CommunityEditListContract$View> rootViewProvider;

    public CommunityEditListPresenter_Factory(Provider<CommunityEditListContract$Model> provider, Provider<CommunityEditListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommunityEditListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityEditListPresenter provideInstance(Provider<CommunityEditListContract$Model> provider, Provider<CommunityEditListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter communityEditListPresenter = new CommunityEditListPresenter((CommunityEditListContract$Model) provider.get(), (CommunityEditListContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityEditListPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityEditListPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityEditListPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityEditListPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityEditListPresenter, (IRepositoryManager) provider7.get());
        return communityEditListPresenter;
    }

    public static CommunityEditListPresenter_Factory create(Provider<CommunityEditListContract$Model> provider, Provider<CommunityEditListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityEditListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityEditListPresenter newCommunityEditListPresenter(CommunityEditListContract$Model communityEditListContract$Model, CommunityEditListContract$View communityEditListContract$View) {
        return new CommunityEditListPresenter(communityEditListContract$Model, communityEditListContract$View);
    }
}
