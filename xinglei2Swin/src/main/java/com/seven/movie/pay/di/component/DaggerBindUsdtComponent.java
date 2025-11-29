package com.seven.movie.pay.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.di.module.BindUsdtModule;
import com.seven.movie.pay.di.module.BindUsdtModule_ProvideBindUsdtModelFactory;
import com.seven.movie.pay.di.module.BindUsdtModule_ProvideBindUsdtViewFactory;
import com.seven.movie.pay.mvp.contract.BindUsdtContract.Model;
import com.seven.movie.pay.mvp.contract.BindUsdtContract.View;
import com.seven.movie.pay.mvp.model.BindUsdtModel;
import com.seven.movie.pay.mvp.model.BindUsdtModel_Factory;
import com.seven.movie.pay.mvp.presenter.BindUsdtPresenter;
import com.seven.movie.pay.mvp.presenter.BindUsdtPresenter_Factory;
import com.seven.movie.pay.mvp.ui.fragment.BindUsdtFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerBindUsdtComponent implements BindUsdtComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<BindUsdtModel> bindUsdtModelProvider;
    private Provider<BindUsdtPresenter> bindUsdtPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<Model> provideBindUsdtModelProvider;
    private Provider<View> provideBindUsdtViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    public static final class Builder {
        private AppComponent appComponent;
        private BindUsdtModule bindUsdtModule;

        private Builder() {
        }

        public BindUsdtComponent build() {
            String str = " must be set";
            StringBuilder stringBuilder;
            if (this.bindUsdtModule == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(BindUsdtModule.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            } else if (this.appComponent != null) {
                return new DaggerBindUsdtComponent();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(AppComponent.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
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

    public void inject(BindUsdtFragment bindUsdtFragment) {
        injectBindUsdtFragment(bindUsdtFragment);
    }

    private BindUsdtFragment injectBindUsdtFragment(BindUsdtFragment bindUsdtFragment) {
        BaseFragment_MembersInjector.injectMPresenter(bindUsdtFragment, (IPresenter) this.bindUsdtPresenterProvider.get());
        return bindUsdtFragment;
    }
}
