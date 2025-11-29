package com.seven.movie.pay.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.di.module.PromotionIncomeModule;
import com.seven.movie.pay.di.module.PromotionIncomeModule_ProvidePromotionIncomeModelFactory;
import com.seven.movie.pay.di.module.PromotionIncomeModule_ProvidePromotionIncomeViewFactory;
import com.seven.movie.pay.mvp.contract.PromotionIncomeContract.Model;
import com.seven.movie.pay.mvp.contract.PromotionIncomeContract.View;
import com.seven.movie.pay.mvp.model.PromotionIncomeModel;
import com.seven.movie.pay.mvp.model.PromotionIncomeModel_Factory;
import com.seven.movie.pay.mvp.presenter.PromotionIncomePresenter;
import com.seven.movie.pay.mvp.presenter.PromotionIncomePresenter_Factory;
import com.seven.movie.pay.mvp.ui.activity.PromotionIncomeActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerPromotionIncomeComponent implements PromotionIncomeComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<PromotionIncomeModel> promotionIncomeModelProvider;
    private Provider<PromotionIncomePresenter> promotionIncomePresenterProvider;
    private Provider<Model> providePromotionIncomeModelProvider;
    private Provider<View> providePromotionIncomeViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    public static final class Builder {
        private AppComponent appComponent;
        private PromotionIncomeModule promotionIncomeModule;

        private Builder() {
        }

        public PromotionIncomeComponent build() {
            String str = " must be set";
            StringBuilder stringBuilder;
            if (this.promotionIncomeModule == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(PromotionIncomeModule.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            } else if (this.appComponent != null) {
                return new DaggerPromotionIncomeComponent();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(AppComponent.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }

        public Builder promotionIncomeModule(PromotionIncomeModule promotionIncomeModule) {
            this.promotionIncomeModule = (PromotionIncomeModule) Preconditions.checkNotNull(promotionIncomeModule);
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

    private DaggerPromotionIncomeComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.promotionIncomeModelProvider = DoubleCheck.provider(PromotionIncomeModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.providePromotionIncomeModelProvider = DoubleCheck.provider(PromotionIncomeModule_ProvidePromotionIncomeModelFactory.create(builder.promotionIncomeModule, this.promotionIncomeModelProvider));
        this.providePromotionIncomeViewProvider = DoubleCheck.provider(PromotionIncomeModule_ProvidePromotionIncomeViewFactory.create(builder.promotionIncomeModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.promotionIncomePresenterProvider = DoubleCheck.provider(PromotionIncomePresenter_Factory.create(this.providePromotionIncomeModelProvider, this.providePromotionIncomeViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(PromotionIncomeActivity promotionIncomeActivity) {
        injectPromotionIncomeActivity(promotionIncomeActivity);
    }

    private PromotionIncomeActivity injectPromotionIncomeActivity(PromotionIncomeActivity promotionIncomeActivity) {
        BaseActivity_MembersInjector.injectMPresenter(promotionIncomeActivity, (IPresenter) this.promotionIncomePresenterProvider.get());
        return promotionIncomeActivity;
    }
}
