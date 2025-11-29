package com.seven.movie.live.p090di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract;
import com.seven.movie.live.mvp.model.ChargeSuccessOrderModel;
import com.seven.movie.live.mvp.model.ChargeSuccessOrderModel_Factory;
import com.seven.movie.live.mvp.p091ui.activity.ChargeSuccessOrderActivity;
import com.seven.movie.live.mvp.presenter.ChargeSuccessOrderPresenter;
import com.seven.movie.live.mvp.presenter.ChargeSuccessOrderPresenter_Factory;
import com.seven.movie.live.p090di.component.ChargeSuccessOrderComponent;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.live.di.component.DaggerChargeSuccessOrderComponent */
/* loaded from: classes13.dex */
public final class DaggerChargeSuccessOrderComponent implements ChargeSuccessOrderComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<ChargeSuccessOrderModel> chargeSuccessOrderModelProvider;
    private Provider<ChargeSuccessOrderPresenter> chargeSuccessOrderPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<ChargeSuccessOrderContract.View> viewProvider;

    private DaggerChargeSuccessOrderComponent(Builder builder) {
        initialize(builder);
    }

    public static ChargeSuccessOrderComponent.Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.chargeSuccessOrderModelProvider = DoubleCheck.provider(ChargeSuccessOrderModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.viewProvider = InstanceFactory.create(builder.view);
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.chargeSuccessOrderPresenterProvider = DoubleCheck.provider(ChargeSuccessOrderPresenter_Factory.create(this.chargeSuccessOrderModelProvider, this.viewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.live.p090di.component.ChargeSuccessOrderComponent
    public void inject(ChargeSuccessOrderActivity chargeSuccessOrderActivity) {
        injectChargeSuccessOrderActivity(chargeSuccessOrderActivity);
    }

    private ChargeSuccessOrderActivity injectChargeSuccessOrderActivity(ChargeSuccessOrderActivity chargeSuccessOrderActivity) {
        BaseActivity_MembersInjector.injectMPresenter(chargeSuccessOrderActivity, this.chargeSuccessOrderPresenterProvider.get());
        return chargeSuccessOrderActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.live.di.component.DaggerChargeSuccessOrderComponent$Builder */
    /* loaded from: classes13.dex */
    public static final class Builder implements ChargeSuccessOrderComponent.Builder {
        private AppComponent appComponent;
        private ChargeSuccessOrderContract.View view;

        private Builder() {
        }

        @Override // com.seven.movie.live.p090di.component.ChargeSuccessOrderComponent.Builder
        public ChargeSuccessOrderComponent build() {
            if (this.appComponent == null) {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            } else if (this.view != null) {
                return new DaggerChargeSuccessOrderComponent(this);
            } else {
                throw new IllegalStateException(ChargeSuccessOrderContract.View.class.getCanonicalName() + " must be set");
            }
        }

        @Override // com.seven.movie.live.p090di.component.ChargeSuccessOrderComponent.Builder
        public Builder view(ChargeSuccessOrderContract.View view) {
            this.view = (ChargeSuccessOrderContract.View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // com.seven.movie.live.p090di.component.ChargeSuccessOrderComponent.Builder
        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.live.di.component.DaggerChargeSuccessOrderComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.live.di.component.DaggerChargeSuccessOrderComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.live.di.component.DaggerChargeSuccessOrderComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.live.di.component.DaggerChargeSuccessOrderComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.live.di.component.DaggerChargeSuccessOrderComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.live.di.component.DaggerChargeSuccessOrderComponent$com_jess_arms_di_component_AppComponent_appManager */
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
