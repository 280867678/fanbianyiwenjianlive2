package com.seven.movie.uploadfilm.p110di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.uploadfilm.mvp.contract.UploadTipsPcContract;
import com.seven.movie.uploadfilm.mvp.model.UploadTipsPcModel;
import com.seven.movie.uploadfilm.mvp.model.UploadTipsPcModel_Factory;
import com.seven.movie.uploadfilm.mvp.p111ui.activity.UploadTipsPcActivity;
import com.seven.movie.uploadfilm.mvp.presenter.UploadTipsPcPresenter;
import com.seven.movie.uploadfilm.mvp.presenter.UploadTipsPcPresenter_Factory;
import com.seven.movie.uploadfilm.p110di.module.UploadTipsPcModule;
import com.seven.movie.uploadfilm.p110di.module.UploadTipsPcModule_ProvideUploadTipsPcModelFactory;
import com.seven.movie.uploadfilm.p110di.module.UploadTipsPcModule_ProvideUploadTipsPcViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsPcComponent */
/* loaded from: classes5.dex */
public final class DaggerUploadTipsPcComponent implements UploadTipsPcComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<UploadTipsPcContract.Model> provideUploadTipsPcModelProvider;
    private Provider<UploadTipsPcContract.View> provideUploadTipsPcViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<UploadTipsPcModel> uploadTipsPcModelProvider;
    private Provider<UploadTipsPcPresenter> uploadTipsPcPresenterProvider;

    private DaggerUploadTipsPcComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.uploadTipsPcModelProvider = DoubleCheck.provider(UploadTipsPcModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideUploadTipsPcModelProvider = DoubleCheck.provider(UploadTipsPcModule_ProvideUploadTipsPcModelFactory.create(builder.uploadTipsPcModule, this.uploadTipsPcModelProvider));
        this.provideUploadTipsPcViewProvider = DoubleCheck.provider(UploadTipsPcModule_ProvideUploadTipsPcViewFactory.create(builder.uploadTipsPcModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.uploadTipsPcPresenterProvider = DoubleCheck.provider(UploadTipsPcPresenter_Factory.create(this.provideUploadTipsPcModelProvider, this.provideUploadTipsPcViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.uploadfilm.p110di.component.UploadTipsPcComponent
    public void inject(UploadTipsPcActivity uploadTipsPcActivity) {
        injectUploadTipsPcActivity(uploadTipsPcActivity);
    }

    private UploadTipsPcActivity injectUploadTipsPcActivity(UploadTipsPcActivity uploadTipsPcActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadTipsPcActivity, this.uploadTipsPcPresenterProvider.get());
        return uploadTipsPcActivity;
    }

    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsPcComponent$Builder */
    /* loaded from: classes5.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private UploadTipsPcModule uploadTipsPcModule;

        private Builder() {
        }

        public UploadTipsPcComponent build() {
            if (this.uploadTipsPcModule == null) {
                throw new IllegalStateException(UploadTipsPcModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerUploadTipsPcComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder uploadTipsPcModule(UploadTipsPcModule uploadTipsPcModule) {
            this.uploadTipsPcModule = (UploadTipsPcModule) Preconditions.checkNotNull(uploadTipsPcModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsPcComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsPcComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsPcComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsPcComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsPcComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.uploadfilm.di.component.DaggerUploadTipsPcComponent$com_jess_arms_di_component_AppComponent_appManager */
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
