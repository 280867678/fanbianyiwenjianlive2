package com.seven.movie.pay.p096di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.pay.mvp.contract.BindUsdtContract;
import com.seven.movie.pay.mvp.model.BindUsdtModel;
import com.seven.movie.pay.mvp.model.BindUsdtModel_Factory;
import com.seven.movie.pay.mvp.p097ui.fragment.BindUsdtFragment;
import com.seven.movie.pay.mvp.presenter.BindUsdtPresenter;
import com.seven.movie.pay.mvp.presenter.BindUsdtPresenter_Factory;
import com.seven.movie.pay.p096di.module.BindUsdtModule;
import com.seven.movie.pay.p096di.module.BindUsdtModule_ProvideBindUsdtModelFactory;
import com.seven.movie.pay.p096di.module.BindUsdtModule_ProvideBindUsdtViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.pay.di.component.DaggerBindUsdtComponent */
/* loaded from: classes2.dex */
public final class DaggerBindUsdtComponent implements BindUsdtComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<BindUsdtModel> bindUsdtModelProvider;
    private Provider<BindUsdtPresenter> bindUsdtPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<BindUsdtContract.Model> provideBindUsdtModelProvider;
    private Provider<BindUsdtContract.View> provideBindUsdtViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerBindUsdtComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.bindUsdtModelProvider = DoubleCheck.provider(BindUsdtModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideBindUsdtModelProvider = DoubleCheck.provider(BindUsdtModule_ProvideBindUsdtModelFactory.create(builder.bindUsdtModule, this.bindUsdtModelProvider));
        this.provideBindUsdtViewProvider = DoubleCheck.provider(BindUsdtModule_ProvideBindUsdtViewFactory.create(builder.bindUsdtModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.bindUsdtPresenterProvider = DoubleCheck.provider(BindUsdtPresenter_Factory.create(this.provideBindUsdtModelProvider, this.provideBindUsdtViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.pay.p096di.component.BindUsdtComponent
    public void inject(BindUsdtFragment bindUsdtFragment) {
        injectBindUsdtFragment(bindUsdtFragment);
    }

    private BindUsdtFragment injectBindUsdtFragment(BindUsdtFragment bindUsdtFragment) {
        BaseFragment_MembersInjector.injectMPresenter(bindUsdtFragment, this.bindUsdtPresenterProvider.get());
        return bindUsdtFragment;
    }

    /* renamed from: com.seven.movie.pay.di.component.DaggerBindUsdtComponent$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private BindUsdtModule bindUsdtModule;

        private Builder() {
        }

        public BindUsdtComponent build() {
            if (this.bindUsdtModule == null) {
                throw new IllegalStateException(BindUsdtModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerBindUsdtComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder bindUsdtModule(BindUsdtModule bindUsdtModule) {
            this.bindUsdtModule = (BindUsdtModule) Preconditions.checkNotNull(bindUsdtModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindUsdtComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes2.dex */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindUsdtComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes2.dex */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindUsdtComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes2.dex */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindUsdtComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes2.dex */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindUsdtComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes2.dex */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindUsdtComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes2.dex */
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
