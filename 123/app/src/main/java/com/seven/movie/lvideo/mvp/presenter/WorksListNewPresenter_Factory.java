package com.seven.movie.lvideo.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes14.dex */
public final class WorksListNewPresenter_Factory implements Factory<WorksListNewPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<WorksListNewContract.Model> modelProvider;
    private final Provider<WorksListNewContract.View> rootViewProvider;

    public WorksListNewPresenter_Factory(Provider<WorksListNewContract.Model> provider, Provider<WorksListNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public WorksListNewPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static WorksListNewPresenter provideInstance(Provider<WorksListNewContract.Model> provider, Provider<WorksListNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        WorksListNewPresenter worksListNewPresenter = new WorksListNewPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(worksListNewPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(worksListNewPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(worksListNewPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(worksListNewPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(worksListNewPresenter, provider7.get());
        return worksListNewPresenter;
    }

    public static WorksListNewPresenter_Factory create(Provider<WorksListNewContract.Model> provider, Provider<WorksListNewContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new WorksListNewPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static WorksListNewPresenter newWorksListNewPresenter(WorksListNewContract.Model model, WorksListNewContract.View view) {
        return new WorksListNewPresenter(model, view);
    }
}
