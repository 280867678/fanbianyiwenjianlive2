package com.seven.movie.content.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.content.mvp.contract.MyCollectContract$Model;
import com.seven.movie.content.mvp.contract.MyCollectContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class MyCollectPresenter_Factory implements Factory<MyCollectPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyCollectContract$Model> modelProvider;
    private final Provider<MyCollectContract$View> rootViewProvider;

    public MyCollectPresenter_Factory(Provider<MyCollectContract$Model> provider, Provider<MyCollectContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public MyCollectPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyCollectPresenter provideInstance(Provider<MyCollectContract$Model> provider, Provider<MyCollectContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter myCollectPresenter = new MyCollectPresenter((MyCollectContract$Model) provider.get(), (MyCollectContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myCollectPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myCollectPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myCollectPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myCollectPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myCollectPresenter, (IRepositoryManager) provider7.get());
        return myCollectPresenter;
    }

    public static MyCollectPresenter_Factory create(Provider<MyCollectContract$Model> provider, Provider<MyCollectContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyCollectPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyCollectPresenter newMyCollectPresenter(MyCollectContract$Model myCollectContract$Model, MyCollectContract$View myCollectContract$View) {
        return new MyCollectPresenter(myCollectContract$Model, myCollectContract$View);
    }
}
