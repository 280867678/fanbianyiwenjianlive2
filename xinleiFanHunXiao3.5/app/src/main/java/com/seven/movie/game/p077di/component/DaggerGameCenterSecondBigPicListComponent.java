package com.seven.movie.game.p077di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.game.mvp.contract.GameCenterSecondBigPicListContract;
import com.seven.movie.game.mvp.model.GameCenterSecondBigPicListModel;
import com.seven.movie.game.mvp.model.GameCenterSecondBigPicListModel_Factory;
import com.seven.movie.game.mvp.p078ui.fragment.GameCenterSecondBigPicListFragment;
import com.seven.movie.game.mvp.presenter.GameCenterSecondBigPicListPresenter;
import com.seven.movie.game.mvp.presenter.GameCenterSecondBigPicListPresenter_Factory;
import com.seven.movie.game.p077di.module.C4534x33084cd5;
import com.seven.movie.game.p077di.module.C4535x5f43d4f1;
import com.seven.movie.game.p077di.module.GameCenterSecondBigPicListModule;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondBigPicListComponent */
/* loaded from: classes12.dex */
public final class DaggerGameCenterSecondBigPicListComponent implements GameCenterSecondBigPicListComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<GameCenterSecondBigPicListModel> gameCenterSecondBigPicListModelProvider;
    private Provider<GameCenterSecondBigPicListPresenter> gameCenterSecondBigPicListPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<GameCenterSecondBigPicListContract.Model> provideGameCenterSecondBigPicListModelProvider;
    private Provider<GameCenterSecondBigPicListContract.View> provideGameCenterSecondBigPicListViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerGameCenterSecondBigPicListComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.gameCenterSecondBigPicListModelProvider = DoubleCheck.provider(GameCenterSecondBigPicListModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideGameCenterSecondBigPicListModelProvider = DoubleCheck.provider(C4534x33084cd5.create(builder.gameCenterSecondBigPicListModule, this.gameCenterSecondBigPicListModelProvider));
        this.provideGameCenterSecondBigPicListViewProvider = DoubleCheck.provider(C4535x5f43d4f1.create(builder.gameCenterSecondBigPicListModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.gameCenterSecondBigPicListPresenterProvider = DoubleCheck.provider(GameCenterSecondBigPicListPresenter_Factory.create(this.provideGameCenterSecondBigPicListModelProvider, this.provideGameCenterSecondBigPicListViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.game.p077di.component.GameCenterSecondBigPicListComponent
    public void inject(GameCenterSecondBigPicListFragment gameCenterSecondBigPicListFragment) {
        injectGameCenterSecondBigPicListFragment(gameCenterSecondBigPicListFragment);
    }

    private GameCenterSecondBigPicListFragment injectGameCenterSecondBigPicListFragment(GameCenterSecondBigPicListFragment gameCenterSecondBigPicListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterSecondBigPicListFragment, this.gameCenterSecondBigPicListPresenterProvider.get());
        return gameCenterSecondBigPicListFragment;
    }

    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondBigPicListComponent$Builder */
    /* loaded from: classes12.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule;

        private Builder() {
        }

        public GameCenterSecondBigPicListComponent build() {
            if (this.gameCenterSecondBigPicListModule == null) {
                throw new IllegalStateException(GameCenterSecondBigPicListModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerGameCenterSecondBigPicListComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder gameCenterSecondBigPicListModule(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule) {
            this.gameCenterSecondBigPicListModule = (GameCenterSecondBigPicListModule) Preconditions.checkNotNull(gameCenterSecondBigPicListModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondBigPicListComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondBigPicListComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondBigPicListComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondBigPicListComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondBigPicListComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.game.di.component.DaggerGameCenterSecondBigPicListComponent$com_jess_arms_di_component_AppComponent_appManager */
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
