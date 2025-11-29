package com.seven.movie.search.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.di.module.SearchResultApplyMovieModule;
import com.seven.movie.search.di.module.SearchResultApplyMovieModule_ProvideSearchResultApplyMovieModelFactory;
import com.seven.movie.search.di.module.SearchResultApplyMovieModule_ProvideSearchResultApplyMovieViewFactory;
import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract.Model;
import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract.View;
import com.seven.movie.search.mvp.model.SearchResultApplyMovieModel;
import com.seven.movie.search.mvp.model.SearchResultApplyMovieModel_Factory;
import com.seven.movie.search.mvp.presenter.SearchResultApplyMoviePresenter;
import com.seven.movie.search.mvp.presenter.SearchResultApplyMoviePresenter_Factory;
import com.seven.movie.search.mvp.ui.fragment.SearchResultApplyMovieFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerSearchResultApplyMovieComponent implements SearchResultApplyMovieComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<Model> provideSearchResultApplyMovieModelProvider;
    private Provider<View> provideSearchResultApplyMovieViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SearchResultApplyMovieModel> searchResultApplyMovieModelProvider;
    private Provider<SearchResultApplyMoviePresenter> searchResultApplyMoviePresenterProvider;

    public static final class Builder {
        private AppComponent appComponent;
        private SearchResultApplyMovieModule searchResultApplyMovieModule;

        private Builder() {
        }

        public SearchResultApplyMovieComponent build() {
            String str = " must be set";
            StringBuilder stringBuilder;
            if (this.searchResultApplyMovieModule == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(SearchResultApplyMovieModule.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            } else if (this.appComponent != null) {
                return new DaggerSearchResultApplyMovieComponent();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(AppComponent.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }

        public Builder searchResultApplyMovieModule(SearchResultApplyMovieModule searchResultApplyMovieModule) {
            this.searchResultApplyMovieModule = (SearchResultApplyMovieModule) Preconditions.checkNotNull(searchResultApplyMovieModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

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

    private DaggerSearchResultApplyMovieComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.searchResultApplyMovieModelProvider = DoubleCheck.provider(SearchResultApplyMovieModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSearchResultApplyMovieModelProvider = DoubleCheck.provider(SearchResultApplyMovieModule_ProvideSearchResultApplyMovieModelFactory.create(builder.searchResultApplyMovieModule, this.searchResultApplyMovieModelProvider));
        this.provideSearchResultApplyMovieViewProvider = DoubleCheck.provider(SearchResultApplyMovieModule_ProvideSearchResultApplyMovieViewFactory.create(builder.searchResultApplyMovieModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.searchResultApplyMoviePresenterProvider = DoubleCheck.provider(SearchResultApplyMoviePresenter_Factory.create(this.provideSearchResultApplyMovieModelProvider, this.provideSearchResultApplyMovieViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(SearchResultApplyMovieFragment searchResultApplyMovieFragment) {
        injectSearchResultApplyMovieFragment(searchResultApplyMovieFragment);
    }

    private SearchResultApplyMovieFragment injectSearchResultApplyMovieFragment(SearchResultApplyMovieFragment searchResultApplyMovieFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchResultApplyMovieFragment, (IPresenter) this.searchResultApplyMoviePresenterProvider.get());
        return searchResultApplyMovieFragment;
    }
}
