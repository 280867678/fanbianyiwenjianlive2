package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class PrivilegeIntroPresenter_Factory implements Factory<PrivilegeIntroPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PrivilegeIntroContract.Model> modelProvider;
    private final Provider<PrivilegeIntroContract.View> rootViewProvider;

    public PrivilegeIntroPresenter_Factory(Provider<PrivilegeIntroContract.Model> provider, Provider<PrivilegeIntroContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PrivilegeIntroPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PrivilegeIntroPresenter provideInstance(Provider<PrivilegeIntroContract.Model> provider, Provider<PrivilegeIntroContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PrivilegeIntroPresenter privilegeIntroPresenter = new PrivilegeIntroPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(privilegeIntroPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(privilegeIntroPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(privilegeIntroPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(privilegeIntroPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(privilegeIntroPresenter, provider7.get());
        return privilegeIntroPresenter;
    }

    public static PrivilegeIntroPresenter_Factory create(Provider<PrivilegeIntroContract.Model> provider, Provider<PrivilegeIntroContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PrivilegeIntroPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PrivilegeIntroPresenter newPrivilegeIntroPresenter(PrivilegeIntroContract.Model model, PrivilegeIntroContract.View view) {
        return new PrivilegeIntroPresenter(model, view);
    }
}
