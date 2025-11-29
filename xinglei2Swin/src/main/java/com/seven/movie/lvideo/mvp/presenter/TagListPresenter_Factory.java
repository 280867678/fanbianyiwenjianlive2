package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.TagListContract$Model;
import com.seven.movie.lvideo.mvp.contract.TagListContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class TagListPresenter_Factory implements Factory<TagListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<TagListContract$Model> modelProvider;
    private final Provider<TagListContract$View> rootViewProvider;

    public TagListPresenter_Factory(Provider<TagListContract$Model> provider, Provider<TagListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public TagListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static TagListPresenter provideInstance(Provider<TagListContract$Model> provider, Provider<TagListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter tagListPresenter = new TagListPresenter((TagListContract$Model) provider.get(), (TagListContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(tagListPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(tagListPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(tagListPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(tagListPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(tagListPresenter, (IRepositoryManager) provider7.get());
        return tagListPresenter;
    }

    public static TagListPresenter_Factory create(Provider<TagListContract$Model> provider, Provider<TagListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new TagListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static TagListPresenter newTagListPresenter(TagListContract$Model tagListContract$Model, TagListContract$View tagListContract$View) {
        return new TagListPresenter(tagListContract$Model, tagListContract$View);
    }
}
