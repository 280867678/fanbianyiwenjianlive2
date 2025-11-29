package com.seven.movie.home.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.di.module.HomeLiveModule_ProvideHomeLiveModelFactory;
import com.seven.movie.home.di.module.HomeLiveModule_ProvideHomeLiveViewFactory;
import com.seven.movie.home.mvp.contract.HomeLiveContract$Model;
import com.seven.movie.home.mvp.contract.HomeLiveContract$View;
import com.seven.movie.home.mvp.model.HomeLiveModel;
import com.seven.movie.home.mvp.model.HomeLiveModel_Factory;
import com.seven.movie.home.mvp.presenter.HomeLivePresenter;
import com.seven.movie.home.mvp.presenter.HomeLivePresenter_Factory;
import com.seven.movie.home.mvp.ui.fragment.HomeLiveFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerHomeLiveComponent implements HomeLiveComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private Provider<HomeLiveModel> homeLiveModelProvider;
    private Provider<HomeLivePresenter> homeLivePresenterProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<HomeLiveContract$Model> provideHomeLiveModelProvider;
    private Provider<HomeLiveContract$View> provideHomeLiveViewProvider;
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

    private DaggerHomeLiveComponent(DaggerHomeLiveComponent$Builder daggerHomeLiveComponent$Builder) {
        initialize(daggerHomeLiveComponent$Builder);
    }

    public static DaggerHomeLiveComponent$Builder builder() {
        return new DaggerHomeLiveComponent$Builder(null);
    }

    private void initialize(DaggerHomeLiveComponent$Builder daggerHomeLiveComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerHomeLiveComponent$Builder.access$100(daggerHomeLiveComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerHomeLiveComponent$Builder.access$100(daggerHomeLiveComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerHomeLiveComponent$Builder.access$100(daggerHomeLiveComponent$Builder));
        this.homeLiveModelProvider = DoubleCheck.provider(HomeLiveModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideHomeLiveModelProvider = DoubleCheck.provider(HomeLiveModule_ProvideHomeLiveModelFactory.create(DaggerHomeLiveComponent$Builder.access$200(daggerHomeLiveComponent$Builder), this.homeLiveModelProvider));
        this.provideHomeLiveViewProvider = DoubleCheck.provider(HomeLiveModule_ProvideHomeLiveViewFactory.create(DaggerHomeLiveComponent$Builder.access$200(daggerHomeLiveComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerHomeLiveComponent$Builder.access$100(daggerHomeLiveComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerHomeLiveComponent$Builder.access$100(daggerHomeLiveComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerHomeLiveComponent$Builder.access$100(daggerHomeLiveComponent$Builder));
        this.homeLivePresenterProvider = DoubleCheck.provider(HomeLivePresenter_Factory.create(this.provideHomeLiveModelProvider, this.provideHomeLiveViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(HomeLiveFragment homeLiveFragment) {
        injectHomeLiveFragment(homeLiveFragment);
    }

    private HomeLiveFragment injectHomeLiveFragment(HomeLiveFragment homeLiveFragment) {
        BaseFragment_MembersInjector.injectMPresenter(homeLiveFragment, (IPresenter) this.homeLivePresenterProvider.get());
        return homeLiveFragment;
    }
}
