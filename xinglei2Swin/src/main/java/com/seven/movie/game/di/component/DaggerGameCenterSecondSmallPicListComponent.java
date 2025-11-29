package com.seven.movie.game.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.game.di.module.GameCenterSecondSmallPicListModule_ProvideGameCenterSecondSmallPicListModelFactory;
import com.seven.movie.game.di.module.GameCenterSecondSmallPicListModule_ProvideGameCenterSecondSmallPicListViewFactory;
import com.seven.movie.game.mvp.contract.GameCenterSecondSmallPicListContract$Model;
import com.seven.movie.game.mvp.contract.GameCenterSecondSmallPicListContract$View;
import com.seven.movie.game.mvp.model.GameCenterSecondSmallPicListModel;
import com.seven.movie.game.mvp.model.GameCenterSecondSmallPicListModel_Factory;
import com.seven.movie.game.mvp.presenter.GameCenterSecondSmallPicListPresenter;
import com.seven.movie.game.mvp.presenter.GameCenterSecondSmallPicListPresenter_Factory;
import com.seven.movie.game.mvp.ui.fragment.GameCenterSecondSmallPicListFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerGameCenterSecondSmallPicListComponent implements GameCenterSecondSmallPicListComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<GameCenterSecondSmallPicListModel> gameCenterSecondSmallPicListModelProvider;
    private Provider<GameCenterSecondSmallPicListPresenter> gameCenterSecondSmallPicListPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<GameCenterSecondSmallPicListContract$Model> provideGameCenterSecondSmallPicListModelProvider;
    private Provider<GameCenterSecondSmallPicListContract$View> provideGameCenterSecondSmallPicListViewProvider;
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

    private DaggerGameCenterSecondSmallPicListComponent(DaggerGameCenterSecondSmallPicListComponent$Builder daggerGameCenterSecondSmallPicListComponent$Builder) {
        initialize(daggerGameCenterSecondSmallPicListComponent$Builder);
    }

    public static DaggerGameCenterSecondSmallPicListComponent$Builder builder() {
        return new DaggerGameCenterSecondSmallPicListComponent$Builder(null);
    }

    private void initialize(DaggerGameCenterSecondSmallPicListComponent$Builder daggerGameCenterSecondSmallPicListComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerGameCenterSecondSmallPicListComponent$Builder.access$100(daggerGameCenterSecondSmallPicListComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerGameCenterSecondSmallPicListComponent$Builder.access$100(daggerGameCenterSecondSmallPicListComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerGameCenterSecondSmallPicListComponent$Builder.access$100(daggerGameCenterSecondSmallPicListComponent$Builder));
        this.gameCenterSecondSmallPicListModelProvider = DoubleCheck.provider(GameCenterSecondSmallPicListModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideGameCenterSecondSmallPicListModelProvider = DoubleCheck.provider(GameCenterSecondSmallPicListModule_ProvideGameCenterSecondSmallPicListModelFactory.create(DaggerGameCenterSecondSmallPicListComponent$Builder.access$200(daggerGameCenterSecondSmallPicListComponent$Builder), this.gameCenterSecondSmallPicListModelProvider));
        this.provideGameCenterSecondSmallPicListViewProvider = DoubleCheck.provider(GameCenterSecondSmallPicListModule_ProvideGameCenterSecondSmallPicListViewFactory.create(DaggerGameCenterSecondSmallPicListComponent$Builder.access$200(daggerGameCenterSecondSmallPicListComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerGameCenterSecondSmallPicListComponent$Builder.access$100(daggerGameCenterSecondSmallPicListComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerGameCenterSecondSmallPicListComponent$Builder.access$100(daggerGameCenterSecondSmallPicListComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerGameCenterSecondSmallPicListComponent$Builder.access$100(daggerGameCenterSecondSmallPicListComponent$Builder));
        this.gameCenterSecondSmallPicListPresenterProvider = DoubleCheck.provider(GameCenterSecondSmallPicListPresenter_Factory.create(this.provideGameCenterSecondSmallPicListModelProvider, this.provideGameCenterSecondSmallPicListViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(GameCenterSecondSmallPicListFragment gameCenterSecondSmallPicListFragment) {
        injectGameCenterSecondSmallPicListFragment(gameCenterSecondSmallPicListFragment);
    }

    private GameCenterSecondSmallPicListFragment injectGameCenterSecondSmallPicListFragment(GameCenterSecondSmallPicListFragment gameCenterSecondSmallPicListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterSecondSmallPicListFragment, (IPresenter) this.gameCenterSecondSmallPicListPresenterProvider.get());
        return gameCenterSecondSmallPicListFragment;
    }
}
