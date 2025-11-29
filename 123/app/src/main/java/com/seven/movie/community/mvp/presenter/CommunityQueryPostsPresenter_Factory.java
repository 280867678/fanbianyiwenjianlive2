package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityQueryPostsContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes11.dex */
public final class CommunityQueryPostsPresenter_Factory implements Factory<CommunityQueryPostsPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityQueryPostsContract.Model> modelProvider;
    private final Provider<CommunityQueryPostsContract.View> rootViewProvider;

    public CommunityQueryPostsPresenter_Factory(Provider<CommunityQueryPostsContract.Model> provider, Provider<CommunityQueryPostsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public CommunityQueryPostsPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityQueryPostsPresenter provideInstance(Provider<CommunityQueryPostsContract.Model> provider, Provider<CommunityQueryPostsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        CommunityQueryPostsPresenter communityQueryPostsPresenter = new CommunityQueryPostsPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityQueryPostsPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityQueryPostsPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityQueryPostsPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityQueryPostsPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityQueryPostsPresenter, provider7.get());
        return communityQueryPostsPresenter;
    }

    public static CommunityQueryPostsPresenter_Factory create(Provider<CommunityQueryPostsContract.Model> provider, Provider<CommunityQueryPostsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityQueryPostsPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityQueryPostsPresenter newCommunityQueryPostsPresenter(CommunityQueryPostsContract.Model model, CommunityQueryPostsContract.View view) {
        return new CommunityQueryPostsPresenter(model, view);
    }
}
