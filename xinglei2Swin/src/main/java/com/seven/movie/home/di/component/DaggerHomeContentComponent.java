package com.seven.movie.home.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.di.module.HomeContentModule_ProvideHomeContentModelFactory;
import com.seven.movie.home.di.module.HomeContentModule_ProvideHomeContentViewFactory;
import com.seven.movie.home.mvp.contract.HomeContentContract$Model;
import com.seven.movie.home.mvp.contract.HomeContentContract$View;
import com.seven.movie.home.mvp.model.HomeContentModel;
import com.seven.movie.home.mvp.model.HomeContentModel_Factory;
import com.seven.movie.home.mvp.presenter.HomeContentPresenter;
import com.seven.movie.home.mvp.presenter.HomeContentPresenter_Factory;
import com.seven.movie.home.mvp.ui.fragment.HomeContentFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerHomeContentComponent implements HomeContentComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private Provider<HomeContentModel> homeContentModelProvider;
    private Provider<HomeContentPresenter> homeContentPresenterProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<HomeContentContract$Model> provideHomeContentModelProvider;
    private Provider<HomeContentContract$View> provideHomeContentViewProvider;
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

    private DaggerHomeContentComponent(DaggerHomeContentComponent$Builder daggerHomeContentComponent$Builder) {
        initialize(daggerHomeContentComponent$Builder);
    }

    public static DaggerHomeContentComponent$Builder builder() {
        return new DaggerHomeContentComponent$Builder(null);
    }

    private void initialize(DaggerHomeContentComponent$Builder daggerHomeContentComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerHomeContentComponent$Builder.access$100(daggerHomeContentComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerHomeContentComponent$Builder.access$100(daggerHomeContentComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerHomeContentComponent$Builder.access$100(daggerHomeContentComponent$Builder));
        this.homeContentModelProvider = DoubleCheck.provider(HomeContentModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideHomeContentModelProvider = DoubleCheck.provider(HomeContentModule_ProvideHomeContentModelFactory.create(DaggerHomeContentComponent$Builder.access$200(daggerHomeContentComponent$Builder), this.homeContentModelProvider));
        this.provideHomeContentViewProvider = DoubleCheck.provider(HomeContentModule_ProvideHomeContentViewFactory.create(DaggerHomeContentComponent$Builder.access$200(daggerHomeContentComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerHomeContentComponent$Builder.access$100(daggerHomeContentComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerHomeContentComponent$Builder.access$100(daggerHomeContentComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerHomeContentComponent$Builder.access$100(daggerHomeContentComponent$Builder));
        this.homeContentPresenterProvider = DoubleCheck.provider(HomeContentPresenter_Factory.create(this.provideHomeContentModelProvider, this.provideHomeContentViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(HomeContentFragment homeContentFragment) {
        injectHomeContentFragment(homeContentFragment);
    }

    private HomeContentFragment injectHomeContentFragment(HomeContentFragment homeContentFragment) {
        BaseFragment_MembersInjector.injectMPresenter(homeContentFragment, (IPresenter) this.homeContentPresenterProvider.get());
        return homeContentFragment;
    }
}
