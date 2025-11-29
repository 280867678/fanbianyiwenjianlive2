package com.seven.movie.commonpage.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.commonpage.mvp.contract.SuggestBackContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes10.dex */
public final class SuggestBackPresenter_Factory implements Factory<SuggestBackPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<SuggestBackContract.Model> modelProvider;
    private final Provider<SuggestBackContract.View> rootViewProvider;

    public SuggestBackPresenter_Factory(Provider<SuggestBackContract.Model> provider, Provider<SuggestBackContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public SuggestBackPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static SuggestBackPresenter provideInstance(Provider<SuggestBackContract.Model> provider, Provider<SuggestBackContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        SuggestBackPresenter suggestBackPresenter = new SuggestBackPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(suggestBackPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(suggestBackPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(suggestBackPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(suggestBackPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(suggestBackPresenter, provider7.get());
        SuggestBackPresenter_MembersInjector.injectMErrorHandler(suggestBackPresenter, provider3.get());
        SuggestBackPresenter_MembersInjector.injectMApplication(suggestBackPresenter, provider4.get());
        SuggestBackPresenter_MembersInjector.injectMImageLoader(suggestBackPresenter, provider5.get());
        SuggestBackPresenter_MembersInjector.injectMAppManager(suggestBackPresenter, provider6.get());
        return suggestBackPresenter;
    }

    public static SuggestBackPresenter_Factory create(Provider<SuggestBackContract.Model> provider, Provider<SuggestBackContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new SuggestBackPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SuggestBackPresenter newSuggestBackPresenter(SuggestBackContract.Model model, SuggestBackContract.View view) {
        return new SuggestBackPresenter(model, view);
    }
}
