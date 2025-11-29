package com.seven.movie.live.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.live.mvp.contract.ChargePayContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes13.dex */
public final class ChargePayPresenter_Factory implements Factory<ChargePayPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ChargePayContract.Model> modelProvider;
    private final Provider<ChargePayContract.View> rootViewProvider;

    public ChargePayPresenter_Factory(Provider<ChargePayContract.Model> provider, Provider<ChargePayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ChargePayPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ChargePayPresenter provideInstance(Provider<ChargePayContract.Model> provider, Provider<ChargePayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ChargePayPresenter chargePayPresenter = new ChargePayPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(chargePayPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(chargePayPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(chargePayPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(chargePayPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(chargePayPresenter, provider7.get());
        return chargePayPresenter;
    }

    public static ChargePayPresenter_Factory create(Provider<ChargePayContract.Model> provider, Provider<ChargePayContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ChargePayPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ChargePayPresenter newChargePayPresenter(ChargePayContract.Model model, ChargePayContract.View view) {
        return new ChargePayPresenter(model, view);
    }
}
