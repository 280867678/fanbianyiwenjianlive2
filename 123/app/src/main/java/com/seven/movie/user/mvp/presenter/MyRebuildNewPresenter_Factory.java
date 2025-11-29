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
public final class MyRebuildNewPresenter_Factory implements Factory<MyRebuildNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyNewContract.Model> modelProvider;
    private final Provider<MyNewContract.View> rootViewProvider;

    public MyRebuildNewPresenter_Factory(Provider<MyNewContract.Model> provider, Provider<MyNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MyRebuildNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyRebuildNewPresenter provideInstance(Provider<MyNewContract.Model> provider, Provider<MyNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MyRebuildNewPresenter myRebuildNewPresenter = new MyRebuildNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myRebuildNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myRebuildNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myRebuildNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myRebuildNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myRebuildNewPresenter, provider7.get());
        return myRebuildNewPresenter;
    }

    public static MyRebuildNewPresenter_Factory create(Provider<MyNewContract.Model> provider, Provider<MyNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyRebuildNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyRebuildNewPresenter newMyRebuildNewPresenter(MyNewContract.Model model, MyNewContract.View view) {
        return new MyRebuildNewPresenter(model, view);
    }
}
