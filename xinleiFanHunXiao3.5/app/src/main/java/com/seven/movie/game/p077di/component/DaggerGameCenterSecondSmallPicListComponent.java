package com.seven.movie.game.p077di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.game.mvp.contract.GameCenterSecondSmallPicListContract;
import com.seven.movie.game.mvp.model.GameCenterSecondSmallPicListModel;
import com.seven.movie.game.mvp.model.GameCenterSecondSmallPicListModel_Factory;
import com.seven.movie.game.mvp.p078ui.fragment.GameCenterSecondSmallPicListFragment;
import com.seven.movie.game.mvp.presenter.GameCenterSecondSmallPicListPresenter;
import com.seven.movie.game.mvp.presenter.GameCenterSecondSmallPicListPresenter_Factory;
import com.seven.movie.game.p077di.module.C4538x5054907;
import com.seven.movie.game.p077di.module.C4539x347d8a7f;
import com.seven.movie.game.p077di.module.GameCenterSecondSmallPicListModule;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondSmallPicListComponent */
/* loaded from: classes12.dex */
public final class DaggerGameCenterSecondSmallPicListComponent implements GameCenterSecondSmallPicListComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<GameCenterSecondSmallPicListModel> gameCenterSecondSmallPicListModelProvider;
    private Provider<GameCenterSecondSmallPicListPresenter> gameCenterSecondSmallPicListPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<GameCenterSecondSmallPicListContract.Model> provideGameCenterSecondSmallPicListModelProvider;
    private Provider<GameCenterSecondSmallPicListContract.View> provideGameCenterSecondSmallPicListViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerGameCenterSecondSmallPicListComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.gameCenterSecondSmallPicListModelProvider = DoubleCheck.provider(GameCenterSecondSmallPicListModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideGameCenterSecondSmallPicListModelProvider = DoubleCheck.provider(C4538x5054907.create(builder.gameCenterSecondSmallPicListModule, this.gameCenterSecondSmallPicListModelProvider));
        this.provideGameCenterSecondSmallPicListViewProvider = DoubleCheck.provider(C4539x347d8a7f.create(builder.gameCenterSecondSmallPicListModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.gameCenterSecondSmallPicListPresenterProvider = DoubleCheck.provider(GameCenterSecondSmallPicListPresenter_Factory.create(this.provideGameCenterSecondSmallPicListModelProvider, this.provideGameCenterSecondSmallPicListViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.game.p077di.component.GameCenterSecondSmallPicListComponent
    public void inject(GameCenterSecondSmallPicListFragment gameCenterSecondSmallPicListFragment) {
        injectGameCenterSecondSmallPicListFragment(gameCenterSecondSmallPicListFragment);
    }

    private GameCenterSecondSmallPicListFragment injectGameCenterSecondSmallPicListFragment(GameCenterSecondSmallPicListFragment gameCenterSecondSmallPicListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterSecondSmallPicListFragment, this.gameCenterSecondSmallPicListPresenterProvider.get());
        return gameCenterSecondSmallPicListFragment;
    }

    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondSmallPicListComponent$Builder */
    /* loaded from: classes12.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule;

        private Builder() {
        }

        public GameCenterSecondSmallPicListComponent build() {
            if (this.gameCenterSecondSmallPicListModule == null) {
                throw new IllegalStateException(GameCenterSecondSmallPicListModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerGameCenterSecondSmallPicListComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder gameCenterSecondSmallPicListModule(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule) {
            this.gameCenterSecondSmallPicListModule = (GameCenterSecondSmallPicListModule) Preconditions.checkNotNull(gameCenterSecondSmallPicListModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondSmallPicListComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes12.dex */
    public static class com_jess_arms_di_component_AppComponent_repositoryManager implements Provider<IRepositoryManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_repositoryManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public IRepositoryManager get() {
            return (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondSmallPicListComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes12.dex */
    public static class com_jess_arms_di_component_AppComponent_gson implements Provider<Gson> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_gson(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public Gson get() {
            return (Gson) Preconditions.checkNotNull(this.appComponent.gson(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondSmallPicListComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes12.dex */
    public static class com_jess_arms_di_component_AppComponent_application implements Provider<Application> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_application(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public Application get() {
            return (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondSmallPicListComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes12.dex */
    public static class com_jess_arms_di_component_AppComponent_rxErrorHandler implements Provider<RxErrorHandler> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_rxErrorHandler(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        @Override // javax.inject.Provider
        public RxErrorHandler get() {
            return (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondSmallPicListComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes12.dex */
    public static class com_jess_arms_di_component_AppComponent_imageLoader implements Provider<ImageLoader> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_imageLoader(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public ImageLoader get() {
            return (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondSmallPicListComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes12.dex */
    public static class com_jess_arms_di_component_AppComponent_appManager implements Provider<AppManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_appManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public AppManager get() {
            return (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), "Cannot return null from a non-@Nullable component method");
        }
    }
}
