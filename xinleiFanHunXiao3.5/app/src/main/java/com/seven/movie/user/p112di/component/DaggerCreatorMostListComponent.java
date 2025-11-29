package com.seven.movie.user.p112di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.user.mvp.contract.CreatorMostListContract;
import com.seven.movie.user.mvp.model.CreatorMostListModel;
import com.seven.movie.user.mvp.model.CreatorMostListModel_Factory;
import com.seven.movie.user.mvp.p113ui.activity.CreatorMostListActivity;
import com.seven.movie.user.mvp.presenter.CreatorMostListPresenter;
import com.seven.movie.user.mvp.presenter.CreatorMostListPresenter_Factory;
import com.seven.movie.user.p112di.module.CreatorMostListModule;
import com.seven.movie.user.p112di.module.CreatorMostListModule_ProvideCreatorMostListModelFactory;
import com.seven.movie.user.p112di.module.CreatorMostListModule_ProvideCreatorMostListViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.user.di.component.DaggerCreatorMostListComponent */
/* loaded from: classes6.dex */
public final class DaggerCreatorMostListComponent implements CreatorMostListComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CreatorMostListModel> creatorMostListModelProvider;
    private Provider<CreatorMostListPresenter> creatorMostListPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CreatorMostListContract.Model> provideCreatorMostListModelProvider;
    private Provider<CreatorMostListContract.View> provideCreatorMostListViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerCreatorMostListComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.creatorMostListModelProvider = DoubleCheck.provider(CreatorMostListModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCreatorMostListModelProvider = DoubleCheck.provider(CreatorMostListModule_ProvideCreatorMostListModelFactory.create(builder.creatorMostListModule, this.creatorMostListModelProvider));
        this.provideCreatorMostListViewProvider = DoubleCheck.provider(CreatorMostListModule_ProvideCreatorMostListViewFactory.create(builder.creatorMostListModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.creatorMostListPresenterProvider = DoubleCheck.provider(CreatorMostListPresenter_Factory.create(this.provideCreatorMostListModelProvider, this.provideCreatorMostListViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.user.p112di.component.CreatorMostListComponent
    public void inject(CreatorMostListActivity creatorMostListActivity) {
        injectCreatorMostListActivity(creatorMostListActivity);
    }

    private CreatorMostListActivity injectCreatorMostListActivity(CreatorMostListActivity creatorMostListActivity) {
        BaseActivity_MembersInjector.injectMPresenter(creatorMostListActivity, this.creatorMostListPresenterProvider.get());
        return creatorMostListActivity;
    }

    /* renamed from: com.seven.movie.user.di.component.DaggerCreatorMostListComponent$Builder */
    /* loaded from: classes6.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private CreatorMostListModule creatorMostListModule;

        private Builder() {
        }

        public CreatorMostListComponent build() {
            if (this.creatorMostListModule == null) {
                throw new IllegalStateException(CreatorMostListModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerCreatorMostListComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder creatorMostListModule(CreatorMostListModule creatorMostListModule) {
            this.creatorMostListModule = (CreatorMostListModule) Preconditions.checkNotNull(creatorMostListModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.user.di.component.DaggerCreatorMostListComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerCreatorMostListComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerCreatorMostListComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerCreatorMostListComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerCreatorMostListComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerCreatorMostListComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes6.dex */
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
