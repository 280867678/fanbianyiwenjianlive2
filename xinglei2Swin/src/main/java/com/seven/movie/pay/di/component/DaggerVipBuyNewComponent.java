package com.seven.movie.pay.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.di.module.VipBuyNewModule;
import com.seven.movie.pay.di.module.VipBuyNewModule_ProvideVipBuyNewModelFactory;
import com.seven.movie.pay.di.module.VipBuyNewModule_ProvideVipBuyNewViewFactory;
import com.seven.movie.pay.mvp.contract.VipBuyNewContract.Model;
import com.seven.movie.pay.mvp.contract.VipBuyNewContract.View;
import com.seven.movie.pay.mvp.model.VipBuyNewModel;
import com.seven.movie.pay.mvp.model.VipBuyNewModel_Factory;
import com.seven.movie.pay.mvp.presenter.VipBuyNewPresenter;
import com.seven.movie.pay.mvp.presenter.VipBuyNewPresenter_Factory;
import com.seven.movie.pay.mvp.ui.activity.VipBuyNewActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerVipBuyNewComponent implements VipBuyNewComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<Model> provideVipBuyNewModelProvider;
    private Provider<View> provideVipBuyNewViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<VipBuyNewModel> vipBuyNewModelProvider;
    private Provider<VipBuyNewPresenter> vipBuyNewPresenterProvider;

    public static final class Builder {
        private AppComponent appComponent;
        private VipBuyNewModule vipBuyNewModule;

        private Builder() {
        }

        public VipBuyNewComponent build() {
            String str = " must be set";
            StringBuilder stringBuilder;
            if (this.vipBuyNewModule == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(VipBuyNewModule.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            } else if (this.appComponent != null) {
                return new DaggerVipBuyNewComponent();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(AppComponent.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }

        public Builder vipBuyNewModule(VipBuyNewModule vipBuyNewModule) {
            this.vipBuyNewModule = (VipBuyNewModule) Preconditions.checkNotNull(vipBuyNewModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    private static class com_jess_arms_di_component_AppComponent_appManager implements Provider<AppManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_appManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public AppManager get() {
            return (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_application implements Provider<Application> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_application(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public Application get() {
            return (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_gson implements Provider<Gson> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_gson(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public Gson get() {
            return (Gson) Preconditions.checkNotNull(this.appComponent.gson(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_imageLoader implements Provider<ImageLoader> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_imageLoader(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public ImageLoader get() {
            return (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_repositoryManager implements Provider<IRepositoryManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_repositoryManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public IRepositoryManager get() {
            return (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_rxErrorHandler implements Provider<RxErrorHandler> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_rxErrorHandler(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public RxErrorHandler get() {
            return (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private DaggerVipBuyNewComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.vipBuyNewModelProvider = DoubleCheck.provider(VipBuyNewModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideVipBuyNewModelProvider = DoubleCheck.provider(VipBuyNewModule_ProvideVipBuyNewModelFactory.create(builder.vipBuyNewModule, this.vipBuyNewModelProvider));
        this.provideVipBuyNewViewProvider = DoubleCheck.provider(VipBuyNewModule_ProvideVipBuyNewViewFactory.create(builder.vipBuyNewModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.vipBuyNewPresenterProvider = DoubleCheck.provider(VipBuyNewPresenter_Factory.create(this.provideVipBuyNewModelProvider, this.provideVipBuyNewViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(VipBuyNewActivity vipBuyNewActivity) {
        injectVipBuyNewActivity(vipBuyNewActivity);
    }

    private VipBuyNewActivity injectVipBuyNewActivity(VipBuyNewActivity vipBuyNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(vipBuyNewActivity, (IPresenter) this.vipBuyNewPresenterProvider.get());
        return vipBuyNewActivity;
    }
}
