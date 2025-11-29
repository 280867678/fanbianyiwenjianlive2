package com.seven.movie.im.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.im.mvp.contract.ChatMainContract$Model;
import com.seven.movie.im.mvp.contract.ChatMainContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class ChatMainPresenter_Factory implements Factory<ChatMainPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ChatMainContract$Model> modelProvider;
    private final Provider<ChatMainContract$View> rootViewProvider;

    public ChatMainPresenter_Factory(Provider<ChatMainContract$Model> provider, Provider<ChatMainContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public ChatMainPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ChatMainPresenter provideInstance(Provider<ChatMainContract$Model> provider, Provider<ChatMainContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter chatMainPresenter = new ChatMainPresenter((ChatMainContract$Model) provider.get(), (ChatMainContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(chatMainPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(chatMainPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(chatMainPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(chatMainPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(chatMainPresenter, (IRepositoryManager) provider7.get());
        return chatMainPresenter;
    }

    public static ChatMainPresenter_Factory create(Provider<ChatMainContract$Model> provider, Provider<ChatMainContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ChatMainPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ChatMainPresenter newChatMainPresenter(ChatMainContract$Model chatMainContract$Model, ChatMainContract$View chatMainContract$View) {
        return new ChatMainPresenter(chatMainContract$Model, chatMainContract$View);
    }
}
