package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class UpInfoFragmentPresenter_Factory implements Factory<UpInfoFragmentPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<UpInfoFragmentContract.Model> modelProvider;
    private final Provider<UpInfoFragmentContract.View> rootViewProvider;

    public UpInfoFragmentPresenter_Factory(Provider<UpInfoFragmentContract.Model> provider, Provider<UpInfoFragmentContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public UpInfoFragmentPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static UpInfoFragmentPresenter provideInstance(Provider<UpInfoFragmentContract.Model> provider, Provider<UpInfoFragmentContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        UpInfoFragmentPresenter upInfoFragmentPresenter = new UpInfoFragmentPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(upInfoFragmentPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(upInfoFragmentPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(upInfoFragmentPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(upInfoFragmentPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(upInfoFragmentPresenter, provider7.get());
        return upInfoFragmentPresenter;
    }

    public static UpInfoFragmentPresenter_Factory create(Provider<UpInfoFragmentContract.Model> provider, Provider<UpInfoFragmentContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new UpInfoFragmentPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UpInfoFragmentPresenter newUpInfoFragmentPresenter(UpInfoFragmentContract.Model model, UpInfoFragmentContract.View view) {
        return new UpInfoFragmentPresenter(model, view);
    }
}
