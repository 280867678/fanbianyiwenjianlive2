package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityHomeContract$Model;
import com.seven.movie.community.mvp.contract.CommunityHomeContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommunityHomePresenter_Factory implements Factory<CommunityHomePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityHomeContract$Model> modelProvider;
    private final Provider<CommunityHomeContract$View> rootViewProvider;

    public CommunityHomePresenter_Factory(Provider<CommunityHomeContract$Model> provider, Provider<CommunityHomeContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommunityHomePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityHomePresenter provideInstance(Provider<CommunityHomeContract$Model> provider, Provider<CommunityHomeContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter communityHomePresenter = new CommunityHomePresenter((CommunityHomeContract$Model) provider.get(), (CommunityHomeContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityHomePresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityHomePresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityHomePresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityHomePresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityHomePresenter, (IRepositoryManager) provider7.get());
        return communityHomePresenter;
    }

    public static CommunityHomePresenter_Factory create(Provider<CommunityHomeContract$Model> provider, Provider<CommunityHomeContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityHomePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityHomePresenter newCommunityHomePresenter(CommunityHomeContract$Model communityHomeContract$Model, CommunityHomeContract$View communityHomeContract$View) {
        return new CommunityHomePresenter(communityHomeContract$Model, communityHomeContract$View);
    }
}
