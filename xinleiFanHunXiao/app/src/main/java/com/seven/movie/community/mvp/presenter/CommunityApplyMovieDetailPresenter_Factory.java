package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes11.dex */
public final class CommunityApplyMovieDetailPresenter_Factory implements Factory<CommunityApplyMovieDetailPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityApplyMovieDetailContract.Model> modelProvider;
    private final Provider<CommunityApplyMovieDetailContract.View> rootViewProvider;

    public CommunityApplyMovieDetailPresenter_Factory(Provider<CommunityApplyMovieDetailContract.Model> provider, Provider<CommunityApplyMovieDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieDetailPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityApplyMovieDetailPresenter provideInstance(Provider<CommunityApplyMovieDetailContract.Model> provider, Provider<CommunityApplyMovieDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = new CommunityApplyMovieDetailPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityApplyMovieDetailPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityApplyMovieDetailPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityApplyMovieDetailPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityApplyMovieDetailPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityApplyMovieDetailPresenter, provider7.get());
        return communityApplyMovieDetailPresenter;
    }

    public static CommunityApplyMovieDetailPresenter_Factory create(Provider<CommunityApplyMovieDetailContract.Model> provider, Provider<CommunityApplyMovieDetailContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityApplyMovieDetailPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityApplyMovieDetailPresenter newCommunityApplyMovieDetailPresenter(CommunityApplyMovieDetailContract.Model model, CommunityApplyMovieDetailContract.View view) {
        return new CommunityApplyMovieDetailPresenter(model, view);
    }
}
