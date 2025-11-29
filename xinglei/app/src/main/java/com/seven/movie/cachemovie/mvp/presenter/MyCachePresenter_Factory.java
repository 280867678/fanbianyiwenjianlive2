package com.seven.movie.cachemovie.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.cachemovie.mvp.contract.MyCacheContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class MyCachePresenter_Factory implements Factory<MyCachePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyCacheContract.Model> modelProvider;
    private final Provider<MyCacheContract.View> rootViewProvider;

    public MyCachePresenter_Factory(Provider<MyCacheContract.Model> provider, Provider<MyCacheContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MyCachePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyCachePresenter provideInstance(Provider<MyCacheContract.Model> provider, Provider<MyCacheContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MyCachePresenter myCachePresenter = new MyCachePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myCachePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myCachePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myCachePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myCachePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myCachePresenter, provider7.get());
        return myCachePresenter;
    }

    public static MyCachePresenter_Factory create(Provider<MyCacheContract.Model> provider, Provider<MyCacheContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyCachePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyCachePresenter newMyCachePresenter(MyCacheContract.Model model, MyCacheContract.View view) {
        return new MyCachePresenter(model, view);
    }
}
