package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityPageContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes11.dex */
public final class CommunityPagePresenter_Factory implements Factory<CommunityPagePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityPageContract.Model> modelProvider;
    private final Provider<CommunityPageContract.View> rootViewProvider;

    public CommunityPagePresenter_Factory(Provider<CommunityPageContract.Model> provider, Provider<CommunityPageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public CommunityPagePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityPagePresenter provideInstance(Provider<CommunityPageContract.Model> provider, Provider<CommunityPageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        CommunityPagePresenter communityPagePresenter = new CommunityPagePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityPagePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityPagePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityPagePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityPagePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityPagePresenter, provider7.get());
        return communityPagePresenter;
    }

    public static CommunityPagePresenter_Factory create(Provider<CommunityPageContract.Model> provider, Provider<CommunityPageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityPagePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityPagePresenter newCommunityPagePresenter(CommunityPageContract.Model model, CommunityPageContract.View view) {
        return new CommunityPagePresenter(model, view);
    }
}
