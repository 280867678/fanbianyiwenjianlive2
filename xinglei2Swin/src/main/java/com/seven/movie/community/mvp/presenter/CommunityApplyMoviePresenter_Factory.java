package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract$Model;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommunityApplyMoviePresenter_Factory implements Factory<CommunityApplyMoviePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityApplyMovieContract$Model> modelProvider;
    private final Provider<CommunityApplyMovieContract$View> rootViewProvider;

    public CommunityApplyMoviePresenter_Factory(Provider<CommunityApplyMovieContract$Model> provider, Provider<CommunityApplyMovieContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommunityApplyMoviePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityApplyMoviePresenter provideInstance(Provider<CommunityApplyMovieContract$Model> provider, Provider<CommunityApplyMovieContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter communityApplyMoviePresenter = new CommunityApplyMoviePresenter((CommunityApplyMovieContract$Model) provider.get(), (CommunityApplyMovieContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityApplyMoviePresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityApplyMoviePresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityApplyMoviePresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityApplyMoviePresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityApplyMoviePresenter, (IRepositoryManager) provider7.get());
        return communityApplyMoviePresenter;
    }

    public static CommunityApplyMoviePresenter_Factory create(Provider<CommunityApplyMovieContract$Model> provider, Provider<CommunityApplyMovieContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityApplyMoviePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityApplyMoviePresenter newCommunityApplyMoviePresenter(CommunityApplyMovieContract$Model communityApplyMovieContract$Model, CommunityApplyMovieContract$View communityApplyMovieContract$View) {
        return new CommunityApplyMoviePresenter(communityApplyMovieContract$Model, communityApplyMovieContract$View);
    }
}
