package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.CommentVIewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class CommentVIewPresenter_Factory implements Factory<CommentVIewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommentVIewContract.Model> modelProvider;
    private final Provider<CommentVIewContract.View> rootViewProvider;

    public CommentVIewPresenter_Factory(Provider<CommentVIewContract.Model> provider, Provider<CommentVIewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public CommentVIewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommentVIewPresenter provideInstance(Provider<CommentVIewContract.Model> provider, Provider<CommentVIewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        CommentVIewPresenter commentVIewPresenter = new CommentVIewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(commentVIewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(commentVIewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(commentVIewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(commentVIewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(commentVIewPresenter, provider7.get());
        return commentVIewPresenter;
    }

    public static CommentVIewPresenter_Factory create(Provider<CommentVIewContract.Model> provider, Provider<CommentVIewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommentVIewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommentVIewPresenter newCommentVIewPresenter(CommentVIewContract.Model model, CommentVIewContract.View view) {
        return new CommentVIewPresenter(model, view);
    }
}
