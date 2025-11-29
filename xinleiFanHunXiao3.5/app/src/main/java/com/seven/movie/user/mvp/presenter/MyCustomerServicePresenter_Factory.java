package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.MyCustomerServiceContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class MyCustomerServicePresenter_Factory implements Factory<MyCustomerServicePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyCustomerServiceContract.Model> modelProvider;
    private final Provider<MyCustomerServiceContract.View> rootViewProvider;

    public MyCustomerServicePresenter_Factory(Provider<MyCustomerServiceContract.Model> provider, Provider<MyCustomerServiceContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MyCustomerServicePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyCustomerServicePresenter provideInstance(Provider<MyCustomerServiceContract.Model> provider, Provider<MyCustomerServiceContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MyCustomerServicePresenter myCustomerServicePresenter = new MyCustomerServicePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myCustomerServicePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myCustomerServicePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myCustomerServicePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myCustomerServicePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myCustomerServicePresenter, provider7.get());
        return myCustomerServicePresenter;
    }

    public static MyCustomerServicePresenter_Factory create(Provider<MyCustomerServiceContract.Model> provider, Provider<MyCustomerServiceContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyCustomerServicePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyCustomerServicePresenter newMyCustomerServicePresenter(MyCustomerServiceContract.Model model, MyCustomerServiceContract.View view) {
        return new MyCustomerServicePresenter(model, view);
    }
}
