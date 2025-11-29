package com.seven.movie.search.p100di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.search.mvp.contract.SearchApplyLongMoiveContract;
import com.seven.movie.search.mvp.model.SearchApplyLongMoiveModel;
import com.seven.movie.search.mvp.model.SearchApplyLongMoiveModel_Factory;
import com.seven.movie.search.mvp.p101ui.fragment.SearchApplyLongMoiveFragment;
import com.seven.movie.search.mvp.presenter.SearchApplyLongMoivePresenter;
import com.seven.movie.search.mvp.presenter.SearchApplyLongMoivePresenter_Factory;
import com.seven.movie.search.p100di.module.C5474x228cb277;
import com.seven.movie.search.p100di.module.C5475x1cab330f;
import com.seven.movie.search.p100di.module.SearchApplyLongMoiveModule;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.search.di.component.DaggerSearchApplyLongMoiveComponent */
/* loaded from: classes3.dex */
public final class DaggerSearchApplyLongMoiveComponent implements SearchApplyLongMoiveComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SearchApplyLongMoiveContract.Model> provideSearchApplyLongMoiveModelProvider;
    private Provider<SearchApplyLongMoiveContract.View> provideSearchApplyLongMoiveViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SearchApplyLongMoiveModel> searchApplyLongMoiveModelProvider;
    private Provider<SearchApplyLongMoivePresenter> searchApplyLongMoivePresenterProvider;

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
        this.provideSearchApplyLongMoiveModelProvider = DoubleCheck.provider(C5474x228cb277.create(builder.searchApplyLongMoiveModule, this.searchApplyLongMoiveModelProvider));
        this.provideSearchApplyLongMoiveViewProvider = DoubleCheck.provider(C5475x1cab330f.create(builder.searchApplyLongMoiveModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.searchApplyLongMoivePresenterProvider = DoubleCheck.provider(SearchApplyLongMoivePresenter_Factory.create(this.provideSearchApplyLongMoiveModelProvider, this.provideSearchApplyLongMoiveViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.search.p100di.component.SearchApplyLongMoiveComponent
    public void inject(SearchApplyLongMoiveFragment searchApplyLongMoiveFragment) {
        injectSearchApplyLongMoiveFragment(searchApplyLongMoiveFragment);
    }

    private SearchApplyLongMoiveFragment injectSearchApplyLongMoiveFragment(SearchApplyLongMoiveFragment searchApplyLongMoiveFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchApplyLongMoiveFragment, this.searchApplyLongMoivePresenterProvider.get());
        return searchApplyLongMoiveFragment;
    }

    /* renamed from: com.seven.movie.search.di.component.DaggerSearchApplyLongMoiveComponent$Builder */
    /* loaded from: classes3.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private SearchApplyLongMoiveModule searchApplyLongMoiveModule;

        private Builder() {
        }

        public SearchApplyLongMoiveComponent build() {
            if (this.searchApplyLongMoiveModule == null) {
                throw new IllegalStateException(SearchApplyLongMoiveModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerSearchApplyLongMoiveComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchApplyLongMoiveComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchApplyLongMoiveComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchApplyLongMoiveComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchApplyLongMoiveComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchApplyLongMoiveComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchApplyLongMoiveComponent$com_jess_arms_di_component_AppComponent_appManager */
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
