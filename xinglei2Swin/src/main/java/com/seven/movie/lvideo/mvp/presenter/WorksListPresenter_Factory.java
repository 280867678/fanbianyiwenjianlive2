package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.WorksListContract$Model;
import com.seven.movie.lvideo.mvp.contract.WorksListContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class WorksListPresenter_Factory implements Factory<WorksListPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<WorksListContract$Model> modelProvider;
    private final Provider<WorksListContract$View> rootViewProvider;

    public WorksListPresenter_Factory(Provider<WorksListContract$Model> provider, Provider<WorksListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public WorksListPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static WorksListPresenter provideInstance(Provider<WorksListContract$Model> provider, Provider<WorksListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter worksListPresenter = new WorksListPresenter((WorksListContract$Model) provider.get(), (WorksListContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(worksListPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(worksListPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(worksListPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(worksListPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(worksListPresenter, (IRepositoryManager) provider7.get());
        return worksListPresenter;
    }

    public static WorksListPresenter_Factory create(Provider<WorksListContract$Model> provider, Provider<WorksListContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new WorksListPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static WorksListPresenter newWorksListPresenter(WorksListContract$Model worksListContract$Model, WorksListContract$View worksListContract$View) {
        return new WorksListPresenter(worksListContract$Model, worksListContract$View);
    }
}
