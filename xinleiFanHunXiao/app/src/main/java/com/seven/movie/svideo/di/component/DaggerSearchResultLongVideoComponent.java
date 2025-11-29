package com.seven.movie.svideo.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.svideo.di.module.SearchResultLongVideoModule;
import com.seven.movie.svideo.di.module.SearchResultLongVideoModule_ProvideSearchResultLongVideoModelFactory;
import com.seven.movie.svideo.di.module.SearchResultLongVideoModule_ProvideSearchResultLongVideoViewFactory;
import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoContract;
import com.seven.movie.svideo.mvp.model.SearchResultLongVideoModel;
import com.seven.movie.svideo.mvp.model.SearchResultLongVideoModel_Factory;
import com.seven.movie.svideo.mvp.presenter.SearchResultLongVideoPresenter;
import com.seven.movie.svideo.mvp.presenter.SearchResultLongVideoPresenter_Factory;
import com.seven.movie.svideo.mvp.ui.fragment.SearchResultLongVideoFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes5.dex */
public final class DaggerSearchResultLongVideoComponent implements SearchResultLongVideoComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SearchResultLongVideoContract.Model> provideSearchResultLongVideoModelProvider;
    private Provider<SearchResultLongVideoContract.View> provideSearchResultLongVideoViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SearchResultLongVideoModel> searchResultLongVideoModelProvider;
    private Provider<SearchResultLongVideoPresenter> searchResultLongVideoPresenterProvider;

    private DaggerSearchResultLongVideoComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.searchResultLongVideoModelProvider = DoubleCheck.provider(SearchResultLongVideoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSearchResultLongVideoModelProvider = DoubleCheck.provider(SearchResultLongVideoModule_ProvideSearchResultLongVideoModelFactory.create(builder.searchResultLongVideoModule, this.searchResultLongVideoModelProvider));
        this.provideSearchResultLongVideoViewProvider = DoubleCheck.provider(SearchResultLongVideoModule_ProvideSearchResultLongVideoViewFactory.create(builder.searchResultLongVideoModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.searchResultLongVideoPresenterProvider = DoubleCheck.provider(SearchResultLongVideoPresenter_Factory.create(this.provideSearchResultLongVideoModelProvider, this.provideSearchResultLongVideoViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.svideo.di.component.SearchResultLongVideoComponent
    public void inject(SearchResultLongVideoFragment searchResultLongVideoFragment) {
        injectSearchResultLongVideoFragment(searchResultLongVideoFragment);
    }

    private SearchResultLongVideoFragment injectSearchResultLongVideoFragment(SearchResultLongVideoFragment searchResultLongVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchResultLongVideoFragment, this.searchResultLongVideoPresenterProvider.get());
        return searchResultLongVideoFragment;
    }

    /* loaded from: classes4.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private SearchResultLongVideoModule searchResultLongVideoModule;

        private Builder() {
        }

        public SearchResultLongVideoComponent build() {
            if (this.searchResultLongVideoModule == null) {
                throw new IllegalStateException(SearchResultLongVideoModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerSearchResultLongVideoComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder searchResultLongVideoModule(SearchResultLongVideoModule searchResultLongVideoModule) {
            this.searchResultLongVideoModule = (SearchResultLongVideoModule) Preconditions.checkNotNull(searchResultLongVideoModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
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
    /* loaded from: classes5.dex */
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
    /* loaded from: classes5.dex */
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
    /* loaded from: classes5.dex */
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
    /* loaded from: classes5.dex */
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
    /* loaded from: classes5.dex */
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
