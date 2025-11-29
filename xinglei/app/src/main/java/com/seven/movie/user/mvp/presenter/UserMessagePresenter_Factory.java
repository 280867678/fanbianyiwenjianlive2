package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.UserMessageContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class UserMessagePresenter_Factory implements Factory<UserMessagePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UserMessageContract.Model> modelProvider;
    private final Provider<UserMessageContract.View> rootViewProvider;

    public UserMessagePresenter_Factory(Provider<UserMessageContract.Model> provider, Provider<UserMessageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public UserMessagePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UserMessagePresenter provideInstance(Provider<UserMessageContract.Model> provider, Provider<UserMessageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        UserMessagePresenter userMessagePresenter = new UserMessagePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(userMessagePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(userMessagePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(userMessagePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(userMessagePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(userMessagePresenter, provider7.get());
        return userMessagePresenter;
    }

    public static UserMessagePresenter_Factory create(Provider<UserMessageContract.Model> provider, Provider<UserMessageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UserMessagePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UserMessagePresenter newUserMessagePresenter(UserMessageContract.Model model, UserMessageContract.View view) {
        return new UserMessagePresenter(model, view);
    }
}
