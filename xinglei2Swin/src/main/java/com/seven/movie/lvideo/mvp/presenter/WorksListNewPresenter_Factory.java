package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract$Model;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class WorksListNewPresenter_Factory implements Factory<WorksListNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<WorksListNewContract$Model> modelProvider;
    private final Provider<WorksListNewContract$View> rootViewProvider;

    public WorksListNewPresenter_Factory(Provider<WorksListNewContract$Model> provider, Provider<WorksListNewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public WorksListNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static WorksListNewPresenter provideInstance(Provider<WorksListNewContract$Model> provider, Provider<WorksListNewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter worksListNewPresenter = new WorksListNewPresenter((WorksListNewContract$Model) provider.get(), (WorksListNewContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(worksListNewPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(worksListNewPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(worksListNewPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(worksListNewPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(worksListNewPresenter, (IRepositoryManager) provider7.get());
        return worksListNewPresenter;
    }

    public static WorksListNewPresenter_Factory create(Provider<WorksListNewContract$Model> provider, Provider<WorksListNewContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new WorksListNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static WorksListNewPresenter newWorksListNewPresenter(WorksListNewContract$Model worksListNewContract$Model, WorksListNewContract$View worksListNewContract$View) {
        return new WorksListNewPresenter(worksListNewContract$Model, worksListNewContract$View);
    }
}
