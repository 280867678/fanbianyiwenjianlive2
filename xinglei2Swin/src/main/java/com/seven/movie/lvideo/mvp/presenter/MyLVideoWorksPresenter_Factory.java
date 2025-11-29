package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract$Model;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class MyLVideoWorksPresenter_Factory implements Factory<MyLVideoWorksPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyLVideoWorksContract$Model> modelProvider;
    private final Provider<MyLVideoWorksContract$View> rootViewProvider;

    public MyLVideoWorksPresenter_Factory(Provider<MyLVideoWorksContract$Model> provider, Provider<MyLVideoWorksContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public MyLVideoWorksPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyLVideoWorksPresenter provideInstance(Provider<MyLVideoWorksContract$Model> provider, Provider<MyLVideoWorksContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter myLVideoWorksPresenter = new MyLVideoWorksPresenter((MyLVideoWorksContract$Model) provider.get(), (MyLVideoWorksContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myLVideoWorksPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myLVideoWorksPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myLVideoWorksPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myLVideoWorksPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myLVideoWorksPresenter, (IRepositoryManager) provider7.get());
        return myLVideoWorksPresenter;
    }

    public static MyLVideoWorksPresenter_Factory create(Provider<MyLVideoWorksContract$Model> provider, Provider<MyLVideoWorksContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyLVideoWorksPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyLVideoWorksPresenter newMyLVideoWorksPresenter(MyLVideoWorksContract$Model myLVideoWorksContract$Model, MyLVideoWorksContract$View myLVideoWorksContract$View) {
        return new MyLVideoWorksPresenter(myLVideoWorksContract$Model, myLVideoWorksContract$View);
    }
}
