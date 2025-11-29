package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.MyCashContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class MyCashPresenter_Factory implements Factory<MyCashPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyCashContract.Model> modelProvider;
    private final Provider<MyCashContract.View> rootViewProvider;

    public MyCashPresenter_Factory(Provider<MyCashContract.Model> provider, Provider<MyCashContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MyCashPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyCashPresenter provideInstance(Provider<MyCashContract.Model> provider, Provider<MyCashContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MyCashPresenter myCashPresenter = new MyCashPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myCashPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myCashPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myCashPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myCashPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myCashPresenter, provider7.get());
        return myCashPresenter;
    }

    public static MyCashPresenter_Factory create(Provider<MyCashContract.Model> provider, Provider<MyCashContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyCashPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyCashPresenter newMyCashPresenter(MyCashContract.Model model, MyCashContract.View view) {
        return new MyCashPresenter(model, view);
    }
}
