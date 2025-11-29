package com.seven.movie.game.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.game.di.module.GameCenterHorizontalModule;
import com.seven.movie.game.di.module.GameCenterHorizontalModule_ProvideGameCenterHorizontalModelFactory;
import com.seven.movie.game.di.module.GameCenterHorizontalModule_ProvideGameCenterHorizontalViewFactory;
import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract;
import com.seven.movie.game.mvp.model.GameCenterHorizontalModel;
import com.seven.movie.game.mvp.model.GameCenterHorizontalModel_Factory;
import com.seven.movie.game.mvp.presenter.GameCenterHorizontalPresenter;
import com.seven.movie.game.mvp.presenter.GameCenterHorizontalPresenter_Factory;
import com.seven.movie.game.mvp.ui.activity.GameCenterHorizontalActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes12.dex */
public final class DaggerGameCenterHorizontalComponent implements GameCenterHorizontalComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<GameCenterHorizontalModel> gameCenterHorizontalModelProvider;
    private Provider<GameCenterHorizontalPresenter> gameCenterHorizontalPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<GameCenterHorizontalContract.Model> provideGameCenterHorizontalModelProvider;
    private Provider<GameCenterHorizontalContract.View> provideGameCenterHorizontalViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerGameCenterHorizontalComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.gameCenterHorizontalModelProvider = DoubleCheck.provider(GameCenterHorizontalModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideGameCenterHorizontalModelProvider = DoubleCheck.provider(GameCenterHorizontalModule_ProvideGameCenterHorizontalModelFactory.create(builder.gameCenterHorizontalModule, this.gameCenterHorizontalModelProvider));
        this.provideGameCenterHorizontalViewProvider = DoubleCheck.provider(GameCenterHorizontalModule_ProvideGameCenterHorizontalViewFactory.create(builder.gameCenterHorizontalModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.gameCenterHorizontalPresenterProvider = DoubleCheck.provider(GameCenterHorizontalPresenter_Factory.create(this.provideGameCenterHorizontalModelProvider, this.provideGameCenterHorizontalViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.game.di.component.GameCenterHorizontalComponent
    public void inject(GameCenterHorizontalActivity gameCenterHorizontalActivity) {
        injectGameCenterHorizontalActivity(gameCenterHorizontalActivity);
    }

    private GameCenterHorizontalActivity injectGameCenterHorizontalActivity(GameCenterHorizontalActivity gameCenterHorizontalActivity) {
        BaseActivity_MembersInjector.injectMPresenter(gameCenterHorizontalActivity, this.gameCenterHorizontalPresenterProvider.get());
        return gameCenterHorizontalActivity;
    }

    /* loaded from: classes11.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private GameCenterHorizontalModule gameCenterHorizontalModule;

        private Builder() {
        }

        public GameCenterHorizontalComponent build() {
            if (this.gameCenterHorizontalModule == null) {
                throw new IllegalStateException(GameCenterHorizontalModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerGameCenterHorizontalComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder gameCenterHorizontalModule(GameCenterHorizontalModule gameCenterHorizontalModule) {
            this.gameCenterHorizontalModule = (GameCenterHorizontalModule) Preconditions.checkNotNull(gameCenterHorizontalModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes12.dex */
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
    /* loaded from: classes12.dex */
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
    /* loaded from: classes12.dex */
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
    /* loaded from: classes12.dex */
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
    /* loaded from: classes12.dex */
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
    /* loaded from: classes12.dex */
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
