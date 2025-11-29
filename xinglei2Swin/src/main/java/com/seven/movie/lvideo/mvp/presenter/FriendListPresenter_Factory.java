package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.FriendListContract$Model;
import com.seven.movie.lvideo.mvp.contract.FriendListContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class FriendListPresenter_Factory implements Factory<FriendListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<FriendListContract$Model> modelProvider;
    private final Provider<FriendListContract$View> rootViewProvider;

    public FriendListPresenter_Factory(Provider<FriendListContract$Model> provider, Provider<FriendListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public FriendListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static FriendListPresenter provideInstance(Provider<FriendListContract$Model> provider, Provider<FriendListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter friendListPresenter = new FriendListPresenter((FriendListContract$Model) provider.get(), (FriendListContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(friendListPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(friendListPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(friendListPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(friendListPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(friendListPresenter, (IRepositoryManager) provider7.get());
        return friendListPresenter;
    }

    public static FriendListPresenter_Factory create(Provider<FriendListContract$Model> provider, Provider<FriendListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new FriendListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FriendListPresenter newFriendListPresenter(FriendListContract$Model friendListContract$Model, FriendListContract$View friendListContract$View) {
        return new FriendListPresenter(friendListContract$Model, friendListContract$View);
    }
}
