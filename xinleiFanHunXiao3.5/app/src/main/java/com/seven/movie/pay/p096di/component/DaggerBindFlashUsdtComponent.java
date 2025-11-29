package com.seven.movie.pay.p096di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.pay.mvp.contract.BindFlashUsdtContract;
import com.seven.movie.pay.mvp.model.BindFlashUsdtModel;
import com.seven.movie.pay.mvp.model.BindFlashUsdtModel_Factory;
import com.seven.movie.pay.mvp.p097ui.fragment.BindFlashUsdtFragment;
import com.seven.movie.pay.mvp.presenter.BindFlashUsdtPresenter;
import com.seven.movie.pay.mvp.presenter.BindFlashUsdtPresenter_Factory;
import com.seven.movie.pay.p096di.module.BindFlashUsdtModule;
import com.seven.movie.pay.p096di.module.BindFlashUsdtModule_ProvideBindFlashUsdtModelFactory;
import com.seven.movie.pay.p096di.module.BindFlashUsdtModule_ProvideBindFlashUsdtViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.pay.di.component.DaggerBindFlashUsdtComponent */
/* loaded from: classes2.dex */
public final class DaggerBindFlashUsdtComponent implements BindFlashUsdtComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<BindFlashUsdtModel> bindFlashUsdtModelProvider;
    private Provider<BindFlashUsdtPresenter> bindFlashUsdtPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<BindFlashUsdtContract.Model> provideBindFlashUsdtModelProvider;
    private Provider<BindFlashUsdtContract.View> provideBindFlashUsdtViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerBindFlashUsdtComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.bindFlashUsdtModelProvider = DoubleCheck.provider(BindFlashUsdtModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideBindFlashUsdtModelProvider = DoubleCheck.provider(BindFlashUsdtModule_ProvideBindFlashUsdtModelFactory.create(builder.bindFlashUsdtModule, this.bindFlashUsdtModelProvider));
        this.provideBindFlashUsdtViewProvider = DoubleCheck.provider(BindFlashUsdtModule_ProvideBindFlashUsdtViewFactory.create(builder.bindFlashUsdtModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.bindFlashUsdtPresenterProvider = DoubleCheck.provider(BindFlashUsdtPresenter_Factory.create(this.provideBindFlashUsdtModelProvider, this.provideBindFlashUsdtViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.pay.p096di.component.BindFlashUsdtComponent
    public void inject(BindFlashUsdtFragment bindFlashUsdtFragment) {
        injectBindFlashUsdtFragment(bindFlashUsdtFragment);
    }

    private BindFlashUsdtFragment injectBindFlashUsdtFragment(BindFlashUsdtFragment bindFlashUsdtFragment) {
        BaseFragment_MembersInjector.injectMPresenter(bindFlashUsdtFragment, this.bindFlashUsdtPresenterProvider.get());
        return bindFlashUsdtFragment;
    }

    /* renamed from: com.seven.movie.pay.di.component.DaggerBindFlashUsdtComponent$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private BindFlashUsdtModule bindFlashUsdtModule;

        private Builder() {
        }

        public BindFlashUsdtComponent build() {
            if (this.bindFlashUsdtModule == null) {
                throw new IllegalStateException(BindFlashUsdtModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerBindFlashUsdtComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder bindFlashUsdtModule(BindFlashUsdtModule bindFlashUsdtModule) {
            this.bindFlashUsdtModule = (BindFlashUsdtModule) Preconditions.checkNotNull(bindFlashUsdtModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindFlashUsdtComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindFlashUsdtComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindFlashUsdtComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindFlashUsdtComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindFlashUsdtComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerBindFlashUsdtComponent$com_jess_arms_di_component_AppComponent_appManager */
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
