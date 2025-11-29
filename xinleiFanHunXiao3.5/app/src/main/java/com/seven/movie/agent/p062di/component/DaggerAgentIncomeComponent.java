package com.seven.movie.agent.p062di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.agent.mvp.contract.AgentIncomeContract;
import com.seven.movie.agent.mvp.model.AgentIncomeModel;
import com.seven.movie.agent.mvp.model.AgentIncomeModel_Factory;
import com.seven.movie.agent.mvp.p063ui.activity.AgentIncomeActivity;
import com.seven.movie.agent.mvp.presenter.AgentIncomePresenter;
import com.seven.movie.agent.mvp.presenter.AgentIncomePresenter_Factory;
import com.seven.movie.agent.p062di.module.AgentIncomeModule;
import com.seven.movie.agent.p062di.module.AgentIncomeModule_ProvideAgentIncomeModelFactory;
import com.seven.movie.agent.p062di.module.AgentIncomeModule_ProvideAgentIncomeViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.agent.di.component.DaggerAgentIncomeComponent */
/* loaded from: classes9.dex */
public final class DaggerAgentIncomeComponent implements AgentIncomeComponent {
    private Provider<AgentIncomeModel> agentIncomeModelProvider;
    private Provider<AgentIncomePresenter> agentIncomePresenterProvider;
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<AgentIncomeContract.Model> provideAgentIncomeModelProvider;
    private Provider<AgentIncomeContract.View> provideAgentIncomeViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerAgentIncomeComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.agentIncomeModelProvider = DoubleCheck.provider(AgentIncomeModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideAgentIncomeModelProvider = DoubleCheck.provider(AgentIncomeModule_ProvideAgentIncomeModelFactory.create(builder.agentIncomeModule, this.agentIncomeModelProvider));
        this.provideAgentIncomeViewProvider = DoubleCheck.provider(AgentIncomeModule_ProvideAgentIncomeViewFactory.create(builder.agentIncomeModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.agentIncomePresenterProvider = DoubleCheck.provider(AgentIncomePresenter_Factory.create(this.provideAgentIncomeModelProvider, this.provideAgentIncomeViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.agent.p062di.component.AgentIncomeComponent
    public void inject(AgentIncomeActivity agentIncomeActivity) {
        injectAgentIncomeActivity(agentIncomeActivity);
    }

    private AgentIncomeActivity injectAgentIncomeActivity(AgentIncomeActivity agentIncomeActivity) {
        BaseActivity_MembersInjector.injectMPresenter(agentIncomeActivity, this.agentIncomePresenterProvider.get());
        return agentIncomeActivity;
    }

    /* renamed from: com.seven.movie.agent.di.component.DaggerAgentIncomeComponent$Builder */
    /* loaded from: classes9.dex */
    public static final class Builder {
        private AgentIncomeModule agentIncomeModule;
        private AppComponent appComponent;

        private Builder() {
        }

        public AgentIncomeComponent build() {
            if (this.agentIncomeModule == null) {
                throw new IllegalStateException(AgentIncomeModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerAgentIncomeComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder agentIncomeModule(AgentIncomeModule agentIncomeModule) {
            this.agentIncomeModule = (AgentIncomeModule) Preconditions.checkNotNull(agentIncomeModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.agent.di.component.DaggerAgentIncomeComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes9.dex */
    public static class com_jess_arms_di_component_AppComponent_repositoryManager implements Provider<IRepositoryManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_repositoryManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public IRepositoryManager get() {
            return (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.agent.di.component.DaggerAgentIncomeComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes9.dex */
    public static class com_jess_arms_di_component_AppComponent_gson implements Provider<Gson> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_gson(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public Gson get() {
            return (Gson) Preconditions.checkNotNull(this.appComponent.gson(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.agent.di.component.DaggerAgentIncomeComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes9.dex */
    public static class com_jess_arms_di_component_AppComponent_application implements Provider<Application> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_application(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public Application get() {
            return (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.agent.di.component.DaggerAgentIncomeComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes9.dex */
    public static class com_jess_arms_di_component_AppComponent_rxErrorHandler implements Provider<RxErrorHandler> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_rxErrorHandler(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        @Override // javax.inject.Provider
        public RxErrorHandler get() {
            return (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.agent.di.component.DaggerAgentIncomeComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes9.dex */
    public static class com_jess_arms_di_component_AppComponent_imageLoader implements Provider<ImageLoader> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_imageLoader(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public ImageLoader get() {
            return (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.agent.di.component.DaggerAgentIncomeComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes9.dex */
    public static class com_jess_arms_di_component_AppComponent_appManager implements Provider<AppManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_appManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public AppManager get() {
            return (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), "Cannot return null from a non-@Nullable component method");
        }
    }
}
