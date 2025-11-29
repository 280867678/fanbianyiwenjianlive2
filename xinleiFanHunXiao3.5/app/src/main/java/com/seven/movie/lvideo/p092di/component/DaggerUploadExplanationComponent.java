package com.seven.movie.lvideo.p092di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.lvideo.mvp.contract.UploadExplanationContract;
import com.seven.movie.lvideo.mvp.model.UploadExplanationModel;
import com.seven.movie.lvideo.mvp.model.UploadExplanationModel_Factory;
import com.seven.movie.lvideo.mvp.p093ui.activity.UploadExplanationActivity;
import com.seven.movie.lvideo.mvp.presenter.UploadExplanationPresenter;
import com.seven.movie.lvideo.mvp.presenter.UploadExplanationPresenter_Factory;
import com.seven.movie.lvideo.p092di.module.UploadExplanationModule;
import com.seven.movie.lvideo.p092di.module.UploadExplanationModule_ProvideUploadExplanationModelFactory;
import com.seven.movie.lvideo.p092di.module.UploadExplanationModule_ProvideUploadExplanationViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.lvideo.di.component.DaggerUploadExplanationComponent */
/* loaded from: classes14.dex */
public final class DaggerUploadExplanationComponent implements UploadExplanationComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<UploadExplanationContract.Model> provideUploadExplanationModelProvider;
    private Provider<UploadExplanationContract.View> provideUploadExplanationViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<UploadExplanationModel> uploadExplanationModelProvider;
    private Provider<UploadExplanationPresenter> uploadExplanationPresenterProvider;

    private DaggerUploadExplanationComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.uploadExplanationModelProvider = DoubleCheck.provider(UploadExplanationModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideUploadExplanationModelProvider = DoubleCheck.provider(UploadExplanationModule_ProvideUploadExplanationModelFactory.create(builder.uploadExplanationModule, this.uploadExplanationModelProvider));
        this.provideUploadExplanationViewProvider = DoubleCheck.provider(UploadExplanationModule_ProvideUploadExplanationViewFactory.create(builder.uploadExplanationModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.uploadExplanationPresenterProvider = DoubleCheck.provider(UploadExplanationPresenter_Factory.create(this.provideUploadExplanationModelProvider, this.provideUploadExplanationViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.lvideo.p092di.component.UploadExplanationComponent
    public void inject(UploadExplanationActivity uploadExplanationActivity) {
        injectUploadExplanationActivity(uploadExplanationActivity);
    }

    private UploadExplanationActivity injectUploadExplanationActivity(UploadExplanationActivity uploadExplanationActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadExplanationActivity, this.uploadExplanationPresenterProvider.get());
        return uploadExplanationActivity;
    }

    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUploadExplanationComponent$Builder */
    /* loaded from: classes14.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private UploadExplanationModule uploadExplanationModule;

        private Builder() {
        }

        public UploadExplanationComponent build() {
            if (this.uploadExplanationModule == null) {
                throw new IllegalStateException(UploadExplanationModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerUploadExplanationComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder uploadExplanationModule(UploadExplanationModule uploadExplanationModule) {
            this.uploadExplanationModule = (UploadExplanationModule) Preconditions.checkNotNull(uploadExplanationModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUploadExplanationComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUploadExplanationComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUploadExplanationComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUploadExplanationComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUploadExplanationComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUploadExplanationComponent$com_jess_arms_di_component_AppComponent_appManager */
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
