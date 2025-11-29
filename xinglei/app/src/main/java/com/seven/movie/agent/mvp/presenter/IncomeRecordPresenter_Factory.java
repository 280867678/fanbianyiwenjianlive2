package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.IncomeRecordContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class IncomeRecordPresenter_Factory implements Factory<IncomeRecordPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<IncomeRecordContract.Model> modelProvider;
    private final Provider<IncomeRecordContract.View> rootViewProvider;

    public IncomeRecordPresenter_Factory(Provider<IncomeRecordContract.Model> provider, Provider<IncomeRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public IncomeRecordPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static IncomeRecordPresenter provideInstance(Provider<IncomeRecordContract.Model> provider, Provider<IncomeRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        IncomeRecordPresenter incomeRecordPresenter = new IncomeRecordPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(incomeRecordPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(incomeRecordPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(incomeRecordPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(incomeRecordPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(incomeRecordPresenter, provider7.get());
        return incomeRecordPresenter;
    }

    public static IncomeRecordPresenter_Factory create(Provider<IncomeRecordContract.Model> provider, Provider<IncomeRecordContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new IncomeRecordPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static IncomeRecordPresenter newIncomeRecordPresenter(IncomeRecordContract.Model model, IncomeRecordContract.View view) {
        return new IncomeRecordPresenter(model, view);
    }
}
