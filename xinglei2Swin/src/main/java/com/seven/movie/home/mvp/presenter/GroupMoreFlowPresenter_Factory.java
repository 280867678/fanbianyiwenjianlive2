package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.GroupMoreFlowContract$Model;
import com.seven.movie.home.mvp.contract.GroupMoreFlowContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class GroupMoreFlowPresenter_Factory implements Factory<GroupMoreFlowPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<GroupMoreFlowContract$Model> modelProvider;
    private final Provider<GroupMoreFlowContract$View> rootViewProvider;

    public GroupMoreFlowPresenter_Factory(Provider<GroupMoreFlowContract$Model> provider, Provider<GroupMoreFlowContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public GroupMoreFlowPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static GroupMoreFlowPresenter provideInstance(Provider<GroupMoreFlowContract$Model> provider, Provider<GroupMoreFlowContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter groupMoreFlowPresenter = new GroupMoreFlowPresenter((GroupMoreFlowContract$Model) provider.get(), (GroupMoreFlowContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(groupMoreFlowPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(groupMoreFlowPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(groupMoreFlowPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(groupMoreFlowPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(groupMoreFlowPresenter, (IRepositoryManager) provider7.get());
        return groupMoreFlowPresenter;
    }

    public static GroupMoreFlowPresenter_Factory create(Provider<GroupMoreFlowContract$Model> provider, Provider<GroupMoreFlowContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new GroupMoreFlowPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static GroupMoreFlowPresenter newGroupMoreFlowPresenter(GroupMoreFlowContract$Model groupMoreFlowContract$Model, GroupMoreFlowContract$View groupMoreFlowContract$View) {
        return new GroupMoreFlowPresenter(groupMoreFlowContract$Model, groupMoreFlowContract$View);
    }
}
