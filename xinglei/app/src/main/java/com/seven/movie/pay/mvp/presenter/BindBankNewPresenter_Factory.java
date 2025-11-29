package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.BindBankNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class BindBankNewPresenter_Factory implements Factory<BindBankNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<BindBankNewContract.Model> modelProvider;
    private final Provider<BindBankNewContract.View> rootViewProvider;

    public BindBankNewPresenter_Factory(Provider<BindBankNewContract.Model> provider, Provider<BindBankNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public BindBankNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static BindBankNewPresenter provideInstance(Provider<BindBankNewContract.Model> provider, Provider<BindBankNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        BindBankNewPresenter bindBankNewPresenter = new BindBankNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(bindBankNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(bindBankNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(bindBankNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(bindBankNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(bindBankNewPresenter, provider7.get());
        return bindBankNewPresenter;
    }

    public static BindBankNewPresenter_Factory create(Provider<BindBankNewContract.Model> provider, Provider<BindBankNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new BindBankNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static BindBankNewPresenter newBindBankNewPresenter(BindBankNewContract.Model model, BindBankNewContract.View view) {
        return new BindBankNewPresenter(model, view);
    }
}
