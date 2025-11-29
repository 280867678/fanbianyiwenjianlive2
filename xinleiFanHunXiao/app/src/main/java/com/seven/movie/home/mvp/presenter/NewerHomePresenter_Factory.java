package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.NewerHomeContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes12.dex */
public final class NewerHomePresenter_Factory implements Factory<NewerHomePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<NewerHomeContract.Model> modelProvider;
    private final Provider<NewerHomeContract.View> rootViewProvider;

    public NewerHomePresenter_Factory(Provider<NewerHomeContract.Model> provider, Provider<NewerHomeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public NewerHomePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static NewerHomePresenter provideInstance(Provider<NewerHomeContract.Model> provider, Provider<NewerHomeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        NewerHomePresenter newerHomePresenter = new NewerHomePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(newerHomePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(newerHomePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(newerHomePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(newerHomePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(newerHomePresenter, provider7.get());
        return newerHomePresenter;
    }

    public static NewerHomePresenter_Factory create(Provider<NewerHomeContract.Model> provider, Provider<NewerHomeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new NewerHomePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static NewerHomePresenter newNewerHomePresenter(NewerHomeContract.Model model, NewerHomeContract.View view) {
        return new NewerHomePresenter(model, view);
    }
}
