package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.CreationCenterNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class CreationCenterNewPresenter_Factory implements Factory<CreationCenterNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CreationCenterNewContract.Model> modelProvider;
    private final Provider<CreationCenterNewContract.View> rootViewProvider;

    public CreationCenterNewPresenter_Factory(Provider<CreationCenterNewContract.Model> provider, Provider<CreationCenterNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public CreationCenterNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CreationCenterNewPresenter provideInstance(Provider<CreationCenterNewContract.Model> provider, Provider<CreationCenterNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        CreationCenterNewPresenter creationCenterNewPresenter = new CreationCenterNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(creationCenterNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(creationCenterNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(creationCenterNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(creationCenterNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(creationCenterNewPresenter, provider7.get());
        return creationCenterNewPresenter;
    }

    public static CreationCenterNewPresenter_Factory create(Provider<CreationCenterNewContract.Model> provider, Provider<CreationCenterNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CreationCenterNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CreationCenterNewPresenter newCreationCenterNewPresenter(CreationCenterNewContract.Model model, CreationCenterNewContract.View view) {
        return new CreationCenterNewPresenter(model, view);
    }
}
