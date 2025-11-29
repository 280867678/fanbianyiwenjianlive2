package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.FushMovieModule_ProvideFushMovieModelFactory;
import com.seven.movie.community.di.module.FushMovieModule_ProvideFushMovieViewFactory;
import com.seven.movie.community.mvp.contract.FushMovieContract$Model;
import com.seven.movie.community.mvp.contract.FushMovieContract$View;
import com.seven.movie.community.mvp.model.FushMovieModel;
import com.seven.movie.community.mvp.model.FushMovieModel_Factory;
import com.seven.movie.community.mvp.presenter.FushMoviePresenter;
import com.seven.movie.community.mvp.presenter.FushMoviePresenter_Factory;
import com.seven.movie.community.mvp.ui.activity.FushMovieActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerFushMovieComponent implements FushMovieComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<FushMovieModel> fushMovieModelProvider;
    private Provider<FushMoviePresenter> fushMoviePresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<FushMovieContract$Model> provideFushMovieModelProvider;
    private Provider<FushMovieContract$View> provideFushMovieViewProvider;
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

    private DaggerFushMovieComponent(DaggerFushMovieComponent$Builder daggerFushMovieComponent$Builder) {
        initialize(daggerFushMovieComponent$Builder);
    }

    public static DaggerFushMovieComponent$Builder builder() {
        return new DaggerFushMovieComponent$Builder(null);
    }

    private void initialize(DaggerFushMovieComponent$Builder daggerFushMovieComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerFushMovieComponent$Builder.access$100(daggerFushMovieComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerFushMovieComponent$Builder.access$100(daggerFushMovieComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerFushMovieComponent$Builder.access$100(daggerFushMovieComponent$Builder));
        this.fushMovieModelProvider = DoubleCheck.provider(FushMovieModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideFushMovieModelProvider = DoubleCheck.provider(FushMovieModule_ProvideFushMovieModelFactory.create(DaggerFushMovieComponent$Builder.access$200(daggerFushMovieComponent$Builder), this.fushMovieModelProvider));
        this.provideFushMovieViewProvider = DoubleCheck.provider(FushMovieModule_ProvideFushMovieViewFactory.create(DaggerFushMovieComponent$Builder.access$200(daggerFushMovieComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerFushMovieComponent$Builder.access$100(daggerFushMovieComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerFushMovieComponent$Builder.access$100(daggerFushMovieComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerFushMovieComponent$Builder.access$100(daggerFushMovieComponent$Builder));
        this.fushMoviePresenterProvider = DoubleCheck.provider(FushMoviePresenter_Factory.create(this.provideFushMovieModelProvider, this.provideFushMovieViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(FushMovieActivity fushMovieActivity) {
        injectFushMovieActivity(fushMovieActivity);
    }

    private FushMovieActivity injectFushMovieActivity(FushMovieActivity fushMovieActivity) {
        BaseActivity_MembersInjector.injectMPresenter(fushMovieActivity, (IPresenter) this.fushMoviePresenterProvider.get());
        return fushMovieActivity;
    }
}
