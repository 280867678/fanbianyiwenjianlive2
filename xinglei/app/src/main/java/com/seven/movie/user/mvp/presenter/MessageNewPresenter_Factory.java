package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.MessageNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class MessageNewPresenter_Factory implements Factory<MessageNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MessageNewContract.Model> modelProvider;
    private final Provider<MessageNewContract.View> rootViewProvider;

    public MessageNewPresenter_Factory(Provider<MessageNewContract.Model> provider, Provider<MessageNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MessageNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MessageNewPresenter provideInstance(Provider<MessageNewContract.Model> provider, Provider<MessageNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MessageNewPresenter messageNewPresenter = new MessageNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(messageNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(messageNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(messageNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(messageNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(messageNewPresenter, provider7.get());
        return messageNewPresenter;
    }

    public static MessageNewPresenter_Factory create(Provider<MessageNewContract.Model> provider, Provider<MessageNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MessageNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MessageNewPresenter newMessageNewPresenter(MessageNewContract.Model model, MessageNewContract.View view) {
        return new MessageNewPresenter(model, view);
    }
}
