package com.seven.movie.live.p090di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.live.mvp.contract.ChargePayContract;
import com.seven.movie.live.mvp.model.ChargePayModel;
import com.seven.movie.live.mvp.model.ChargePayModel_Factory;
import com.seven.movie.live.mvp.p091ui.activity.ChargePayActivity;
import com.seven.movie.live.mvp.presenter.ChargePayPresenter;
import com.seven.movie.live.mvp.presenter.ChargePayPresenter_Factory;
import com.seven.movie.live.p090di.component.ChargePayComponent;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.live.di.component.DaggerChargePayComponent */
/* loaded from: classes13.dex */
public final class DaggerChargePayComponent implements ChargePayComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<ChargePayModel> chargePayModelProvider;
    private Provider<ChargePayPresenter> chargePayPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<ChargePayContract.View> viewProvider;

    private DaggerChargePayComponent(Builder builder) {
        initialize(builder);
    }

    public static ChargePayComponent.Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.chargePayModelProvider = DoubleCheck.provider(ChargePayModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.viewProvider = InstanceFactory.create(builder.view);
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.chargePayPresenterProvider = DoubleCheck.provider(ChargePayPresenter_Factory.create(this.chargePayModelProvider, this.viewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.live.p090di.component.ChargePayComponent
    public void inject(ChargePayActivity chargePayActivity) {
        injectChargePayActivity(chargePayActivity);
    }

    private ChargePayActivity injectChargePayActivity(ChargePayActivity chargePayActivity) {
        BaseActivity_MembersInjector.injectMPresenter(chargePayActivity, this.chargePayPresenterProvider.get());
        return chargePayActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.live.di.component.DaggerChargePayComponent$Builder */
    /* loaded from: classes13.dex */
    public static final class Builder implements ChargePayComponent.Builder {
        private AppComponent appComponent;
        private ChargePayContract.View view;

        private Builder() {
        }

        @Override // com.seven.movie.live.p090di.component.ChargePayComponent.Builder
        public ChargePayComponent build() {
            if (this.appComponent == null) {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            } else if (this.view != null) {
                return new DaggerChargePayComponent(this);
            } else {
                throw new IllegalStateException(ChargePayContract.View.class.getCanonicalName() + " must be set");
            }
        }

        @Override // com.seven.movie.live.p090di.component.ChargePayComponent.Builder
        public Builder view(ChargePayContract.View view) {
            this.view = (ChargePayContract.View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // com.seven.movie.live.p090di.component.ChargePayComponent.Builder
        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.live.di.component.DaggerChargePayComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.live.di.component.DaggerChargePayComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.live.di.component.DaggerChargePayComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.live.di.component.DaggerChargePayComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.live.di.component.DaggerChargePayComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.live.di.component.DaggerChargePayComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes13.dex */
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
