package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.MyHistoryContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class MyHistoryPresenter_Factory implements Factory<MyHistoryPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyHistoryContract.Model> modelProvider;
    private final Provider<MyHistoryContract.View> rootViewProvider;

    public MyHistoryPresenter_Factory(Provider<MyHistoryContract.Model> provider, Provider<MyHistoryContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MyHistoryPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyHistoryPresenter provideInstance(Provider<MyHistoryContract.Model> provider, Provider<MyHistoryContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MyHistoryPresenter myHistoryPresenter = new MyHistoryPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myHistoryPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myHistoryPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myHistoryPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myHistoryPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myHistoryPresenter, provider7.get());
        return myHistoryPresenter;
    }

    public static MyHistoryPresenter_Factory create(Provider<MyHistoryContract.Model> provider, Provider<MyHistoryContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyHistoryPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyHistoryPresenter newMyHistoryPresenter(MyHistoryContract.Model model, MyHistoryContract.View view) {
        return new MyHistoryPresenter(model, view);
    }
}
