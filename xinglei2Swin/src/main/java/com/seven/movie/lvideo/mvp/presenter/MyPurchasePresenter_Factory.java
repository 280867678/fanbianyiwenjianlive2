package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract$Model;
import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class MyPurchasePresenter_Factory implements Factory<MyPurchasePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyPurchaseContract$Model> modelProvider;
    private final Provider<MyPurchaseContract$View> rootViewProvider;

    public MyPurchasePresenter_Factory(Provider<MyPurchaseContract$Model> provider, Provider<MyPurchaseContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public MyPurchasePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyPurchasePresenter provideInstance(Provider<MyPurchaseContract$Model> provider, Provider<MyPurchaseContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter myPurchasePresenter = new MyPurchasePresenter((MyPurchaseContract$Model) provider.get(), (MyPurchaseContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myPurchasePresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myPurchasePresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myPurchasePresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myPurchasePresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myPurchasePresenter, (IRepositoryManager) provider7.get());
        return myPurchasePresenter;
    }

    public static MyPurchasePresenter_Factory create(Provider<MyPurchaseContract$Model> provider, Provider<MyPurchaseContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyPurchasePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyPurchasePresenter newMyPurchasePresenter(MyPurchaseContract$Model myPurchaseContract$Model, MyPurchaseContract$View myPurchaseContract$View) {
        return new MyPurchasePresenter(myPurchaseContract$Model, myPurchaseContract$View);
    }
}
