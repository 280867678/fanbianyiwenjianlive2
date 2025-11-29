package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.MessageContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class MessagePresenter_Factory implements Factory<MessagePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MessageContract.Model> modelProvider;
    private final Provider<MessageContract.View> rootViewProvider;

    public MessagePresenter_Factory(Provider<MessageContract.Model> provider, Provider<MessageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MessagePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MessagePresenter provideInstance(Provider<MessageContract.Model> provider, Provider<MessageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MessagePresenter messagePresenter = new MessagePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(messagePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(messagePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(messagePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(messagePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(messagePresenter, provider7.get());
        return messagePresenter;
    }

    public static MessagePresenter_Factory create(Provider<MessageContract.Model> provider, Provider<MessageContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MessagePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MessagePresenter newMessagePresenter(MessageContract.Model model, MessageContract.View view) {
        return new MessagePresenter(model, view);
    }
}
