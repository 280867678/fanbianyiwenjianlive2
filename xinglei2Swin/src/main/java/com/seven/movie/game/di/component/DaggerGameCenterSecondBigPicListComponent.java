package com.seven.movie.game.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.game.di.module.GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListModelFactory;
import com.seven.movie.game.di.module.GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListViewFactory;
import com.seven.movie.game.mvp.contract.GameCenterSecondBigPicListContract$Model;
import com.seven.movie.game.mvp.contract.GameCenterSecondBigPicListContract$View;
import com.seven.movie.game.mvp.model.GameCenterSecondBigPicListModel;
import com.seven.movie.game.mvp.model.GameCenterSecondBigPicListModel_Factory;
import com.seven.movie.game.mvp.presenter.GameCenterSecondBigPicListPresenter;
import com.seven.movie.game.mvp.presenter.GameCenterSecondBigPicListPresenter_Factory;
import com.seven.movie.game.mvp.ui.fragment.GameCenterSecondBigPicListFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerGameCenterSecondBigPicListComponent implements GameCenterSecondBigPicListComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<GameCenterSecondBigPicListModel> gameCenterSecondBigPicListModelProvider;
    private Provider<GameCenterSecondBigPicListPresenter> gameCenterSecondBigPicListPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<GameCenterSecondBigPicListContract$Model> provideGameCenterSecondBigPicListModelProvider;
    private Provider<GameCenterSecondBigPicListContract$View> provideGameCenterSecondBigPicListViewProvider;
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

    private DaggerGameCenterSecondBigPicListComponent(DaggerGameCenterSecondBigPicListComponent$Builder daggerGameCenterSecondBigPicListComponent$Builder) {
        initialize(daggerGameCenterSecondBigPicListComponent$Builder);
    }

    public static DaggerGameCenterSecondBigPicListComponent$Builder builder() {
        return new DaggerGameCenterSecondBigPicListComponent$Builder(null);
    }

    private void initialize(DaggerGameCenterSecondBigPicListComponent$Builder daggerGameCenterSecondBigPicListComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerGameCenterSecondBigPicListComponent$Builder.access$100(daggerGameCenterSecondBigPicListComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerGameCenterSecondBigPicListComponent$Builder.access$100(daggerGameCenterSecondBigPicListComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerGameCenterSecondBigPicListComponent$Builder.access$100(daggerGameCenterSecondBigPicListComponent$Builder));
        this.gameCenterSecondBigPicListModelProvider = DoubleCheck.provider(GameCenterSecondBigPicListModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideGameCenterSecondBigPicListModelProvider = DoubleCheck.provider(GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListModelFactory.create(DaggerGameCenterSecondBigPicListComponent$Builder.access$200(daggerGameCenterSecondBigPicListComponent$Builder), this.gameCenterSecondBigPicListModelProvider));
        this.provideGameCenterSecondBigPicListViewProvider = DoubleCheck.provider(GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListViewFactory.create(DaggerGameCenterSecondBigPicListComponent$Builder.access$200(daggerGameCenterSecondBigPicListComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerGameCenterSecondBigPicListComponent$Builder.access$100(daggerGameCenterSecondBigPicListComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerGameCenterSecondBigPicListComponent$Builder.access$100(daggerGameCenterSecondBigPicListComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerGameCenterSecondBigPicListComponent$Builder.access$100(daggerGameCenterSecondBigPicListComponent$Builder));
        this.gameCenterSecondBigPicListPresenterProvider = DoubleCheck.provider(GameCenterSecondBigPicListPresenter_Factory.create(this.provideGameCenterSecondBigPicListModelProvider, this.provideGameCenterSecondBigPicListViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(GameCenterSecondBigPicListFragment gameCenterSecondBigPicListFragment) {
        injectGameCenterSecondBigPicListFragment(gameCenterSecondBigPicListFragment);
    }

    private GameCenterSecondBigPicListFragment injectGameCenterSecondBigPicListFragment(GameCenterSecondBigPicListFragment gameCenterSecondBigPicListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterSecondBigPicListFragment, (IPresenter) this.gameCenterSecondBigPicListPresenterProvider.get());
        return gameCenterSecondBigPicListFragment;
    }
}
