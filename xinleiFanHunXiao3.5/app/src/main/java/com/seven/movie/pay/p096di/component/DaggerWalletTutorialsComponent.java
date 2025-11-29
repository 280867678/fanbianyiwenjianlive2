package com.seven.movie.pay.p096di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.pay.mvp.contract.WalletTutorialsContract;
import com.seven.movie.pay.mvp.model.WalletTutorialsModel;
import com.seven.movie.pay.mvp.model.WalletTutorialsModel_Factory;
import com.seven.movie.pay.mvp.p097ui.activity.WalletTutorialsActivity;
import com.seven.movie.pay.mvp.presenter.WalletTutorialsPresenter;
import com.seven.movie.pay.mvp.presenter.WalletTutorialsPresenter_Factory;
import com.seven.movie.pay.p096di.module.WalletTutorialsModule;
import com.seven.movie.pay.p096di.module.WalletTutorialsModule_ProvideWalletTutorialsModelFactory;
import com.seven.movie.pay.p096di.module.WalletTutorialsModule_ProvideWalletTutorialsViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.pay.di.component.DaggerWalletTutorialsComponent */
/* loaded from: classes2.dex */
public final class DaggerWalletTutorialsComponent implements WalletTutorialsComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<WalletTutorialsContract.Model> provideWalletTutorialsModelProvider;
    private Provider<WalletTutorialsContract.View> provideWalletTutorialsViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<WalletTutorialsModel> walletTutorialsModelProvider;
    private Provider<WalletTutorialsPresenter> walletTutorialsPresenterProvider;

    private DaggerWalletTutorialsComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.walletTutorialsModelProvider = DoubleCheck.provider(WalletTutorialsModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideWalletTutorialsModelProvider = DoubleCheck.provider(WalletTutorialsModule_ProvideWalletTutorialsModelFactory.create(builder.walletTutorialsModule, this.walletTutorialsModelProvider));
        this.provideWalletTutorialsViewProvider = DoubleCheck.provider(WalletTutorialsModule_ProvideWalletTutorialsViewFactory.create(builder.walletTutorialsModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.walletTutorialsPresenterProvider = DoubleCheck.provider(WalletTutorialsPresenter_Factory.create(this.provideWalletTutorialsModelProvider, this.provideWalletTutorialsViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.pay.p096di.component.WalletTutorialsComponent
    public void inject(WalletTutorialsActivity walletTutorialsActivity) {
        injectWalletTutorialsActivity(walletTutorialsActivity);
    }

    private WalletTutorialsActivity injectWalletTutorialsActivity(WalletTutorialsActivity walletTutorialsActivity) {
        BaseActivity_MembersInjector.injectMPresenter(walletTutorialsActivity, this.walletTutorialsPresenterProvider.get());
        return walletTutorialsActivity;
    }

    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletTutorialsComponent$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private WalletTutorialsModule walletTutorialsModule;

        private Builder() {
        }

        public WalletTutorialsComponent build() {
            if (this.walletTutorialsModule == null) {
                throw new IllegalStateException(WalletTutorialsModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerWalletTutorialsComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder walletTutorialsModule(WalletTutorialsModule walletTutorialsModule) {
            this.walletTutorialsModule = (WalletTutorialsModule) Preconditions.checkNotNull(walletTutorialsModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletTutorialsComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletTutorialsComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletTutorialsComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletTutorialsComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletTutorialsComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletTutorialsComponent$com_jess_arms_di_component_AppComponent_appManager */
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
