package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityContract$Model;
import com.seven.movie.community.mvp.contract.CommunityContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommunityPresenter_Factory implements Factory<CommunityPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityContract$Model> modelProvider;
    private final Provider<CommunityContract$View> rootViewProvider;

    public CommunityPresenter_Factory(Provider<CommunityContract$Model> provider, Provider<CommunityContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommunityPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityPresenter provideInstance(Provider<CommunityContract$Model> provider, Provider<CommunityContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter communityPresenter = new CommunityPresenter((CommunityContract$Model) provider.get(), (CommunityContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityPresenter, (IRepositoryManager) provider7.get());
        return communityPresenter;
    }

    public static CommunityPresenter_Factory create(Provider<CommunityContract$Model> provider, Provider<CommunityContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityPresenter newCommunityPresenter(CommunityContract$Model communityContract$Model, CommunityContract$View communityContract$View) {
        return new CommunityPresenter(communityContract$Model, communityContract$View);
    }
}
