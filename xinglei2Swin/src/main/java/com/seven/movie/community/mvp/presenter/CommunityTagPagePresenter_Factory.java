package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityTagPageContract$Model;
import com.seven.movie.community.mvp.contract.CommunityTagPageContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommunityTagPagePresenter_Factory implements Factory<CommunityTagPagePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityTagPageContract$Model> modelProvider;
    private final Provider<CommunityTagPageContract$View> rootViewProvider;

    public CommunityTagPagePresenter_Factory(Provider<CommunityTagPageContract$Model> provider, Provider<CommunityTagPageContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommunityTagPagePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityTagPagePresenter provideInstance(Provider<CommunityTagPageContract$Model> provider, Provider<CommunityTagPageContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter communityTagPagePresenter = new CommunityTagPagePresenter((CommunityTagPageContract$Model) provider.get(), (CommunityTagPageContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityTagPagePresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityTagPagePresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityTagPagePresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityTagPagePresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityTagPagePresenter, (IRepositoryManager) provider7.get());
        return communityTagPagePresenter;
    }

    public static CommunityTagPagePresenter_Factory create(Provider<CommunityTagPageContract$Model> provider, Provider<CommunityTagPageContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityTagPagePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityTagPagePresenter newCommunityTagPagePresenter(CommunityTagPageContract$Model communityTagPageContract$Model, CommunityTagPageContract$View communityTagPageContract$View) {
        return new CommunityTagPagePresenter(communityTagPageContract$Model, communityTagPageContract$View);
    }
}
