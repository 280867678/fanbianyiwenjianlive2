package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract$Model;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommunityApplyMovieEditItemPresenter_Factory implements Factory<CommunityApplyMovieEditItemPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityApplyMovieEditItemContract$Model> modelProvider;
    private final Provider<CommunityApplyMovieEditItemContract$View> rootViewProvider;

    public CommunityApplyMovieEditItemPresenter_Factory(Provider<CommunityApplyMovieEditItemContract$Model> provider, Provider<CommunityApplyMovieEditItemContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommunityApplyMovieEditItemPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityApplyMovieEditItemPresenter provideInstance(Provider<CommunityApplyMovieEditItemContract$Model> provider, Provider<CommunityApplyMovieEditItemContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter communityApplyMovieEditItemPresenter = new CommunityApplyMovieEditItemPresenter((CommunityApplyMovieEditItemContract$Model) provider.get(), (CommunityApplyMovieEditItemContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityApplyMovieEditItemPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityApplyMovieEditItemPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityApplyMovieEditItemPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityApplyMovieEditItemPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityApplyMovieEditItemPresenter, (IRepositoryManager) provider7.get());
        return communityApplyMovieEditItemPresenter;
    }

    public static CommunityApplyMovieEditItemPresenter_Factory create(Provider<CommunityApplyMovieEditItemContract$Model> provider, Provider<CommunityApplyMovieEditItemContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityApplyMovieEditItemPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityApplyMovieEditItemPresenter newCommunityApplyMovieEditItemPresenter(CommunityApplyMovieEditItemContract$Model communityApplyMovieEditItemContract$Model, CommunityApplyMovieEditItemContract$View communityApplyMovieEditItemContract$View) {
        return new CommunityApplyMovieEditItemPresenter(communityApplyMovieEditItemContract$Model, communityApplyMovieEditItemContract$View);
    }
}
