package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.MyInvestContract$Model;
import com.seven.movie.community.mvp.contract.MyInvestContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class MyInvestPresenter_Factory implements Factory<MyInvestPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyInvestContract$Model> modelProvider;
    private final Provider<MyInvestContract$View> rootViewProvider;

    public MyInvestPresenter_Factory(Provider<MyInvestContract$Model> provider, Provider<MyInvestContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public MyInvestPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyInvestPresenter provideInstance(Provider<MyInvestContract$Model> provider, Provider<MyInvestContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter myInvestPresenter = new MyInvestPresenter((MyInvestContract$Model) provider.get(), (MyInvestContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myInvestPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myInvestPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myInvestPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myInvestPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myInvestPresenter, (IRepositoryManager) provider7.get());
        return myInvestPresenter;
    }

    public static MyInvestPresenter_Factory create(Provider<MyInvestContract$Model> provider, Provider<MyInvestContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyInvestPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyInvestPresenter newMyInvestPresenter(MyInvestContract$Model myInvestContract$Model, MyInvestContract$View myInvestContract$View) {
        return new MyInvestPresenter(myInvestContract$Model, myInvestContract$View);
    }
}
