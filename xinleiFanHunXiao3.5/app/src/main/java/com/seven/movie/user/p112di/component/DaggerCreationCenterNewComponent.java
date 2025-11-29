package com.seven.movie.user.p112di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.user.mvp.contract.CreationCenterNewContract;
import com.seven.movie.user.mvp.model.CreationCenterNewModel;
import com.seven.movie.user.mvp.model.CreationCenterNewModel_Factory;
import com.seven.movie.user.mvp.p113ui.activity.CreationCenterNewActivity;
import com.seven.movie.user.mvp.presenter.CreationCenterNewPresenter;
import com.seven.movie.user.mvp.presenter.CreationCenterNewPresenter_Factory;
import com.seven.movie.user.p112di.module.CreationCenterNewModule;
import com.seven.movie.user.p112di.module.CreationCenterNewModule_ProvideCreationCenterNewModelFactory;
import com.seven.movie.user.p112di.module.CreationCenterNewModule_ProvideCreationCenterNewViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.user.di.component.DaggerCreationCenterNewComponent */
/* loaded from: classes6.dex */
public final class DaggerCreationCenterNewComponent implements CreationCenterNewComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CreationCenterNewModel> creationCenterNewModelProvider;
    private Provider<CreationCenterNewPresenter> creationCenterNewPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CreationCenterNewContract.Model> provideCreationCenterNewModelProvider;
    private Provider<CreationCenterNewContract.View> provideCreationCenterNewViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerCreationCenterNewComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.creationCenterNewModelProvider = DoubleCheck.provider(CreationCenterNewModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCreationCenterNewModelProvider = DoubleCheck.provider(CreationCenterNewModule_ProvideCreationCenterNewModelFactory.create(builder.creationCenterNewModule, this.creationCenterNewModelProvider));
        this.provideCreationCenterNewViewProvider = DoubleCheck.provider(CreationCenterNewModule_ProvideCreationCenterNewViewFactory.create(builder.creationCenterNewModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.creationCenterNewPresenterProvider = DoubleCheck.provider(CreationCenterNewPresenter_Factory.create(this.provideCreationCenterNewModelProvider, this.provideCreationCenterNewViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.user.p112di.component.CreationCenterNewComponent
    public void inject(CreationCenterNewActivity creationCenterNewActivity) {
        injectCreationCenterNewActivity(creationCenterNewActivity);
    }

    private CreationCenterNewActivity injectCreationCenterNewActivity(CreationCenterNewActivity creationCenterNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(creationCenterNewActivity, this.creationCenterNewPresenterProvider.get());
        return creationCenterNewActivity;
    }

    /* renamed from: com.seven.movie.user.di.component.DaggerCreationCenterNewComponent$Builder */
    /* loaded from: classes6.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private CreationCenterNewModule creationCenterNewModule;

        private Builder() {
        }

        public CreationCenterNewComponent build() {
            if (this.creationCenterNewModule == null) {
                throw new IllegalStateException(CreationCenterNewModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerCreationCenterNewComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder creationCenterNewModule(CreationCenterNewModule creationCenterNewModule) {
            this.creationCenterNewModule = (CreationCenterNewModule) Preconditions.checkNotNull(creationCenterNewModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.user.di.component.DaggerCreationCenterNewComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerCreationCenterNewComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerCreationCenterNewComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerCreationCenterNewComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerCreationCenterNewComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerCreationCenterNewComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes6.dex */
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
