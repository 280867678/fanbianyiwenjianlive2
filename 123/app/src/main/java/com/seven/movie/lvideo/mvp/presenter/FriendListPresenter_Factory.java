package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.FriendListContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class FriendListPresenter_Factory implements Factory<FriendListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<FriendListContract.Model> modelProvider;
    private final Provider<FriendListContract.View> rootViewProvider;

    public FriendListPresenter_Factory(Provider<FriendListContract.Model> provider, Provider<FriendListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public FriendListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static FriendListPresenter provideInstance(Provider<FriendListContract.Model> provider, Provider<FriendListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        FriendListPresenter friendListPresenter = new FriendListPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(friendListPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(friendListPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(friendListPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(friendListPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(friendListPresenter, provider7.get());
        return friendListPresenter;
    }

    public static FriendListPresenter_Factory create(Provider<FriendListContract.Model> provider, Provider<FriendListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new FriendListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FriendListPresenter newFriendListPresenter(FriendListContract.Model model, FriendListContract.View view) {
        return new FriendListPresenter(model, view);
    }
}
