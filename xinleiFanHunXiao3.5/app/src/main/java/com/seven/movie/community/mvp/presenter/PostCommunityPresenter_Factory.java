package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.PostCommunityContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes11.dex */
public final class PostCommunityPresenter_Factory implements Factory<PostCommunityPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PostCommunityContract.Model> modelProvider;
    private final Provider<PostCommunityContract.View> rootViewProvider;

    public PostCommunityPresenter_Factory(Provider<PostCommunityContract.Model> provider, Provider<PostCommunityContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PostCommunityPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PostCommunityPresenter provideInstance(Provider<PostCommunityContract.Model> provider, Provider<PostCommunityContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PostCommunityPresenter postCommunityPresenter = new PostCommunityPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(postCommunityPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(postCommunityPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(postCommunityPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(postCommunityPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(postCommunityPresenter, provider7.get());
        return postCommunityPresenter;
    }

    public static PostCommunityPresenter_Factory create(Provider<PostCommunityContract.Model> provider, Provider<PostCommunityContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PostCommunityPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PostCommunityPresenter newPostCommunityPresenter(PostCommunityContract.Model model, PostCommunityContract.View view) {
        return new PostCommunityPresenter(model, view);
    }
}
