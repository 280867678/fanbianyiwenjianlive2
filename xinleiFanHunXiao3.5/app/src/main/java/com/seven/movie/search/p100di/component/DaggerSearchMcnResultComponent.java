package com.seven.movie.search.p100di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.search.mvp.contract.SearchMcnResultContract;
import com.seven.movie.search.mvp.model.SearchMcnResultModel;
import com.seven.movie.search.mvp.model.SearchMcnResultModel_Factory;
import com.seven.movie.search.mvp.p101ui.activity.SearchMcnResultActivity;
import com.seven.movie.search.mvp.presenter.SearchMcnResultPresenter;
import com.seven.movie.search.mvp.presenter.SearchMcnResultPresenter_Factory;
import com.seven.movie.search.p100di.module.SearchMcnResultModule;
import com.seven.movie.search.p100di.module.SearchMcnResultModule_ProvideSearchMcnResultModelFactory;
import com.seven.movie.search.p100di.module.SearchMcnResultModule_ProvideSearchMcnResultViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.search.di.component.DaggerSearchMcnResultComponent */
/* loaded from: classes3.dex */
public final class DaggerSearchMcnResultComponent implements SearchMcnResultComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SearchMcnResultContract.Model> provideSearchMcnResultModelProvider;
    private Provider<SearchMcnResultContract.View> provideSearchMcnResultViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SearchMcnResultModel> searchMcnResultModelProvider;
    private Provider<SearchMcnResultPresenter> searchMcnResultPresenterProvider;

    private DaggerSearchMcnResultComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.searchMcnResultModelProvider = DoubleCheck.provider(SearchMcnResultModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSearchMcnResultModelProvider = DoubleCheck.provider(SearchMcnResultModule_ProvideSearchMcnResultModelFactory.create(builder.searchMcnResultModule, this.searchMcnResultModelProvider));
        this.provideSearchMcnResultViewProvider = DoubleCheck.provider(SearchMcnResultModule_ProvideSearchMcnResultViewFactory.create(builder.searchMcnResultModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.searchMcnResultPresenterProvider = DoubleCheck.provider(SearchMcnResultPresenter_Factory.create(this.provideSearchMcnResultModelProvider, this.provideSearchMcnResultViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.search.p100di.component.SearchMcnResultComponent
    public void inject(SearchMcnResultActivity searchMcnResultActivity) {
        injectSearchMcnResultActivity(searchMcnResultActivity);
    }

    private SearchMcnResultActivity injectSearchMcnResultActivity(SearchMcnResultActivity searchMcnResultActivity) {
        BaseActivity_MembersInjector.injectMPresenter(searchMcnResultActivity, this.searchMcnResultPresenterProvider.get());
        return searchMcnResultActivity;
    }

    /* renamed from: com.seven.movie.search.di.component.DaggerSearchMcnResultComponent$Builder */
    /* loaded from: classes3.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private SearchMcnResultModule searchMcnResultModule;

        private Builder() {
        }

        public SearchMcnResultComponent build() {
            if (this.searchMcnResultModule == null) {
                throw new IllegalStateException(SearchMcnResultModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerSearchMcnResultComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder searchMcnResultModule(SearchMcnResultModule searchMcnResultModule) {
            this.searchMcnResultModule = (SearchMcnResultModule) Preconditions.checkNotNull(searchMcnResultModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchMcnResultComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchMcnResultComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchMcnResultComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchMcnResultComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchMcnResultComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchMcnResultComponent$com_jess_arms_di_component_AppComponent_appManager */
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
