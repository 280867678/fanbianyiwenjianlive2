package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.MyNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class MyNewPresenter_Factory implements Factory<MyNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyNewContract.Model> modelProvider;
    private final Provider<MyNewContract.View> rootViewProvider;

    public MyNewPresenter_Factory(Provider<MyNewContract.Model> provider, Provider<MyNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MyNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyNewPresenter provideInstance(Provider<MyNewContract.Model> provider, Provider<MyNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MyNewPresenter myNewPresenter = new MyNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myNewPresenter, provider7.get());
        return myNewPresenter;
    }

    public static MyNewPresenter_Factory create(Provider<MyNewContract.Model> provider, Provider<MyNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyNewPresenter newMyNewPresenter(MyNewContract.Model model, MyNewContract.View view) {
        return new MyNewPresenter(model, view);
    }
}
