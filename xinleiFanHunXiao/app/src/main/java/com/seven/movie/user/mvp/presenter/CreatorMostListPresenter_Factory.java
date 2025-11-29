package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.CreatorMostListContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class CreatorMostListPresenter_Factory implements Factory<CreatorMostListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CreatorMostListContract.Model> modelProvider;
    private final Provider<CreatorMostListContract.View> rootViewProvider;

    public CreatorMostListPresenter_Factory(Provider<CreatorMostListContract.Model> provider, Provider<CreatorMostListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public CreatorMostListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CreatorMostListPresenter provideInstance(Provider<CreatorMostListContract.Model> provider, Provider<CreatorMostListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        CreatorMostListPresenter creatorMostListPresenter = new CreatorMostListPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(creatorMostListPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(creatorMostListPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(creatorMostListPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(creatorMostListPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(creatorMostListPresenter, provider7.get());
        return creatorMostListPresenter;
    }

    public static CreatorMostListPresenter_Factory create(Provider<CreatorMostListContract.Model> provider, Provider<CreatorMostListContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CreatorMostListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CreatorMostListPresenter newCreatorMostListPresenter(CreatorMostListContract.Model model, CreatorMostListContract.View view) {
        return new CreatorMostListPresenter(model, view);
    }
}
