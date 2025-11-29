package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class MyLikeLVideoPresenter_Factory implements Factory<MyLikeLVideoPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyLikeLVideoContract$Model> modelProvider;
    private final Provider<MyLikeLVideoContract$View> rootViewProvider;

    public MyLikeLVideoPresenter_Factory(Provider<MyLikeLVideoContract$Model> provider, Provider<MyLikeLVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public MyLikeLVideoPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyLikeLVideoPresenter provideInstance(Provider<MyLikeLVideoContract$Model> provider, Provider<MyLikeLVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter myLikeLVideoPresenter = new MyLikeLVideoPresenter((MyLikeLVideoContract$Model) provider.get(), (MyLikeLVideoContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myLikeLVideoPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myLikeLVideoPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myLikeLVideoPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myLikeLVideoPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myLikeLVideoPresenter, (IRepositoryManager) provider7.get());
        return myLikeLVideoPresenter;
    }

    public static MyLikeLVideoPresenter_Factory create(Provider<MyLikeLVideoContract$Model> provider, Provider<MyLikeLVideoContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyLikeLVideoPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyLikeLVideoPresenter newMyLikeLVideoPresenter(MyLikeLVideoContract$Model myLikeLVideoContract$Model, MyLikeLVideoContract$View myLikeLVideoContract$View) {
        return new MyLikeLVideoPresenter(myLikeLVideoContract$Model, myLikeLVideoContract$View);
    }
}
