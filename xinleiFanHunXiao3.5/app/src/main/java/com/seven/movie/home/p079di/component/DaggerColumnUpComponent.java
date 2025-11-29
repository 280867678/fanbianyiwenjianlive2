package com.seven.movie.home.p079di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.home.mvp.contract.ColumnUpContract;
import com.seven.movie.home.mvp.model.ColumnUpModel;
import com.seven.movie.home.mvp.model.ColumnUpModel_Factory;
import com.seven.movie.home.mvp.p080ui.fragment.ColumnUpFragment;
import com.seven.movie.home.mvp.presenter.ColumnUpPresenter;
import com.seven.movie.home.mvp.presenter.ColumnUpPresenter_Factory;
import com.seven.movie.home.p079di.module.ColumnUpModule;
import com.seven.movie.home.p079di.module.ColumnUpModule_ProvideColumnUpModelFactory;
import com.seven.movie.home.p079di.module.ColumnUpModule_ProvideColumnUpViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.home.di.component.DaggerColumnUpComponent */
/* loaded from: classes12.dex */
public final class DaggerColumnUpComponent implements ColumnUpComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<ColumnUpModel> columnUpModelProvider;
    private Provider<ColumnUpPresenter> columnUpPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<ColumnUpContract.Model> provideColumnUpModelProvider;
    private Provider<ColumnUpContract.View> provideColumnUpViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerColumnUpComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.columnUpModelProvider = DoubleCheck.provider(ColumnUpModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideColumnUpModelProvider = DoubleCheck.provider(ColumnUpModule_ProvideColumnUpModelFactory.create(builder.columnUpModule, this.columnUpModelProvider));
        this.provideColumnUpViewProvider = DoubleCheck.provider(ColumnUpModule_ProvideColumnUpViewFactory.create(builder.columnUpModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.columnUpPresenterProvider = DoubleCheck.provider(ColumnUpPresenter_Factory.create(this.provideColumnUpModelProvider, this.provideColumnUpViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.home.p079di.component.ColumnUpComponent
    public void inject(ColumnUpFragment columnUpFragment) {
        injectColumnUpFragment(columnUpFragment);
    }

    private ColumnUpFragment injectColumnUpFragment(ColumnUpFragment columnUpFragment) {
        BaseFragment_MembersInjector.injectMPresenter(columnUpFragment, this.columnUpPresenterProvider.get());
        return columnUpFragment;
    }

    /* renamed from: com.seven.movie.home.di.component.DaggerColumnUpComponent$Builder */
    /* loaded from: classes12.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private ColumnUpModule columnUpModule;

        private Builder() {
        }

        public ColumnUpComponent build() {
            if (this.columnUpModule == null) {
                throw new IllegalStateException(ColumnUpModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerColumnUpComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder columnUpModule(ColumnUpModule columnUpModule) {
            this.columnUpModule = (ColumnUpModule) Preconditions.checkNotNull(columnUpModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.home.di.component.DaggerColumnUpComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.home.di.component.DaggerColumnUpComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.home.di.component.DaggerColumnUpComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.home.di.component.DaggerColumnUpComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.home.di.component.DaggerColumnUpComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.home.di.component.DaggerColumnUpComponent$com_jess_arms_di_component_AppComponent_appManager */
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
