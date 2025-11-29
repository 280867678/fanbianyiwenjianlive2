package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract$Model;
import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class AttentionAndFanPresenter_Factory implements Factory<AttentionAndFanPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<AttentionAndFanContract$Model> modelProvider;
    private final Provider<AttentionAndFanContract$View> rootViewProvider;

    public AttentionAndFanPresenter_Factory(Provider<AttentionAndFanContract$Model> provider, Provider<AttentionAndFanContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public AttentionAndFanPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static AttentionAndFanPresenter provideInstance(Provider<AttentionAndFanContract$Model> provider, Provider<AttentionAndFanContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter attentionAndFanPresenter = new AttentionAndFanPresenter((AttentionAndFanContract$Model) provider.get(), (AttentionAndFanContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(attentionAndFanPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(attentionAndFanPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(attentionAndFanPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(attentionAndFanPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(attentionAndFanPresenter, (IRepositoryManager) provider7.get());
        return attentionAndFanPresenter;
    }

    public static AttentionAndFanPresenter_Factory create(Provider<AttentionAndFanContract$Model> provider, Provider<AttentionAndFanContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new AttentionAndFanPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static AttentionAndFanPresenter newAttentionAndFanPresenter(AttentionAndFanContract$Model attentionAndFanContract$Model, AttentionAndFanContract$View attentionAndFanContract$View) {
        return new AttentionAndFanPresenter(attentionAndFanContract$Model, attentionAndFanContract$View);
    }
}
