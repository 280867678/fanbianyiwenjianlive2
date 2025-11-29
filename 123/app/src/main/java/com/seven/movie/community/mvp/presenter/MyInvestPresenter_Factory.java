package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.MyInvestContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes11.dex */
public final class MyInvestPresenter_Factory implements Factory<MyInvestPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyInvestContract.Model> modelProvider;
    private final Provider<MyInvestContract.View> rootViewProvider;

    public MyInvestPresenter_Factory(Provider<MyInvestContract.Model> provider, Provider<MyInvestContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MyInvestPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyInvestPresenter provideInstance(Provider<MyInvestContract.Model> provider, Provider<MyInvestContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MyInvestPresenter myInvestPresenter = new MyInvestPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myInvestPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myInvestPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myInvestPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myInvestPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myInvestPresenter, provider7.get());
        return myInvestPresenter;
    }

    public static MyInvestPresenter_Factory create(Provider<MyInvestContract.Model> provider, Provider<MyInvestContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyInvestPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyInvestPresenter newMyInvestPresenter(MyInvestContract.Model model, MyInvestContract.View view) {
        return new MyInvestPresenter(model, view);
    }
}
