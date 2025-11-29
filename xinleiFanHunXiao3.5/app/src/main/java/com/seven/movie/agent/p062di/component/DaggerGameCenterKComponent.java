package com.seven.movie.agent.p062di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.agent.mvp.contract.GameCenterKContract;
import com.seven.movie.agent.mvp.model.GameCenterKModel;
import com.seven.movie.agent.mvp.model.GameCenterKModel_Factory;
import com.seven.movie.agent.mvp.p063ui.fragment.GameCenterKFragment;
import com.seven.movie.agent.mvp.presenter.GameCenterKPresenter;
import com.seven.movie.agent.mvp.presenter.GameCenterKPresenter_Factory;
import com.seven.movie.agent.p062di.module.GameCenterKModule;
import com.seven.movie.agent.p062di.module.GameCenterKModule_ProvideGameCenterKModelFactory;
import com.seven.movie.agent.p062di.module.GameCenterKModule_ProvideGameCenterKViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.agent.di.component.DaggerGameCenterKComponent */
/* loaded from: classes9.dex */
public final class DaggerGameCenterKComponent implements GameCenterKComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<GameCenterKModel> gameCenterKModelProvider;
    private Provider<GameCenterKPresenter> gameCenterKPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<GameCenterKContract.Model> provideGameCenterKModelProvider;
    private Provider<GameCenterKContract.View> provideGameCenterKViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerGameCenterKComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.gameCenterKModelProvider = DoubleCheck.provider(GameCenterKModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideGameCenterKModelProvider = DoubleCheck.provider(GameCenterKModule_ProvideGameCenterKModelFactory.create(builder.gameCenterKModule, this.gameCenterKModelProvider));
        this.provideGameCenterKViewProvider = DoubleCheck.provider(GameCenterKModule_ProvideGameCenterKViewFactory.create(builder.gameCenterKModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.gameCenterKPresenterProvider = DoubleCheck.provider(GameCenterKPresenter_Factory.create(this.provideGameCenterKModelProvider, this.provideGameCenterKViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.agent.p062di.component.GameCenterKComponent
    public void inject(GameCenterKFragment gameCenterKFragment) {
        injectGameCenterKFragment(gameCenterKFragment);
    }

    private GameCenterKFragment injectGameCenterKFragment(GameCenterKFragment gameCenterKFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterKFragment, this.gameCenterKPresenterProvider.get());
        return gameCenterKFragment;
    }

    /* renamed from: com.seven.movie.agent.di.component.DaggerGameCenterKComponent$Builder */
    /* loaded from: classes9.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private GameCenterKModule gameCenterKModule;

        private Builder() {
        }

        public GameCenterKComponent build() {
            if (this.gameCenterKModule == null) {
                throw new IllegalStateException(GameCenterKModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerGameCenterKComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder gameCenterKModule(GameCenterKModule gameCenterKModule) {
            this.gameCenterKModule = (GameCenterKModule) Preconditions.checkNotNull(gameCenterKModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.agent.di.component.DaggerGameCenterKComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.agent.di.component.DaggerGameCenterKComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.agent.di.component.DaggerGameCenterKComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.agent.di.component.DaggerGameCenterKComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.agent.di.component.DaggerGameCenterKComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.agent.di.component.DaggerGameCenterKComponent$com_jess_arms_di_component_AppComponent_appManager */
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
