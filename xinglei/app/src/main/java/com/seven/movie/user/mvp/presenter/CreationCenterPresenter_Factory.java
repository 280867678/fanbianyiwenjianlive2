package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.CreationCenterContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class CreationCenterPresenter_Factory implements Factory<CreationCenterPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CreationCenterContract.Model> modelProvider;
    private final Provider<CreationCenterContract.View> rootViewProvider;

    public CreationCenterPresenter_Factory(Provider<CreationCenterContract.Model> provider, Provider<CreationCenterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public CreationCenterPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CreationCenterPresenter provideInstance(Provider<CreationCenterContract.Model> provider, Provider<CreationCenterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        CreationCenterPresenter creationCenterPresenter = new CreationCenterPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(creationCenterPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(creationCenterPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(creationCenterPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(creationCenterPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(creationCenterPresenter, provider7.get());
        return creationCenterPresenter;
    }

    public static CreationCenterPresenter_Factory create(Provider<CreationCenterContract.Model> provider, Provider<CreationCenterContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CreationCenterPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CreationCenterPresenter newCreationCenterPresenter(CreationCenterContract.Model model, CreationCenterContract.View view) {
        return new CreationCenterPresenter(model, view);
    }
}
