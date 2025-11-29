package com.seven.movie.game.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.game.di.module.GameCenterSecondListModule_ProvideGameCenterSecondListModelFactory;
import com.seven.movie.game.di.module.GameCenterSecondListModule_ProvideGameCenterSecondListViewFactory;
import com.seven.movie.game.mvp.contract.GameCenterSecondListContract$Model;
import com.seven.movie.game.mvp.contract.GameCenterSecondListContract$View;
import com.seven.movie.game.mvp.model.GameCenterSecondListModel;
import com.seven.movie.game.mvp.model.GameCenterSecondListModel_Factory;
import com.seven.movie.game.mvp.presenter.GameCenterSecondListPresenter;
import com.seven.movie.game.mvp.presenter.GameCenterSecondListPresenter_Factory;
import com.seven.movie.game.mvp.ui.fragment.GameCenterSecondListFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerGameCenterSecondListComponent implements GameCenterSecondListComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<GameCenterSecondListModel> gameCenterSecondListModelProvider;
    private Provider<GameCenterSecondListPresenter> gameCenterSecondListPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<GameCenterSecondListContract$Model> provideGameCenterSecondListModelProvider;
    private Provider<GameCenterSecondListContract$View> provideGameCenterSecondListViewProvider;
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

    private DaggerGameCenterSecondListComponent(DaggerGameCenterSecondListComponent$Builder daggerGameCenterSecondListComponent$Builder) {
        initialize(daggerGameCenterSecondListComponent$Builder);
    }

    public static DaggerGameCenterSecondListComponent$Builder builder() {
        return new DaggerGameCenterSecondListComponent$Builder(null);
    }

    private void initialize(DaggerGameCenterSecondListComponent$Builder daggerGameCenterSecondListComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerGameCenterSecondListComponent$Builder.access$100(daggerGameCenterSecondListComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerGameCenterSecondListComponent$Builder.access$100(daggerGameCenterSecondListComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerGameCenterSecondListComponent$Builder.access$100(daggerGameCenterSecondListComponent$Builder));
        this.gameCenterSecondListModelProvider = DoubleCheck.provider(GameCenterSecondListModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideGameCenterSecondListModelProvider = DoubleCheck.provider(GameCenterSecondListModule_ProvideGameCenterSecondListModelFactory.create(DaggerGameCenterSecondListComponent$Builder.access$200(daggerGameCenterSecondListComponent$Builder), this.gameCenterSecondListModelProvider));
        this.provideGameCenterSecondListViewProvider = DoubleCheck.provider(GameCenterSecondListModule_ProvideGameCenterSecondListViewFactory.create(DaggerGameCenterSecondListComponent$Builder.access$200(daggerGameCenterSecondListComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerGameCenterSecondListComponent$Builder.access$100(daggerGameCenterSecondListComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerGameCenterSecondListComponent$Builder.access$100(daggerGameCenterSecondListComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerGameCenterSecondListComponent$Builder.access$100(daggerGameCenterSecondListComponent$Builder));
        this.gameCenterSecondListPresenterProvider = DoubleCheck.provider(GameCenterSecondListPresenter_Factory.create(this.provideGameCenterSecondListModelProvider, this.provideGameCenterSecondListViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(GameCenterSecondListFragment gameCenterSecondListFragment) {
        injectGameCenterSecondListFragment(gameCenterSecondListFragment);
    }

    private GameCenterSecondListFragment injectGameCenterSecondListFragment(GameCenterSecondListFragment gameCenterSecondListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterSecondListFragment, (IPresenter) this.gameCenterSecondListPresenterProvider.get());
        return gameCenterSecondListFragment;
    }
}
