package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.StoryMenuContract$Model;
import com.seven.movie.community.mvp.contract.StoryMenuContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class StoryMenuPresenter_Factory implements Factory<StoryMenuPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<StoryMenuContract$Model> modelProvider;
    private final Provider<StoryMenuContract$View> rootViewProvider;

    public StoryMenuPresenter_Factory(Provider<StoryMenuContract$Model> provider, Provider<StoryMenuContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public StoryMenuPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static StoryMenuPresenter provideInstance(Provider<StoryMenuContract$Model> provider, Provider<StoryMenuContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter storyMenuPresenter = new StoryMenuPresenter((StoryMenuContract$Model) provider.get(), (StoryMenuContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(storyMenuPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(storyMenuPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(storyMenuPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(storyMenuPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(storyMenuPresenter, (IRepositoryManager) provider7.get());
        return storyMenuPresenter;
    }

    public static StoryMenuPresenter_Factory create(Provider<StoryMenuContract$Model> provider, Provider<StoryMenuContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new StoryMenuPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static StoryMenuPresenter newStoryMenuPresenter(StoryMenuContract$Model storyMenuContract$Model, StoryMenuContract$View storyMenuContract$View) {
        return new StoryMenuPresenter(storyMenuContract$Model, storyMenuContract$View);
    }
}
