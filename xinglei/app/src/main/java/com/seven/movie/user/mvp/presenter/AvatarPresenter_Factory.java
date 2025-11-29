package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.AvatarContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class AvatarPresenter_Factory implements Factory<AvatarPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<AvatarContract.Model> modelProvider;
    private final Provider<AvatarContract.View> rootViewProvider;

    public AvatarPresenter_Factory(Provider<AvatarContract.Model> provider, Provider<AvatarContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public AvatarPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static AvatarPresenter provideInstance(Provider<AvatarContract.Model> provider, Provider<AvatarContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        AvatarPresenter avatarPresenter = new AvatarPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(avatarPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(avatarPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(avatarPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(avatarPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(avatarPresenter, provider7.get());
        return avatarPresenter;
    }

    public static AvatarPresenter_Factory create(Provider<AvatarContract.Model> provider, Provider<AvatarContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new AvatarPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static AvatarPresenter newAvatarPresenter(AvatarContract.Model model, AvatarContract.View view) {
        return new AvatarPresenter(model, view);
    }
}
