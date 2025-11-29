package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class EditingToolsPresenter_MembersInjector implements MembersInjector<EditingToolsPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    public EditingToolsPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static MembersInjector<EditingToolsPresenter> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new EditingToolsPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(EditingToolsPresenter editingToolsPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(editingToolsPresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(editingToolsPresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(editingToolsPresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(editingToolsPresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(editingToolsPresenter, this.mRepositoryManagerProvider.get());
    }
}
