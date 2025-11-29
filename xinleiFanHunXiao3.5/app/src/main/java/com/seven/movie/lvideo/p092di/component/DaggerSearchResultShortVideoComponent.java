package com.seven.movie.lvideo.p092di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract;
import com.seven.movie.lvideo.mvp.model.SearchResultShortVideoModel;
import com.seven.movie.lvideo.mvp.model.SearchResultShortVideoModel_Factory;
import com.seven.movie.lvideo.mvp.p093ui.fragment.SearchResultShortVideoFragment;
import com.seven.movie.lvideo.mvp.presenter.SearchResultShortVideoPresenter;
import com.seven.movie.lvideo.mvp.presenter.SearchResultShortVideoPresenter_Factory;
import com.seven.movie.lvideo.p092di.module.C4811x40efe297;
import com.seven.movie.lvideo.p092di.module.C4812xcb117eef;
import com.seven.movie.lvideo.p092di.module.SearchResultShortVideoModule;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.lvideo.di.component.DaggerSearchResultShortVideoComponent */
/* loaded from: classes14.dex */
public final class DaggerSearchResultShortVideoComponent implements SearchResultShortVideoComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SearchResultShortVideoContract.Model> provideSearchResultShortVideoModelProvider;
    private Provider<SearchResultShortVideoContract.View> provideSearchResultShortVideoViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SearchResultShortVideoModel> searchResultShortVideoModelProvider;
    private Provider<SearchResultShortVideoPresenter> searchResultShortVideoPresenterProvider;

    private DaggerSearchResultShortVideoComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.searchResultShortVideoModelProvider = DoubleCheck.provider(SearchResultShortVideoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSearchResultShortVideoModelProvider = DoubleCheck.provider(C4811x40efe297.create(builder.searchResultShortVideoModule, this.searchResultShortVideoModelProvider));
        this.provideSearchResultShortVideoViewProvider = DoubleCheck.provider(C4812xcb117eef.create(builder.searchResultShortVideoModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.searchResultShortVideoPresenterProvider = DoubleCheck.provider(SearchResultShortVideoPresenter_Factory.create(this.provideSearchResultShortVideoModelProvider, this.provideSearchResultShortVideoViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.lvideo.p092di.component.SearchResultShortVideoComponent
    public void inject(SearchResultShortVideoFragment searchResultShortVideoFragment) {
        injectSearchResultShortVideoFragment(searchResultShortVideoFragment);
    }

    private SearchResultShortVideoFragment injectSearchResultShortVideoFragment(SearchResultShortVideoFragment searchResultShortVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchResultShortVideoFragment, this.searchResultShortVideoPresenterProvider.get());
        return searchResultShortVideoFragment;
    }

    /* renamed from: com.seven.movie.lvideo.di.component.DaggerSearchResultShortVideoComponent$Builder */
    /* loaded from: classes14.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private SearchResultShortVideoModule searchResultShortVideoModule;

        private Builder() {
        }

        public SearchResultShortVideoComponent build() {
            if (this.searchResultShortVideoModule == null) {
                throw new IllegalStateException(SearchResultShortVideoModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerSearchResultShortVideoComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder searchResultShortVideoModule(SearchResultShortVideoModule searchResultShortVideoModule) {
            this.searchResultShortVideoModule = (SearchResultShortVideoModule) Preconditions.checkNotNull(searchResultShortVideoModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerSearchResultShortVideoComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes14.dex */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerSearchResultShortVideoComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes14.dex */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerSearchResultShortVideoComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes14.dex */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerSearchResultShortVideoComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes14.dex */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerSearchResultShortVideoComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes14.dex */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerSearchResultShortVideoComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes14.dex */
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
