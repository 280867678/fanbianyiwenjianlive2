package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.InvestRecordContract$Model;
import com.seven.movie.community.mvp.contract.InvestRecordContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class InvestRecordPresenter_Factory implements Factory<InvestRecordPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<InvestRecordContract$Model> modelProvider;
    private final Provider<InvestRecordContract$View> rootViewProvider;

    public InvestRecordPresenter_Factory(Provider<InvestRecordContract$Model> provider, Provider<InvestRecordContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public InvestRecordPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static InvestRecordPresenter provideInstance(Provider<InvestRecordContract$Model> provider, Provider<InvestRecordContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter investRecordPresenter = new InvestRecordPresenter((InvestRecordContract$Model) provider.get(), (InvestRecordContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(investRecordPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(investRecordPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(investRecordPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(investRecordPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(investRecordPresenter, (IRepositoryManager) provider7.get());
        return investRecordPresenter;
    }

    public static InvestRecordPresenter_Factory create(Provider<InvestRecordContract$Model> provider, Provider<InvestRecordContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new InvestRecordPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static InvestRecordPresenter newInvestRecordPresenter(InvestRecordContract$Model investRecordContract$Model, InvestRecordContract$View investRecordContract$View) {
        return new InvestRecordPresenter(investRecordContract$Model, investRecordContract$View);
    }
}
