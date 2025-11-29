package com.seven.movie.lvideo.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.di.module.SearchResultShortVideoModule_ProvideSearchResultShortVideoModelFactory;
import com.seven.movie.lvideo.di.module.SearchResultShortVideoModule_ProvideSearchResultShortVideoViewFactory;
import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract$View;
import com.seven.movie.lvideo.mvp.model.SearchResultShortVideoModel;
import com.seven.movie.lvideo.mvp.model.SearchResultShortVideoModel_Factory;
import com.seven.movie.lvideo.mvp.presenter.SearchResultShortVideoPresenter;
import com.seven.movie.lvideo.mvp.presenter.SearchResultShortVideoPresenter_Factory;
import com.seven.movie.lvideo.mvp.ui.fragment.SearchResultShortVideoFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerSearchResultShortVideoComponent implements SearchResultShortVideoComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SearchResultShortVideoContract$Model> provideSearchResultShortVideoModelProvider;
    private Provider<SearchResultShortVideoContract$View> provideSearchResultShortVideoViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SearchResultShortVideoModel> searchResultShortVideoModelProvider;
    private Provider<SearchResultShortVideoPresenter> searchResultShortVideoPresenterProvider;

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

    private DaggerSearchResultShortVideoComponent(DaggerSearchResultShortVideoComponent$Builder daggerSearchResultShortVideoComponent$Builder) {
        initialize(daggerSearchResultShortVideoComponent$Builder);
    }

    public static DaggerSearchResultShortVideoComponent$Builder builder() {
        return new DaggerSearchResultShortVideoComponent$Builder(null);
    }

    private void initialize(DaggerSearchResultShortVideoComponent$Builder daggerSearchResultShortVideoComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerSearchResultShortVideoComponent$Builder.access$100(daggerSearchResultShortVideoComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerSearchResultShortVideoComponent$Builder.access$100(daggerSearchResultShortVideoComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerSearchResultShortVideoComponent$Builder.access$100(daggerSearchResultShortVideoComponent$Builder));
        this.searchResultShortVideoModelProvider = DoubleCheck.provider(SearchResultShortVideoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSearchResultShortVideoModelProvider = DoubleCheck.provider(SearchResultShortVideoModule_ProvideSearchResultShortVideoModelFactory.create(DaggerSearchResultShortVideoComponent$Builder.access$200(daggerSearchResultShortVideoComponent$Builder), this.searchResultShortVideoModelProvider));
        this.provideSearchResultShortVideoViewProvider = DoubleCheck.provider(SearchResultShortVideoModule_ProvideSearchResultShortVideoViewFactory.create(DaggerSearchResultShortVideoComponent$Builder.access$200(daggerSearchResultShortVideoComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerSearchResultShortVideoComponent$Builder.access$100(daggerSearchResultShortVideoComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerSearchResultShortVideoComponent$Builder.access$100(daggerSearchResultShortVideoComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerSearchResultShortVideoComponent$Builder.access$100(daggerSearchResultShortVideoComponent$Builder));
        this.searchResultShortVideoPresenterProvider = DoubleCheck.provider(SearchResultShortVideoPresenter_Factory.create(this.provideSearchResultShortVideoModelProvider, this.provideSearchResultShortVideoViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(SearchResultShortVideoFragment searchResultShortVideoFragment) {
        injectSearchResultShortVideoFragment(searchResultShortVideoFragment);
    }

    private SearchResultShortVideoFragment injectSearchResultShortVideoFragment(SearchResultShortVideoFragment searchResultShortVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchResultShortVideoFragment, (IPresenter) this.searchResultShortVideoPresenterProvider.get());
        return searchResultShortVideoFragment;
    }
}
