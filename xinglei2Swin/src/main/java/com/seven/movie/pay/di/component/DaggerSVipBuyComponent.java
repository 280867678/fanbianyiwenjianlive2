package com.seven.movie.pay.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.di.module.SVipBuyModule;
import com.seven.movie.pay.di.module.SVipBuyModule_ProvideSVipBuyModelFactory;
import com.seven.movie.pay.di.module.SVipBuyModule_ProvideSVipBuyViewFactory;
import com.seven.movie.pay.mvp.contract.SVipBuyContract.Model;
import com.seven.movie.pay.mvp.contract.SVipBuyContract.View;
import com.seven.movie.pay.mvp.model.SVipBuyModel;
import com.seven.movie.pay.mvp.model.SVipBuyModel_Factory;
import com.seven.movie.pay.mvp.presenter.SVipBuyPresenter;
import com.seven.movie.pay.mvp.presenter.SVipBuyPresenter_Factory;
import com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerSVipBuyComponent implements SVipBuyComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<Model> provideSVipBuyModelProvider;
    private Provider<View> provideSVipBuyViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SVipBuyModel> sVipBuyModelProvider;
    private Provider<SVipBuyPresenter> sVipBuyPresenterProvider;

    public static final class Builder {
        private AppComponent appComponent;
        private SVipBuyModule sVipBuyModule;

        private Builder() {
        }

        public SVipBuyComponent build() {
            String str = " must be set";
            StringBuilder stringBuilder;
            if (this.sVipBuyModule == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(SVipBuyModule.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            } else if (this.appComponent != null) {
                return new DaggerSVipBuyComponent();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(AppComponent.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }

        public Builder sVipBuyModule(SVipBuyModule sVipBuyModule) {
            this.sVipBuyModule = (SVipBuyModule) Preconditions.checkNotNull(sVipBuyModule);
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

    private DaggerSVipBuyComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.sVipBuyModelProvider = DoubleCheck.provider(SVipBuyModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSVipBuyModelProvider = DoubleCheck.provider(SVipBuyModule_ProvideSVipBuyModelFactory.create(builder.sVipBuyModule, this.sVipBuyModelProvider));
        this.provideSVipBuyViewProvider = DoubleCheck.provider(SVipBuyModule_ProvideSVipBuyViewFactory.create(builder.sVipBuyModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.sVipBuyPresenterProvider = DoubleCheck.provider(SVipBuyPresenter_Factory.create(this.provideSVipBuyModelProvider, this.provideSVipBuyViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(SVipBuyFragment sVipBuyFragment) {
        injectSVipBuyFragment(sVipBuyFragment);
    }

    private SVipBuyFragment injectSVipBuyFragment(SVipBuyFragment sVipBuyFragment) {
        BaseFragment_MembersInjector.injectMPresenter(sVipBuyFragment, (IPresenter) this.sVipBuyPresenterProvider.get());
        return sVipBuyFragment;
    }
}
