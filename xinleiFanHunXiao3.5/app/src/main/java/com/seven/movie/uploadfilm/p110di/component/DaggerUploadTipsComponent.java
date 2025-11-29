package com.seven.movie.uploadfilm.p110di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.uploadfilm.mvp.contract.UploadTipsContract;
import com.seven.movie.uploadfilm.mvp.model.UploadTipsModel;
import com.seven.movie.uploadfilm.mvp.model.UploadTipsModel_Factory;
import com.seven.movie.uploadfilm.mvp.p111ui.activity.UploadTipsActivity;
import com.seven.movie.uploadfilm.mvp.presenter.UploadTipsPresenter;
import com.seven.movie.uploadfilm.mvp.presenter.UploadTipsPresenter_Factory;
import com.seven.movie.uploadfilm.p110di.module.UploadTipsModule;
import com.seven.movie.uploadfilm.p110di.module.UploadTipsModule_ProvideUploadTipsModelFactory;
import com.seven.movie.uploadfilm.p110di.module.UploadTipsModule_ProvideUploadTipsViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsComponent */
/* loaded from: classes5.dex */
public final class DaggerUploadTipsComponent implements UploadTipsComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<UploadTipsContract.Model> provideUploadTipsModelProvider;
    private Provider<UploadTipsContract.View> provideUploadTipsViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<UploadTipsModel> uploadTipsModelProvider;
    private Provider<UploadTipsPresenter> uploadTipsPresenterProvider;

    private DaggerUploadTipsComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.uploadTipsModelProvider = DoubleCheck.provider(UploadTipsModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideUploadTipsModelProvider = DoubleCheck.provider(UploadTipsModule_ProvideUploadTipsModelFactory.create(builder.uploadTipsModule, this.uploadTipsModelProvider));
        this.provideUploadTipsViewProvider = DoubleCheck.provider(UploadTipsModule_ProvideUploadTipsViewFactory.create(builder.uploadTipsModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.uploadTipsPresenterProvider = DoubleCheck.provider(UploadTipsPresenter_Factory.create(this.provideUploadTipsModelProvider, this.provideUploadTipsViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.uploadfilm.p110di.component.UploadTipsComponent
    public void inject(UploadTipsActivity uploadTipsActivity) {
        injectUploadTipsActivity(uploadTipsActivity);
    }

    private UploadTipsActivity injectUploadTipsActivity(UploadTipsActivity uploadTipsActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadTipsActivity, this.uploadTipsPresenterProvider.get());
        return uploadTipsActivity;
    }

    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsComponent$Builder */
    /* loaded from: classes5.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private UploadTipsModule uploadTipsModule;

        private Builder() {
        }

        public UploadTipsComponent build() {
            if (this.uploadTipsModule == null) {
                throw new IllegalStateException(UploadTipsModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerUploadTipsComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder uploadTipsModule(UploadTipsModule uploadTipsModule) {
            this.uploadTipsModule = (UploadTipsModule) Preconditions.checkNotNull(uploadTipsModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes5.dex */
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
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes5.dex */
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
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes5.dex */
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
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes5.dex */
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
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes5.dex */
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
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes5.dex */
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
