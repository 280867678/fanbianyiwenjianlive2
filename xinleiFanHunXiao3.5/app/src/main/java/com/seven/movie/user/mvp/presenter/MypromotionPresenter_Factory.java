package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.MypromotionContract;
import com.seven.movie.user.mvp.model.MypromotionModel;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class MypromotionPresenter_Factory implements Factory<MypromotionPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MypromotionModel> modelProvider;
    private final Provider<MypromotionContract.View> rootViewProvider;

    public MypromotionPresenter_Factory(Provider<MypromotionModel> provider, Provider<MypromotionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MypromotionPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MypromotionPresenter provideInstance(Provider<MypromotionModel> provider, Provider<MypromotionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MypromotionPresenter mypromotionPresenter = new MypromotionPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(mypromotionPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(mypromotionPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(mypromotionPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(mypromotionPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(mypromotionPresenter, provider7.get());
        return mypromotionPresenter;
    }

    public static MypromotionPresenter_Factory create(Provider<MypromotionModel> provider, Provider<MypromotionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MypromotionPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MypromotionPresenter newMypromotionPresenter(MypromotionModel mypromotionModel, MypromotionContract.View view) {
        return new MypromotionPresenter(mypromotionModel, view);
    }
}
