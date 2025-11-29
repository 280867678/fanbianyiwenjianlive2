package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.ShareAccessPrivilegeContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class ShareAccessPrivilegePresenter_Factory implements Factory<ShareAccessPrivilegePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ShareAccessPrivilegeContract.Model> modelProvider;
    private final Provider<ShareAccessPrivilegeContract.View> rootViewProvider;

    public ShareAccessPrivilegePresenter_Factory(Provider<ShareAccessPrivilegeContract.Model> provider, Provider<ShareAccessPrivilegeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ShareAccessPrivilegePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ShareAccessPrivilegePresenter provideInstance(Provider<ShareAccessPrivilegeContract.Model> provider, Provider<ShareAccessPrivilegeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ShareAccessPrivilegePresenter shareAccessPrivilegePresenter = new ShareAccessPrivilegePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(shareAccessPrivilegePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(shareAccessPrivilegePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(shareAccessPrivilegePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(shareAccessPrivilegePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(shareAccessPrivilegePresenter, provider7.get());
        return shareAccessPrivilegePresenter;
    }

    public static ShareAccessPrivilegePresenter_Factory create(Provider<ShareAccessPrivilegeContract.Model> provider, Provider<ShareAccessPrivilegeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ShareAccessPrivilegePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ShareAccessPrivilegePresenter newShareAccessPrivilegePresenter(ShareAccessPrivilegeContract.Model model, ShareAccessPrivilegeContract.View view) {
        return new ShareAccessPrivilegePresenter(model, view);
    }
}
