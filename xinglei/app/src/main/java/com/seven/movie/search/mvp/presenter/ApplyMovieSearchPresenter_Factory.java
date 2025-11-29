package com.seven.movie.search.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes3.dex */
public final class ApplyMovieSearchPresenter_Factory implements Factory<ApplyMovieSearchPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ApplyMovieSearchContract.Model> modelProvider;
    private final Provider<ApplyMovieSearchContract.View> rootViewProvider;

    public ApplyMovieSearchPresenter_Factory(Provider<ApplyMovieSearchContract.Model> provider, Provider<ApplyMovieSearchContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ApplyMovieSearchPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ApplyMovieSearchPresenter provideInstance(Provider<ApplyMovieSearchContract.Model> provider, Provider<ApplyMovieSearchContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ApplyMovieSearchPresenter applyMovieSearchPresenter = new ApplyMovieSearchPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(applyMovieSearchPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(applyMovieSearchPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(applyMovieSearchPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(applyMovieSearchPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(applyMovieSearchPresenter, provider7.get());
        return applyMovieSearchPresenter;
    }

    public static ApplyMovieSearchPresenter_Factory create(Provider<ApplyMovieSearchContract.Model> provider, Provider<ApplyMovieSearchContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ApplyMovieSearchPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ApplyMovieSearchPresenter newApplyMovieSearchPresenter(ApplyMovieSearchContract.Model model, ApplyMovieSearchContract.View view) {
        return new ApplyMovieSearchPresenter(model, view);
    }
}
