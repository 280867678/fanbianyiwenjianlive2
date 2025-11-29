package com.seven.movie.search.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.di.module.SearchApplyLongMoiveModule;
import com.seven.movie.search.di.module.SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveModelFactory;
import com.seven.movie.search.di.module.SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveViewFactory;
import com.seven.movie.search.mvp.contract.SearchApplyLongMoiveContract.Model;
import com.seven.movie.search.mvp.contract.SearchApplyLongMoiveContract.View;
import com.seven.movie.search.mvp.model.SearchApplyLongMoiveModel;
import com.seven.movie.search.mvp.model.SearchApplyLongMoiveModel_Factory;
import com.seven.movie.search.mvp.presenter.SearchApplyLongMoivePresenter;
import com.seven.movie.search.mvp.presenter.SearchApplyLongMoivePresenter_Factory;
import com.seven.movie.search.mvp.ui.fragment.SearchApplyLongMoiveFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerSearchApplyLongMoiveComponent implements SearchApplyLongMoiveComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<Model> provideSearchApplyLongMoiveModelProvider;
    private Provider<View> provideSearchApplyLongMoiveViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SearchApplyLongMoiveModel> searchApplyLongMoiveModelProvider;
    private Provider<SearchApplyLongMoivePresenter> searchApplyLongMoivePresenterProvider;

    public static final class Builder {
        private AppComponent appComponent;
        private SearchApplyLongMoiveModule searchApplyLongMoiveModule;

        private Builder() {
        }

        public SearchApplyLongMoiveComponent build() {
            String str = " must be set";
            StringBuilder stringBuilder;
            if (this.searchApplyLongMoiveModule == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(SearchApplyLongMoiveModule.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            } else if (this.appComponent != null) {
                return new DaggerSearchApplyLongMoiveComponent();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(AppComponent.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }

        public Builder searchApplyLongMoiveModule(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
            this.searchApplyLongMoiveModule = (SearchApplyLongMoiveModule) Preconditions.checkNotNull(searchApplyLongMoiveModule);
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

    private DaggerSearchApplyLongMoiveComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.searchApplyLongMoiveModelProvider = DoubleCheck.provider(SearchApplyLongMoiveModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSearchApplyLongMoiveModelProvider = DoubleCheck.provider(SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveModelFactory.create(builder.searchApplyLongMoiveModule, this.searchApplyLongMoiveModelProvider));
        this.provideSearchApplyLongMoiveViewProvider = DoubleCheck.provider(SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveViewFactory.create(builder.searchApplyLongMoiveModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.searchApplyLongMoivePresenterProvider = DoubleCheck.provider(SearchApplyLongMoivePresenter_Factory.create(this.provideSearchApplyLongMoiveModelProvider, this.provideSearchApplyLongMoiveViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(SearchApplyLongMoiveFragment searchApplyLongMoiveFragment) {
        injectSearchApplyLongMoiveFragment(searchApplyLongMoiveFragment);
    }

    private SearchApplyLongMoiveFragment injectSearchApplyLongMoiveFragment(SearchApplyLongMoiveFragment searchApplyLongMoiveFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchApplyLongMoiveFragment, (IPresenter) this.searchApplyLongMoivePresenterProvider.get());
        return searchApplyLongMoiveFragment;
    }
}
