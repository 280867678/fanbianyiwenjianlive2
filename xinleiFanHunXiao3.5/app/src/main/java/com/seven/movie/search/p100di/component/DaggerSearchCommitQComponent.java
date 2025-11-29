package com.seven.movie.search.p100di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.search.mvp.contract.SearchCommitQContract;
import com.seven.movie.search.mvp.model.SearchCommitQModel;
import com.seven.movie.search.mvp.model.SearchCommitQModel_Factory;
import com.seven.movie.search.mvp.p101ui.activity.SearchCommitQActivity;
import com.seven.movie.search.mvp.presenter.SearchCommitQPresenter;
import com.seven.movie.search.mvp.presenter.SearchCommitQPresenter_Factory;
import com.seven.movie.search.p100di.module.SearchCommitQModule;
import com.seven.movie.search.p100di.module.SearchCommitQModule_ProvideSearchCommitQModelFactory;
import com.seven.movie.search.p100di.module.SearchCommitQModule_ProvideSearchCommitQViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.search.di.component.DaggerSearchCommitQComponent */
/* loaded from: classes3.dex */
public final class DaggerSearchCommitQComponent implements SearchCommitQComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SearchCommitQContract.Model> provideSearchCommitQModelProvider;
    private Provider<SearchCommitQContract.View> provideSearchCommitQViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SearchCommitQModel> searchCommitQModelProvider;
    private Provider<SearchCommitQPresenter> searchCommitQPresenterProvider;

    private DaggerSearchCommitQComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.searchCommitQModelProvider = DoubleCheck.provider(SearchCommitQModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSearchCommitQModelProvider = DoubleCheck.provider(SearchCommitQModule_ProvideSearchCommitQModelFactory.create(builder.searchCommitQModule, this.searchCommitQModelProvider));
        this.provideSearchCommitQViewProvider = DoubleCheck.provider(SearchCommitQModule_ProvideSearchCommitQViewFactory.create(builder.searchCommitQModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.searchCommitQPresenterProvider = DoubleCheck.provider(SearchCommitQPresenter_Factory.create(this.provideSearchCommitQModelProvider, this.provideSearchCommitQViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.search.p100di.component.SearchCommitQComponent
    public void inject(SearchCommitQActivity searchCommitQActivity) {
        injectSearchCommitQActivity(searchCommitQActivity);
    }

    private SearchCommitQActivity injectSearchCommitQActivity(SearchCommitQActivity searchCommitQActivity) {
        BaseActivity_MembersInjector.injectMPresenter(searchCommitQActivity, this.searchCommitQPresenterProvider.get());
        return searchCommitQActivity;
    }

    /* renamed from: com.seven.movie.search.di.component.DaggerSearchCommitQComponent$Builder */
    /* loaded from: classes3.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private SearchCommitQModule searchCommitQModule;

        private Builder() {
        }

        public SearchCommitQComponent build() {
            if (this.searchCommitQModule == null) {
                throw new IllegalStateException(SearchCommitQModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerSearchCommitQComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder searchCommitQModule(SearchCommitQModule searchCommitQModule) {
            this.searchCommitQModule = (SearchCommitQModule) Preconditions.checkNotNull(searchCommitQModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchCommitQComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes3.dex */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchCommitQComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes3.dex */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchCommitQComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes3.dex */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchCommitQComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes3.dex */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchCommitQComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes3.dex */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchCommitQComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes3.dex */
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
