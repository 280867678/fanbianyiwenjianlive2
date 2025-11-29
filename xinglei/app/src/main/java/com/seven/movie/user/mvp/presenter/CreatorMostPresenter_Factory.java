package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.CreatorMostContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class CreatorMostPresenter_Factory implements Factory<CreatorMostPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CreatorMostContract.Model> modelProvider;
    private final Provider<CreatorMostContract.View> rootViewProvider;

    public CreatorMostPresenter_Factory(Provider<CreatorMostContract.Model> provider, Provider<CreatorMostContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public CreatorMostPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CreatorMostPresenter provideInstance(Provider<CreatorMostContract.Model> provider, Provider<CreatorMostContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        CreatorMostPresenter creatorMostPresenter = new CreatorMostPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(creatorMostPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(creatorMostPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(creatorMostPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(creatorMostPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(creatorMostPresenter, provider7.get());
        return creatorMostPresenter;
    }

    public static CreatorMostPresenter_Factory create(Provider<CreatorMostContract.Model> provider, Provider<CreatorMostContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CreatorMostPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CreatorMostPresenter newCreatorMostPresenter(CreatorMostContract.Model model, CreatorMostContract.View view) {
        return new CreatorMostPresenter(model, view);
    }
}
