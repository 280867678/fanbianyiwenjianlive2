package com.seven.movie.lvideo.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.di.module.SelectPicModule_ProvideSelectPicModelFactory;
import com.seven.movie.lvideo.di.module.SelectPicModule_ProvideSelectPicViewFactory;
import com.seven.movie.lvideo.mvp.contract.SelectPicContract$Model;
import com.seven.movie.lvideo.mvp.contract.SelectPicContract$View;
import com.seven.movie.lvideo.mvp.model.SelectPicModel;
import com.seven.movie.lvideo.mvp.model.SelectPicModel_Factory;
import com.seven.movie.lvideo.mvp.presenter.SelectPicPresenter;
import com.seven.movie.lvideo.mvp.presenter.SelectPicPresenter_Factory;
import com.seven.movie.lvideo.mvp.ui.activity.SelectPicActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerSelectPicComponent implements SelectPicComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SelectPicContract$Model> provideSelectPicModelProvider;
    private Provider<SelectPicContract$View> provideSelectPicViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SelectPicModel> selectPicModelProvider;
    private Provider<SelectPicPresenter> selectPicPresenterProvider;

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

    private DaggerSelectPicComponent(DaggerSelectPicComponent$Builder daggerSelectPicComponent$Builder) {
        initialize(daggerSelectPicComponent$Builder);
    }

    public static DaggerSelectPicComponent$Builder builder() {
        return new DaggerSelectPicComponent$Builder(null);
    }

    private void initialize(DaggerSelectPicComponent$Builder daggerSelectPicComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerSelectPicComponent$Builder.access$100(daggerSelectPicComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerSelectPicComponent$Builder.access$100(daggerSelectPicComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerSelectPicComponent$Builder.access$100(daggerSelectPicComponent$Builder));
        this.selectPicModelProvider = DoubleCheck.provider(SelectPicModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSelectPicModelProvider = DoubleCheck.provider(SelectPicModule_ProvideSelectPicModelFactory.create(DaggerSelectPicComponent$Builder.access$200(daggerSelectPicComponent$Builder), this.selectPicModelProvider));
        this.provideSelectPicViewProvider = DoubleCheck.provider(SelectPicModule_ProvideSelectPicViewFactory.create(DaggerSelectPicComponent$Builder.access$200(daggerSelectPicComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerSelectPicComponent$Builder.access$100(daggerSelectPicComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerSelectPicComponent$Builder.access$100(daggerSelectPicComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerSelectPicComponent$Builder.access$100(daggerSelectPicComponent$Builder));
        this.selectPicPresenterProvider = DoubleCheck.provider(SelectPicPresenter_Factory.create(this.provideSelectPicModelProvider, this.provideSelectPicViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(SelectPicActivity selectPicActivity) {
        injectSelectPicActivity(selectPicActivity);
    }

    private SelectPicActivity injectSelectPicActivity(SelectPicActivity selectPicActivity) {
        BaseActivity_MembersInjector.injectMPresenter(selectPicActivity, (IPresenter) this.selectPicPresenterProvider.get());
        return selectPicActivity;
    }
}
