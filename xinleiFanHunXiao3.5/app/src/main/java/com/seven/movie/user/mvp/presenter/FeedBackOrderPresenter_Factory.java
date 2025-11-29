package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.FeedBackOrderContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class FeedBackOrderPresenter_Factory implements Factory<FeedBackOrderPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<FeedBackOrderContract.Model> modelProvider;
    private final Provider<FeedBackOrderContract.View> rootViewProvider;

    public FeedBackOrderPresenter_Factory(Provider<FeedBackOrderContract.Model> provider, Provider<FeedBackOrderContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public FeedBackOrderPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static FeedBackOrderPresenter provideInstance(Provider<FeedBackOrderContract.Model> provider, Provider<FeedBackOrderContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        FeedBackOrderPresenter feedBackOrderPresenter = new FeedBackOrderPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(feedBackOrderPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(feedBackOrderPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(feedBackOrderPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(feedBackOrderPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(feedBackOrderPresenter, provider7.get());
        return feedBackOrderPresenter;
    }

    public static FeedBackOrderPresenter_Factory create(Provider<FeedBackOrderContract.Model> provider, Provider<FeedBackOrderContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new FeedBackOrderPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FeedBackOrderPresenter newFeedBackOrderPresenter(FeedBackOrderContract.Model model, FeedBackOrderContract.View view) {
        return new FeedBackOrderPresenter(model, view);
    }
}
