package com.seven.movie.lvideo.p092di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.lvideo.mvp.contract.LevelCenterContract;
import com.seven.movie.lvideo.mvp.model.LevelCenterModel;
import com.seven.movie.lvideo.mvp.model.LevelCenterModel_Factory;
import com.seven.movie.lvideo.mvp.p093ui.activity.LevelCenterActivity;
import com.seven.movie.lvideo.mvp.presenter.LevelCenterPresenter;
import com.seven.movie.lvideo.mvp.presenter.LevelCenterPresenter_Factory;
import com.seven.movie.lvideo.p092di.module.LevelCenterModule;
import com.seven.movie.lvideo.p092di.module.LevelCenterModule_ProvideLevelCenterModelFactory;
import com.seven.movie.lvideo.p092di.module.LevelCenterModule_ProvideLevelCenterViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.lvideo.di.component.DaggerLevelCenterComponent */
/* loaded from: classes14.dex */
public final class DaggerLevelCenterComponent implements LevelCenterComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<LevelCenterModel> levelCenterModelProvider;
    private Provider<LevelCenterPresenter> levelCenterPresenterProvider;
    private Provider<LevelCenterContract.Model> provideLevelCenterModelProvider;
    private Provider<LevelCenterContract.View> provideLevelCenterViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerLevelCenterComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.levelCenterModelProvider = DoubleCheck.provider(LevelCenterModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideLevelCenterModelProvider = DoubleCheck.provider(LevelCenterModule_ProvideLevelCenterModelFactory.create(builder.levelCenterModule, this.levelCenterModelProvider));
        this.provideLevelCenterViewProvider = DoubleCheck.provider(LevelCenterModule_ProvideLevelCenterViewFactory.create(builder.levelCenterModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.levelCenterPresenterProvider = DoubleCheck.provider(LevelCenterPresenter_Factory.create(this.provideLevelCenterModelProvider, this.provideLevelCenterViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.lvideo.p092di.component.LevelCenterComponent
    public void inject(LevelCenterActivity levelCenterActivity) {
        injectLevelCenterActivity(levelCenterActivity);
    }

    private LevelCenterActivity injectLevelCenterActivity(LevelCenterActivity levelCenterActivity) {
        BaseActivity_MembersInjector.injectMPresenter(levelCenterActivity, this.levelCenterPresenterProvider.get());
        return levelCenterActivity;
    }

    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLevelCenterComponent$Builder */
    /* loaded from: classes14.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private LevelCenterModule levelCenterModule;

        private Builder() {
        }

        public LevelCenterComponent build() {
            if (this.levelCenterModule == null) {
                throw new IllegalStateException(LevelCenterModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerLevelCenterComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder levelCenterModule(LevelCenterModule levelCenterModule) {
            this.levelCenterModule = (LevelCenterModule) Preconditions.checkNotNull(levelCenterModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLevelCenterComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes14.dex */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLevelCenterComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes14.dex */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLevelCenterComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes14.dex */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLevelCenterComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes14.dex */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLevelCenterComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes14.dex */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLevelCenterComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes14.dex */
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
