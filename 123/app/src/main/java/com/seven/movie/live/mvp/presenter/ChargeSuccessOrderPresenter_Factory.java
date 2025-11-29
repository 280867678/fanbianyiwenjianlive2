package com.seven.movie.live.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes13.dex */
public final class ChargeSuccessOrderPresenter_Factory implements Factory<ChargeSuccessOrderPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ChargeSuccessOrderContract.Model> modelProvider;
    private final Provider<ChargeSuccessOrderContract.View> rootViewProvider;

    public ChargeSuccessOrderPresenter_Factory(Provider<ChargeSuccessOrderContract.Model> provider, Provider<ChargeSuccessOrderContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ChargeSuccessOrderPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ChargeSuccessOrderPresenter provideInstance(Provider<ChargeSuccessOrderContract.Model> provider, Provider<ChargeSuccessOrderContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ChargeSuccessOrderPresenter chargeSuccessOrderPresenter = new ChargeSuccessOrderPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(chargeSuccessOrderPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(chargeSuccessOrderPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(chargeSuccessOrderPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(chargeSuccessOrderPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(chargeSuccessOrderPresenter, provider7.get());
        return chargeSuccessOrderPresenter;
    }

    public static ChargeSuccessOrderPresenter_Factory create(Provider<ChargeSuccessOrderContract.Model> provider, Provider<ChargeSuccessOrderContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ChargeSuccessOrderPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ChargeSuccessOrderPresenter newChargeSuccessOrderPresenter(ChargeSuccessOrderContract.Model model, ChargeSuccessOrderContract.View view) {
        return new ChargeSuccessOrderPresenter(model, view);
    }
}
