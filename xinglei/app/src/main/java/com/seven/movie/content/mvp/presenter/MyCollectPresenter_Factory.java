package com.seven.movie.content.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.content.mvp.contract.MyCollectContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes11.dex */
public final class MyCollectPresenter_Factory implements Factory<MyCollectPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyCollectContract.Model> modelProvider;
    private final Provider<MyCollectContract.View> rootViewProvider;

    public MyCollectPresenter_Factory(Provider<MyCollectContract.Model> provider, Provider<MyCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MyCollectPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyCollectPresenter provideInstance(Provider<MyCollectContract.Model> provider, Provider<MyCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MyCollectPresenter myCollectPresenter = new MyCollectPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myCollectPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myCollectPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myCollectPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myCollectPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myCollectPresenter, provider7.get());
        return myCollectPresenter;
    }

    public static MyCollectPresenter_Factory create(Provider<MyCollectContract.Model> provider, Provider<MyCollectContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyCollectPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyCollectPresenter newMyCollectPresenter(MyCollectContract.Model model, MyCollectContract.View view) {
        return new MyCollectPresenter(model, view);
    }
}
