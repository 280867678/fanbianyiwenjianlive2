package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.CommentVIewContract$Model;
import com.seven.movie.lvideo.mvp.contract.CommentVIewContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class CommentVIewPresenter_Factory implements Factory<CommentVIewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<CommentVIewContract$Model> modelProvider;
    private final Provider<CommentVIewContract$View> rootViewProvider;

    public CommentVIewPresenter_Factory(Provider<CommentVIewContract$Model> provider, Provider<CommentVIewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public CommentVIewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static CommentVIewPresenter provideInstance(Provider<CommentVIewContract$Model> provider, Provider<CommentVIewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter commentVIewPresenter = new CommentVIewPresenter((CommentVIewContract$Model) provider.get(), (CommentVIewContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(commentVIewPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(commentVIewPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(commentVIewPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(commentVIewPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(commentVIewPresenter, (IRepositoryManager) provider7.get());
        return commentVIewPresenter;
    }

    public static CommentVIewPresenter_Factory create(Provider<CommentVIewContract$Model> provider, Provider<CommentVIewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new CommentVIewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static CommentVIewPresenter newCommentVIewPresenter(CommentVIewContract$Model commentVIewContract$Model, CommentVIewContract$View commentVIewContract$View) {
        return new CommentVIewPresenter(commentVIewContract$Model, commentVIewContract$View);
    }
}
