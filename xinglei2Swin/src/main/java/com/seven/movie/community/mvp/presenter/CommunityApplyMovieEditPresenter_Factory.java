package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract$Model;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommunityApplyMovieEditPresenter_Factory implements Factory<CommunityApplyMovieEditPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityApplyMovieEditContract$Model> modelProvider;
    private final Provider<CommunityApplyMovieEditContract$View> rootViewProvider;

    public CommunityApplyMovieEditPresenter_Factory(Provider<CommunityApplyMovieEditContract$Model> provider, Provider<CommunityApplyMovieEditContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommunityApplyMovieEditPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityApplyMovieEditPresenter provideInstance(Provider<CommunityApplyMovieEditContract$Model> provider, Provider<CommunityApplyMovieEditContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter communityApplyMovieEditPresenter = new CommunityApplyMovieEditPresenter((CommunityApplyMovieEditContract$Model) provider.get(), (CommunityApplyMovieEditContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityApplyMovieEditPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityApplyMovieEditPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityApplyMovieEditPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityApplyMovieEditPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityApplyMovieEditPresenter, (IRepositoryManager) provider7.get());
        return communityApplyMovieEditPresenter;
    }

    public static CommunityApplyMovieEditPresenter_Factory create(Provider<CommunityApplyMovieEditContract$Model> provider, Provider<CommunityApplyMovieEditContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityApplyMovieEditPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityApplyMovieEditPresenter newCommunityApplyMovieEditPresenter(CommunityApplyMovieEditContract$Model communityApplyMovieEditContract$Model, CommunityApplyMovieEditContract$View communityApplyMovieEditContract$View) {
        return new CommunityApplyMovieEditPresenter(communityApplyMovieEditContract$Model, communityApplyMovieEditContract$View);
    }
}
