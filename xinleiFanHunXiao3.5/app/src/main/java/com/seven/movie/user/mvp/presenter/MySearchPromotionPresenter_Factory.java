package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.MySearchPromotionContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class MySearchPromotionPresenter_Factory implements Factory<MySearchPromotionPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MySearchPromotionContract.Model> modelProvider;
    private final Provider<MySearchPromotionContract.View> rootViewProvider;

    public MySearchPromotionPresenter_Factory(Provider<MySearchPromotionContract.Model> provider, Provider<MySearchPromotionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MySearchPromotionPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MySearchPromotionPresenter provideInstance(Provider<MySearchPromotionContract.Model> provider, Provider<MySearchPromotionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MySearchPromotionPresenter mySearchPromotionPresenter = new MySearchPromotionPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(mySearchPromotionPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(mySearchPromotionPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(mySearchPromotionPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(mySearchPromotionPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(mySearchPromotionPresenter, provider7.get());
        return mySearchPromotionPresenter;
    }

    public static MySearchPromotionPresenter_Factory create(Provider<MySearchPromotionContract.Model> provider, Provider<MySearchPromotionContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MySearchPromotionPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MySearchPromotionPresenter newMySearchPromotionPresenter(MySearchPromotionContract.Model model, MySearchPromotionContract.View view) {
        return new MySearchPromotionPresenter(model, view);
    }
}
