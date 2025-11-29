package com.seven.movie.p084im.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.p084im.mvp.contract.WorkOrderChatContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.im.mvp.presenter.WorkOrderChatPresenter_Factory */
/* loaded from: classes13.dex */
public final class WorkOrderChatPresenter_Factory implements Factory<WorkOrderChatPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<WorkOrderChatContract.Model> modelProvider;
    private final Provider<WorkOrderChatContract.View> rootViewProvider;

    public WorkOrderChatPresenter_Factory(Provider<WorkOrderChatContract.Model> provider, Provider<WorkOrderChatContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public WorkOrderChatPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static WorkOrderChatPresenter provideInstance(Provider<WorkOrderChatContract.Model> provider, Provider<WorkOrderChatContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        WorkOrderChatPresenter workOrderChatPresenter = new WorkOrderChatPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(workOrderChatPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(workOrderChatPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(workOrderChatPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(workOrderChatPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(workOrderChatPresenter, provider7.get());
        return workOrderChatPresenter;
    }

    public static WorkOrderChatPresenter_Factory create(Provider<WorkOrderChatContract.Model> provider, Provider<WorkOrderChatContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new WorkOrderChatPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static WorkOrderChatPresenter newWorkOrderChatPresenter(WorkOrderChatContract.Model model, WorkOrderChatContract.View view) {
        return new WorkOrderChatPresenter(model, view);
    }
}
