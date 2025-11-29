package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.AgentIncomeContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class AgentIncomePresenter_Factory implements Factory<AgentIncomePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<AgentIncomeContract.Model> modelProvider;
    private final Provider<AgentIncomeContract.View> rootViewProvider;

    public AgentIncomePresenter_Factory(Provider<AgentIncomeContract.Model> provider, Provider<AgentIncomeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public AgentIncomePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static AgentIncomePresenter provideInstance(Provider<AgentIncomeContract.Model> provider, Provider<AgentIncomeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        AgentIncomePresenter agentIncomePresenter = new AgentIncomePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(agentIncomePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(agentIncomePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(agentIncomePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(agentIncomePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(agentIncomePresenter, provider7.get());
        return agentIncomePresenter;
    }

    public static AgentIncomePresenter_Factory create(Provider<AgentIncomeContract.Model> provider, Provider<AgentIncomeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new AgentIncomePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static AgentIncomePresenter newAgentIncomePresenter(AgentIncomeContract.Model model, AgentIncomeContract.View view) {
        return new AgentIncomePresenter(model, view);
    }
}
