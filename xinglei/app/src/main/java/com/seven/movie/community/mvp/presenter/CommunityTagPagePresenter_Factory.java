package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.CommunityTagPageContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes11.dex */
public final class CommunityTagPagePresenter_Factory implements Factory<CommunityTagPagePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommunityTagPageContract.Model> modelProvider;
    private final Provider<CommunityTagPageContract.View> rootViewProvider;

    public CommunityTagPagePresenter_Factory(Provider<CommunityTagPageContract.Model> provider, Provider<CommunityTagPageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public CommunityTagPagePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommunityTagPagePresenter provideInstance(Provider<CommunityTagPageContract.Model> provider, Provider<CommunityTagPageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        CommunityTagPagePresenter communityTagPagePresenter = new CommunityTagPagePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(communityTagPagePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(communityTagPagePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(communityTagPagePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(communityTagPagePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(communityTagPagePresenter, provider7.get());
        return communityTagPagePresenter;
    }

    public static CommunityTagPagePresenter_Factory create(Provider<CommunityTagPageContract.Model> provider, Provider<CommunityTagPageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommunityTagPagePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommunityTagPagePresenter newCommunityTagPagePresenter(CommunityTagPageContract.Model model, CommunityTagPageContract.View view) {
        return new CommunityTagPagePresenter(model, view);
    }
}
