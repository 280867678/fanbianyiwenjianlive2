package com.seven.movie.pay.p096di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.pay.mvp.contract.WalletWithdrawTipsContract;
import com.seven.movie.pay.mvp.model.WalletWithdrawTipsModel;
import com.seven.movie.pay.mvp.model.WalletWithdrawTipsModel_Factory;
import com.seven.movie.pay.mvp.p097ui.activity.WalletWithdrawTipsActivity;
import com.seven.movie.pay.mvp.presenter.WalletWithdrawTipsPresenter;
import com.seven.movie.pay.mvp.presenter.WalletWithdrawTipsPresenter_Factory;
import com.seven.movie.pay.p096di.module.WalletWithdrawTipsModule;
import com.seven.movie.pay.p096di.module.WalletWithdrawTipsModule_ProvideWalletWithdrawTipsModelFactory;
import com.seven.movie.pay.p096di.module.WalletWithdrawTipsModule_ProvideWalletWithdrawTipsViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.pay.di.component.DaggerWalletWithdrawTipsComponent */
/* loaded from: classes2.dex */
public final class DaggerWalletWithdrawTipsComponent implements WalletWithdrawTipsComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<WalletWithdrawTipsContract.Model> provideWalletWithdrawTipsModelProvider;
    private Provider<WalletWithdrawTipsContract.View> provideWalletWithdrawTipsViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<WalletWithdrawTipsModel> walletWithdrawTipsModelProvider;
    private Provider<WalletWithdrawTipsPresenter> walletWithdrawTipsPresenterProvider;

    private DaggerWalletWithdrawTipsComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.walletWithdrawTipsModelProvider = DoubleCheck.provider(WalletWithdrawTipsModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideWalletWithdrawTipsModelProvider = DoubleCheck.provider(WalletWithdrawTipsModule_ProvideWalletWithdrawTipsModelFactory.create(builder.walletWithdrawTipsModule, this.walletWithdrawTipsModelProvider));
        this.provideWalletWithdrawTipsViewProvider = DoubleCheck.provider(WalletWithdrawTipsModule_ProvideWalletWithdrawTipsViewFactory.create(builder.walletWithdrawTipsModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.walletWithdrawTipsPresenterProvider = DoubleCheck.provider(WalletWithdrawTipsPresenter_Factory.create(this.provideWalletWithdrawTipsModelProvider, this.provideWalletWithdrawTipsViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.pay.p096di.component.WalletWithdrawTipsComponent
    public void inject(WalletWithdrawTipsActivity walletWithdrawTipsActivity) {
        injectWalletWithdrawTipsActivity(walletWithdrawTipsActivity);
    }

    private WalletWithdrawTipsActivity injectWalletWithdrawTipsActivity(WalletWithdrawTipsActivity walletWithdrawTipsActivity) {
        BaseActivity_MembersInjector.injectMPresenter(walletWithdrawTipsActivity, this.walletWithdrawTipsPresenterProvider.get());
        return walletWithdrawTipsActivity;
    }

    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletWithdrawTipsComponent$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private WalletWithdrawTipsModule walletWithdrawTipsModule;

        private Builder() {
        }

        public WalletWithdrawTipsComponent build() {
            if (this.walletWithdrawTipsModule == null) {
                throw new IllegalStateException(WalletWithdrawTipsModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerWalletWithdrawTipsComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder walletWithdrawTipsModule(WalletWithdrawTipsModule walletWithdrawTipsModule) {
            this.walletWithdrawTipsModule = (WalletWithdrawTipsModule) Preconditions.checkNotNull(walletWithdrawTipsModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletWithdrawTipsComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletWithdrawTipsComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletWithdrawTipsComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletWithdrawTipsComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletWithdrawTipsComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.pay.di.component.DaggerWalletWithdrawTipsComponent$com_jess_arms_di_component_AppComponent_appManager */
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
