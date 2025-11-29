package com.seven.movie.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.di.module.ComponentModule_ProvideComponentModelFactory;
import com.seven.movie.di.module.ComponentModule_ProvideComponentViewFactory;
import com.seven.movie.mvp.contract.ComponentContract$Model;
import com.seven.movie.mvp.contract.ComponentContract$View;
import com.seven.movie.mvp.model.ComponentModel;
import com.seven.movie.mvp.model.ComponentModel_Factory;
import com.seven.movie.mvp.presenter.ComponentPresenter;
import com.seven.movie.mvp.presenter.ComponentPresenter_Factory;
import com.seven.movie.mvp.ui.activity.ComponentActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerComponentComponent implements ComponentComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<ComponentModel> componentModelProvider;
    private Provider<ComponentPresenter> componentPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<ComponentContract$Model> provideComponentModelProvider;
    private Provider<ComponentContract$View> provideComponentViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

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

    private DaggerComponentComponent(DaggerComponentComponent$Builder daggerComponentComponent$Builder) {
        initialize(daggerComponentComponent$Builder);
    }

    public static DaggerComponentComponent$Builder builder() {
        return new DaggerComponentComponent$Builder(null);
    }

    private void initialize(DaggerComponentComponent$Builder daggerComponentComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerComponentComponent$Builder.access$100(daggerComponentComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerComponentComponent$Builder.access$100(daggerComponentComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerComponentComponent$Builder.access$100(daggerComponentComponent$Builder));
        this.componentModelProvider = DoubleCheck.provider(ComponentModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideComponentModelProvider = DoubleCheck.provider(ComponentModule_ProvideComponentModelFactory.create(DaggerComponentComponent$Builder.access$200(daggerComponentComponent$Builder), this.componentModelProvider));
        this.provideComponentViewProvider = DoubleCheck.provider(ComponentModule_ProvideComponentViewFactory.create(DaggerComponentComponent$Builder.access$200(daggerComponentComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerComponentComponent$Builder.access$100(daggerComponentComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerComponentComponent$Builder.access$100(daggerComponentComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerComponentComponent$Builder.access$100(daggerComponentComponent$Builder));
        this.componentPresenterProvider = DoubleCheck.provider(ComponentPresenter_Factory.create(this.provideComponentModelProvider, this.provideComponentViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(ComponentActivity componentActivity) {
        injectComponentActivity(componentActivity);
    }

    private ComponentActivity injectComponentActivity(ComponentActivity componentActivity) {
        BaseActivity_MembersInjector.injectMPresenter(componentActivity, (IPresenter) this.componentPresenterProvider.get());
        return componentActivity;
    }
}
