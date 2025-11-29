package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityPreviewContract$Model;
import com.seven.movie.community.mvp.contract.CommunityPreviewContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommunityPreviewPresenter_Factory implements Factory<CommunityPreviewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityPreviewContract$Model> modelProvider;
    private final Provider<CommunityPreviewContract$View> rootViewProvider;

    public CommunityPreviewPresenter_Factory(Provider<CommunityPreviewContract$Model> provider, Provider<CommunityPreviewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommunityPreviewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityPreviewPresenter provideInstance(Provider<CommunityPreviewContract$Model> provider, Provider<CommunityPreviewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter communityPreviewPresenter = new CommunityPreviewPresenter((CommunityPreviewContract$Model) provider.get(), (CommunityPreviewContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityPreviewPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityPreviewPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityPreviewPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityPreviewPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityPreviewPresenter, (IRepositoryManager) provider7.get());
        return communityPreviewPresenter;
    }

    public static CommunityPreviewPresenter_Factory create(Provider<CommunityPreviewContract$Model> provider, Provider<CommunityPreviewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityPreviewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityPreviewPresenter newCommunityPreviewPresenter(CommunityPreviewContract$Model communityPreviewContract$Model, CommunityPreviewContract$View communityPreviewContract$View) {
        return new CommunityPreviewPresenter(communityPreviewContract$Model, communityPreviewContract$View);
    }
}
