package com.seven.movie.commonpage.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.commonpage.di.module.SuggestBackModule_ProvideSuggestBackModelFactory;
import com.seven.movie.commonpage.di.module.SuggestBackModule_ProvideSuggestBackViewFactory;
import com.seven.movie.commonpage.mvp.contract.SuggestBackContract$Model;
import com.seven.movie.commonpage.mvp.contract.SuggestBackContract$View;
import com.seven.movie.commonpage.mvp.model.SuggestBackModel;
import com.seven.movie.commonpage.mvp.model.SuggestBackModel_Factory;
import com.seven.movie.commonpage.mvp.presenter.SuggestBackPresenter;
import com.seven.movie.commonpage.mvp.presenter.SuggestBackPresenter_Factory;
import com.seven.movie.commonpage.mvp.ui.activity.SuggestBackActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerSuggestBackComponent implements SuggestBackComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SuggestBackContract$Model> provideSuggestBackModelProvider;
    private Provider<SuggestBackContract$View> provideSuggestBackViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SuggestBackModel> suggestBackModelProvider;
    private Provider<SuggestBackPresenter> suggestBackPresenterProvider;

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

    private DaggerSuggestBackComponent(DaggerSuggestBackComponent$Builder daggerSuggestBackComponent$Builder) {
        initialize(daggerSuggestBackComponent$Builder);
    }

    public static DaggerSuggestBackComponent$Builder builder() {
        return new DaggerSuggestBackComponent$Builder(null);
    }

    private void initialize(DaggerSuggestBackComponent$Builder daggerSuggestBackComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerSuggestBackComponent$Builder.access$100(daggerSuggestBackComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerSuggestBackComponent$Builder.access$100(daggerSuggestBackComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerSuggestBackComponent$Builder.access$100(daggerSuggestBackComponent$Builder));
        this.suggestBackModelProvider = DoubleCheck.provider(SuggestBackModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSuggestBackModelProvider = DoubleCheck.provider(SuggestBackModule_ProvideSuggestBackModelFactory.create(DaggerSuggestBackComponent$Builder.access$200(daggerSuggestBackComponent$Builder), this.suggestBackModelProvider));
        this.provideSuggestBackViewProvider = DoubleCheck.provider(SuggestBackModule_ProvideSuggestBackViewFactory.create(DaggerSuggestBackComponent$Builder.access$200(daggerSuggestBackComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerSuggestBackComponent$Builder.access$100(daggerSuggestBackComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerSuggestBackComponent$Builder.access$100(daggerSuggestBackComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerSuggestBackComponent$Builder.access$100(daggerSuggestBackComponent$Builder));
        this.suggestBackPresenterProvider = DoubleCheck.provider(SuggestBackPresenter_Factory.create(this.provideSuggestBackModelProvider, this.provideSuggestBackViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(SuggestBackActivity suggestBackActivity) {
        injectSuggestBackActivity(suggestBackActivity);
    }

    private SuggestBackActivity injectSuggestBackActivity(SuggestBackActivity suggestBackActivity) {
        BaseActivity_MembersInjector.injectMPresenter(suggestBackActivity, (IPresenter) this.suggestBackPresenterProvider.get());
        return suggestBackActivity;
    }
}
