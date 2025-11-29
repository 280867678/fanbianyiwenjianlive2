package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.FeedBackNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class FeedBackNewPresenter_Factory implements Factory<FeedBackNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<FeedBackNewContract.Model> modelProvider;
    private final Provider<FeedBackNewContract.View> rootViewProvider;

    public FeedBackNewPresenter_Factory(Provider<FeedBackNewContract.Model> provider, Provider<FeedBackNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public FeedBackNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static FeedBackNewPresenter provideInstance(Provider<FeedBackNewContract.Model> provider, Provider<FeedBackNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        FeedBackNewPresenter feedBackNewPresenter = new FeedBackNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(feedBackNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(feedBackNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(feedBackNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(feedBackNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(feedBackNewPresenter, provider7.get());
        return feedBackNewPresenter;
    }

    public static FeedBackNewPresenter_Factory create(Provider<FeedBackNewContract.Model> provider, Provider<FeedBackNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new FeedBackNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FeedBackNewPresenter newFeedBackNewPresenter(FeedBackNewContract.Model model, FeedBackNewContract.View view) {
        return new FeedBackNewPresenter(model, view);
    }
}
