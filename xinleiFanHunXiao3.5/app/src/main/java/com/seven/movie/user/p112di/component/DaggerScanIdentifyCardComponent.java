package com.seven.movie.user.p112di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.user.mvp.contract.ScanIdentifyCardContract;
import com.seven.movie.user.mvp.model.ScanIdentifyCardModel;
import com.seven.movie.user.mvp.model.ScanIdentifyCardModel_Factory;
import com.seven.movie.user.mvp.p113ui.activity.ScanIdentifyCardActivity;
import com.seven.movie.user.mvp.presenter.ScanIdentifyCardPresenter;
import com.seven.movie.user.mvp.presenter.ScanIdentifyCardPresenter_Factory;
import com.seven.movie.user.p112di.module.ScanIdentifyCardModule;
import com.seven.movie.user.p112di.module.ScanIdentifyCardModule_ProvideScanIdentifyCardModelFactory;
import com.seven.movie.user.p112di.module.ScanIdentifyCardModule_ProvideScanIdentifyCardViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.user.di.component.DaggerScanIdentifyCardComponent */
/* loaded from: classes6.dex */
public final class DaggerScanIdentifyCardComponent implements ScanIdentifyCardComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<ScanIdentifyCardContract.Model> provideScanIdentifyCardModelProvider;
    private Provider<ScanIdentifyCardContract.View> provideScanIdentifyCardViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<ScanIdentifyCardModel> scanIdentifyCardModelProvider;
    private Provider<ScanIdentifyCardPresenter> scanIdentifyCardPresenterProvider;

    private DaggerScanIdentifyCardComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.scanIdentifyCardModelProvider = DoubleCheck.provider(ScanIdentifyCardModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideScanIdentifyCardModelProvider = DoubleCheck.provider(ScanIdentifyCardModule_ProvideScanIdentifyCardModelFactory.create(builder.scanIdentifyCardModule, this.scanIdentifyCardModelProvider));
        this.provideScanIdentifyCardViewProvider = DoubleCheck.provider(ScanIdentifyCardModule_ProvideScanIdentifyCardViewFactory.create(builder.scanIdentifyCardModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.scanIdentifyCardPresenterProvider = DoubleCheck.provider(ScanIdentifyCardPresenter_Factory.create(this.provideScanIdentifyCardModelProvider, this.provideScanIdentifyCardViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.user.p112di.component.ScanIdentifyCardComponent
    public void inject(ScanIdentifyCardActivity scanIdentifyCardActivity) {
        injectScanIdentifyCardActivity(scanIdentifyCardActivity);
    }

    private ScanIdentifyCardActivity injectScanIdentifyCardActivity(ScanIdentifyCardActivity scanIdentifyCardActivity) {
        BaseActivity_MembersInjector.injectMPresenter(scanIdentifyCardActivity, this.scanIdentifyCardPresenterProvider.get());
        return scanIdentifyCardActivity;
    }

    /* renamed from: com.seven.movie.user.di.component.DaggerScanIdentifyCardComponent$Builder */
    /* loaded from: classes6.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private ScanIdentifyCardModule scanIdentifyCardModule;

        private Builder() {
        }

        public ScanIdentifyCardComponent build() {
            if (this.scanIdentifyCardModule == null) {
                throw new IllegalStateException(ScanIdentifyCardModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerScanIdentifyCardComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder scanIdentifyCardModule(ScanIdentifyCardModule scanIdentifyCardModule) {
            this.scanIdentifyCardModule = (ScanIdentifyCardModule) Preconditions.checkNotNull(scanIdentifyCardModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.user.di.component.DaggerScanIdentifyCardComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerScanIdentifyCardComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerScanIdentifyCardComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerScanIdentifyCardComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerScanIdentifyCardComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerScanIdentifyCardComponent$com_jess_arms_di_component_AppComponent_appManager */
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
