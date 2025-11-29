package com.seven.movie.game.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.game.di.module.GameCenterHorizontalModule_ProvideGameCenterHorizontalModelFactory;
import com.seven.movie.game.di.module.GameCenterHorizontalModule_ProvideGameCenterHorizontalViewFactory;
import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract$Model;
import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract$View;
import com.seven.movie.game.mvp.model.GameCenterHorizontalModel;
import com.seven.movie.game.mvp.model.GameCenterHorizontalModel_Factory;
import com.seven.movie.game.mvp.presenter.GameCenterHorizontalPresenter;
import com.seven.movie.game.mvp.presenter.GameCenterHorizontalPresenter_Factory;
import com.seven.movie.game.mvp.ui.activity.GameCenterHorizontalActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerGameCenterHorizontalComponent implements GameCenterHorizontalComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<GameCenterHorizontalModel> gameCenterHorizontalModelProvider;
    private Provider<GameCenterHorizontalPresenter> gameCenterHorizontalPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<GameCenterHorizontalContract$Model> provideGameCenterHorizontalModelProvider;
    private Provider<GameCenterHorizontalContract$View> provideGameCenterHorizontalViewProvider;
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

    private DaggerGameCenterHorizontalComponent(DaggerGameCenterHorizontalComponent$Builder daggerGameCenterHorizontalComponent$Builder) {
        initialize(daggerGameCenterHorizontalComponent$Builder);
    }

    public static DaggerGameCenterHorizontalComponent$Builder builder() {
        return new DaggerGameCenterHorizontalComponent$Builder(null);
    }

    private void initialize(DaggerGameCenterHorizontalComponent$Builder daggerGameCenterHorizontalComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerGameCenterHorizontalComponent$Builder.access$100(daggerGameCenterHorizontalComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerGameCenterHorizontalComponent$Builder.access$100(daggerGameCenterHorizontalComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerGameCenterHorizontalComponent$Builder.access$100(daggerGameCenterHorizontalComponent$Builder));
        this.gameCenterHorizontalModelProvider = DoubleCheck.provider(GameCenterHorizontalModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideGameCenterHorizontalModelProvider = DoubleCheck.provider(GameCenterHorizontalModule_ProvideGameCenterHorizontalModelFactory.create(DaggerGameCenterHorizontalComponent$Builder.access$200(daggerGameCenterHorizontalComponent$Builder), this.gameCenterHorizontalModelProvider));
        this.provideGameCenterHorizontalViewProvider = DoubleCheck.provider(GameCenterHorizontalModule_ProvideGameCenterHorizontalViewFactory.create(DaggerGameCenterHorizontalComponent$Builder.access$200(daggerGameCenterHorizontalComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerGameCenterHorizontalComponent$Builder.access$100(daggerGameCenterHorizontalComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerGameCenterHorizontalComponent$Builder.access$100(daggerGameCenterHorizontalComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerGameCenterHorizontalComponent$Builder.access$100(daggerGameCenterHorizontalComponent$Builder));
        this.gameCenterHorizontalPresenterProvider = DoubleCheck.provider(GameCenterHorizontalPresenter_Factory.create(this.provideGameCenterHorizontalModelProvider, this.provideGameCenterHorizontalViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(GameCenterHorizontalActivity gameCenterHorizontalActivity) {
        injectGameCenterHorizontalActivity(gameCenterHorizontalActivity);
    }

    private GameCenterHorizontalActivity injectGameCenterHorizontalActivity(GameCenterHorizontalActivity gameCenterHorizontalActivity) {
        BaseActivity_MembersInjector.injectMPresenter(gameCenterHorizontalActivity, (IPresenter) this.gameCenterHorizontalPresenterProvider.get());
        return gameCenterHorizontalActivity;
    }
}
