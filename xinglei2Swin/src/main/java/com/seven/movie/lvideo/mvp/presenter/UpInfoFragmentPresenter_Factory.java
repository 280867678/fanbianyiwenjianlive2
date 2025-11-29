package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$Model;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class UpInfoFragmentPresenter_Factory implements Factory<UpInfoFragmentPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UpInfoFragmentContract$Model> modelProvider;
    private final Provider<UpInfoFragmentContract$View> rootViewProvider;

    public UpInfoFragmentPresenter_Factory(Provider<UpInfoFragmentContract$Model> provider, Provider<UpInfoFragmentContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public UpInfoFragmentPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UpInfoFragmentPresenter provideInstance(Provider<UpInfoFragmentContract$Model> provider, Provider<UpInfoFragmentContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter upInfoFragmentPresenter = new UpInfoFragmentPresenter((UpInfoFragmentContract$Model) provider.get(), (UpInfoFragmentContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(upInfoFragmentPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(upInfoFragmentPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(upInfoFragmentPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(upInfoFragmentPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(upInfoFragmentPresenter, (IRepositoryManager) provider7.get());
        return upInfoFragmentPresenter;
    }

    public static UpInfoFragmentPresenter_Factory create(Provider<UpInfoFragmentContract$Model> provider, Provider<UpInfoFragmentContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UpInfoFragmentPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UpInfoFragmentPresenter newUpInfoFragmentPresenter(UpInfoFragmentContract$Model upInfoFragmentContract$Model, UpInfoFragmentContract$View upInfoFragmentContract$View) {
        return new UpInfoFragmentPresenter(upInfoFragmentContract$Model, upInfoFragmentContract$View);
    }
}
