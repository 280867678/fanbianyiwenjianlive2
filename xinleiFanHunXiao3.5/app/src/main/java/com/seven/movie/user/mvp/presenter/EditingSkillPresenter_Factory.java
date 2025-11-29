package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.EditingSkillContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class EditingSkillPresenter_Factory implements Factory<EditingSkillPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<EditingSkillContract.Model> modelProvider;
    private final Provider<EditingSkillContract.View> rootViewProvider;

    public EditingSkillPresenter_Factory(Provider<EditingSkillContract.Model> provider, Provider<EditingSkillContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public EditingSkillPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static EditingSkillPresenter provideInstance(Provider<EditingSkillContract.Model> provider, Provider<EditingSkillContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        EditingSkillPresenter editingSkillPresenter = new EditingSkillPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(editingSkillPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(editingSkillPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(editingSkillPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(editingSkillPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(editingSkillPresenter, provider7.get());
        return editingSkillPresenter;
    }

    public static EditingSkillPresenter_Factory create(Provider<EditingSkillContract.Model> provider, Provider<EditingSkillContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new EditingSkillPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static EditingSkillPresenter newEditingSkillPresenter(EditingSkillContract.Model model, EditingSkillContract.View view) {
        return new EditingSkillPresenter(model, view);
    }
}
