package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.EditingToolsContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class EditingToolsPresenter_Factory implements Factory<EditingToolsPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<EditingToolsContract.Model> modelProvider;
    private final Provider<EditingToolsContract.View> rootViewProvider;

    public EditingToolsPresenter_Factory(Provider<EditingToolsContract.Model> provider, Provider<EditingToolsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public EditingToolsPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static EditingToolsPresenter provideInstance(Provider<EditingToolsContract.Model> provider, Provider<EditingToolsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        EditingToolsPresenter editingToolsPresenter = new EditingToolsPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(editingToolsPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(editingToolsPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(editingToolsPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(editingToolsPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(editingToolsPresenter, provider7.get());
        return editingToolsPresenter;
    }

    public static EditingToolsPresenter_Factory create(Provider<EditingToolsContract.Model> provider, Provider<EditingToolsContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new EditingToolsPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static EditingToolsPresenter newEditingToolsPresenter(EditingToolsContract.Model model, EditingToolsContract.View view) {
        return new EditingToolsPresenter(model, view);
    }
}
