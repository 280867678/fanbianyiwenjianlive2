package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.AgentWalletContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class AgentWalletPresenter_Factory implements Factory<AgentWalletPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<AgentWalletContract.Model> modelProvider;
    private final Provider<AgentWalletContract.View> rootViewProvider;

    public AgentWalletPresenter_Factory(Provider<AgentWalletContract.Model> provider, Provider<AgentWalletContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public AgentWalletPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static AgentWalletPresenter provideInstance(Provider<AgentWalletContract.Model> provider, Provider<AgentWalletContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        AgentWalletPresenter agentWalletPresenter = new AgentWalletPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(agentWalletPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(agentWalletPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(agentWalletPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(agentWalletPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(agentWalletPresenter, provider7.get());
        return agentWalletPresenter;
    }

    public static AgentWalletPresenter_Factory create(Provider<AgentWalletContract.Model> provider, Provider<AgentWalletContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new AgentWalletPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static AgentWalletPresenter newAgentWalletPresenter(AgentWalletContract.Model model, AgentWalletContract.View view) {
        return new AgentWalletPresenter(model, view);
    }
}
