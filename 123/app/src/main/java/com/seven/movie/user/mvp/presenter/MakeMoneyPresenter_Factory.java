package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.MakeMoneyContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class MakeMoneyPresenter_Factory implements Factory<MakeMoneyPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MakeMoneyContract.Model> modelProvider;
    private final Provider<MakeMoneyContract.View> rootViewProvider;

    public MakeMoneyPresenter_Factory(Provider<MakeMoneyContract.Model> provider, Provider<MakeMoneyContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MakeMoneyPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MakeMoneyPresenter provideInstance(Provider<MakeMoneyContract.Model> provider, Provider<MakeMoneyContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        MakeMoneyPresenter makeMoneyPresenter = new MakeMoneyPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(makeMoneyPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(makeMoneyPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(makeMoneyPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(makeMoneyPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(makeMoneyPresenter, provider7.get());
        return makeMoneyPresenter;
    }

    public static MakeMoneyPresenter_Factory create(Provider<MakeMoneyContract.Model> provider, Provider<MakeMoneyContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MakeMoneyPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MakeMoneyPresenter newMakeMoneyPresenter(MakeMoneyContract.Model model, MakeMoneyContract.View view) {
        return new MakeMoneyPresenter(model, view);
    }
}
