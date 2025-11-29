package com.seven.movie.im.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.im.mvp.contract.WorkOrderChatContract$Model;
import com.seven.movie.im.mvp.contract.WorkOrderChatContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class WorkOrderChatPresenter_Factory implements Factory<WorkOrderChatPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<WorkOrderChatContract$Model> modelProvider;
    private final Provider<WorkOrderChatContract$View> rootViewProvider;

    public WorkOrderChatPresenter_Factory(Provider<WorkOrderChatContract$Model> provider, Provider<WorkOrderChatContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public WorkOrderChatPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static WorkOrderChatPresenter provideInstance(Provider<WorkOrderChatContract$Model> provider, Provider<WorkOrderChatContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter workOrderChatPresenter = new WorkOrderChatPresenter((WorkOrderChatContract$Model) provider.get(), (WorkOrderChatContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(workOrderChatPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(workOrderChatPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(workOrderChatPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(workOrderChatPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(workOrderChatPresenter, (IRepositoryManager) provider7.get());
        return workOrderChatPresenter;
    }

    public static WorkOrderChatPresenter_Factory create(Provider<WorkOrderChatContract$Model> provider, Provider<WorkOrderChatContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new WorkOrderChatPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static WorkOrderChatPresenter newWorkOrderChatPresenter(WorkOrderChatContract$Model workOrderChatContract$Model, WorkOrderChatContract$View workOrderChatContract$View) {
        return new WorkOrderChatPresenter(workOrderChatContract$Model, workOrderChatContract$View);
    }
}
