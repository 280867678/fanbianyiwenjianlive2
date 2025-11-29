package com.seven.movie.agent.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.agent.mvp.contract.AgentMakeMoneyIntroContract;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes9.dex */
public final class AgentMakeMoneyIntroPresenter_Factory implements Factory<AgentMakeMoneyIntroPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<AgentMakeMoneyIntroContract.Model> modelProvider;
    private final Provider<AgentMakeMoneyIntroContract.View> rootViewProvider;

    public AgentMakeMoneyIntroPresenter_Factory(Provider<AgentMakeMoneyIntroContract.Model> provider, Provider<AgentMakeMoneyIntroContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public AgentMakeMoneyIntroPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static AgentMakeMoneyIntroPresenter provideInstance(Provider<AgentMakeMoneyIntroContract.Model> provider, Provider<AgentMakeMoneyIntroContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        AgentMakeMoneyIntroPresenter agentMakeMoneyIntroPresenter = new AgentMakeMoneyIntroPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(agentMakeMoneyIntroPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(agentMakeMoneyIntroPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(agentMakeMoneyIntroPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(agentMakeMoneyIntroPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(agentMakeMoneyIntroPresenter, provider7.get());
        return agentMakeMoneyIntroPresenter;
    }

    public static AgentMakeMoneyIntroPresenter_Factory create(Provider<AgentMakeMoneyIntroContract.Model> provider, Provider<AgentMakeMoneyIntroContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new AgentMakeMoneyIntroPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static AgentMakeMoneyIntroPresenter newAgentMakeMoneyIntroPresenter(AgentMakeMoneyIntroContract.Model model, AgentMakeMoneyIntroContract.View view) {
        return new AgentMakeMoneyIntroPresenter(model, view);
    }
}
