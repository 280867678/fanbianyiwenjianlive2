package com.seven.movie.pay.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.pay.mvp.contract.ChargeRecordContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes2.dex */
public final class ChargeRecordPresenter_Factory implements Factory<ChargeRecordPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<ChargeRecordContract.Model> modelProvider;
    private final Provider<ChargeRecordContract.View> rootViewProvider;

    public ChargeRecordPresenter_Factory(Provider<ChargeRecordContract.Model> provider, Provider<ChargeRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public ChargeRecordPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static ChargeRecordPresenter provideInstance(Provider<ChargeRecordContract.Model> provider, Provider<ChargeRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        ChargeRecordPresenter chargeRecordPresenter = new ChargeRecordPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(chargeRecordPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(chargeRecordPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(chargeRecordPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(chargeRecordPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(chargeRecordPresenter, provider7.get());
        return chargeRecordPresenter;
    }

    public static ChargeRecordPresenter_Factory create(Provider<ChargeRecordContract.Model> provider, Provider<ChargeRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new ChargeRecordPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ChargeRecordPresenter newChargeRecordPresenter(ChargeRecordContract.Model model, ChargeRecordContract.View view) {
        return new ChargeRecordPresenter(model, view);
    }
}
