package com.seven.movie.game.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.game.di.module.SearchGameModule_ProvideSearchGameModelFactory;
import com.seven.movie.game.di.module.SearchGameModule_ProvideSearchGameViewFactory;
import com.seven.movie.game.mvp.contract.SearchGameContract$Model;
import com.seven.movie.game.mvp.contract.SearchGameContract$View;
import com.seven.movie.game.mvp.model.SearchGameModel;
import com.seven.movie.game.mvp.model.SearchGameModel_Factory;
import com.seven.movie.game.mvp.presenter.SearchGamePresenter;
import com.seven.movie.game.mvp.presenter.SearchGamePresenter_Factory;
import com.seven.movie.game.mvp.ui.activity.SearchGameActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerSearchGameComponent implements SearchGameComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SearchGameContract$Model> provideSearchGameModelProvider;
    private Provider<SearchGameContract$View> provideSearchGameViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SearchGameModel> searchGameModelProvider;
    private Provider<SearchGamePresenter> searchGamePresenterProvider;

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

    private DaggerSearchGameComponent(DaggerSearchGameComponent$Builder daggerSearchGameComponent$Builder) {
        initialize(daggerSearchGameComponent$Builder);
    }

    public static DaggerSearchGameComponent$Builder builder() {
        return new DaggerSearchGameComponent$Builder(null);
    }

    private void initialize(DaggerSearchGameComponent$Builder daggerSearchGameComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerSearchGameComponent$Builder.access$100(daggerSearchGameComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerSearchGameComponent$Builder.access$100(daggerSearchGameComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerSearchGameComponent$Builder.access$100(daggerSearchGameComponent$Builder));
        this.searchGameModelProvider = DoubleCheck.provider(SearchGameModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSearchGameModelProvider = DoubleCheck.provider(SearchGameModule_ProvideSearchGameModelFactory.create(DaggerSearchGameComponent$Builder.access$200(daggerSearchGameComponent$Builder), this.searchGameModelProvider));
        this.provideSearchGameViewProvider = DoubleCheck.provider(SearchGameModule_ProvideSearchGameViewFactory.create(DaggerSearchGameComponent$Builder.access$200(daggerSearchGameComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerSearchGameComponent$Builder.access$100(daggerSearchGameComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerSearchGameComponent$Builder.access$100(daggerSearchGameComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerSearchGameComponent$Builder.access$100(daggerSearchGameComponent$Builder));
        this.searchGamePresenterProvider = DoubleCheck.provider(SearchGamePresenter_Factory.create(this.provideSearchGameModelProvider, this.provideSearchGameViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(SearchGameActivity searchGameActivity) {
        injectSearchGameActivity(searchGameActivity);
    }

    private SearchGameActivity injectSearchGameActivity(SearchGameActivity searchGameActivity) {
        BaseActivity_MembersInjector.injectMPresenter(searchGameActivity, (IPresenter) this.searchGamePresenterProvider.get());
        return searchGameActivity;
    }
}
