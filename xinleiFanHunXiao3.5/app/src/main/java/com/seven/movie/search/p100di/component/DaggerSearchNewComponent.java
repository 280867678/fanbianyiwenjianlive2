package com.seven.movie.search.p100di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.search.mvp.contract.SearchNewContract;
import com.seven.movie.search.mvp.model.SearchNewModel;
import com.seven.movie.search.mvp.model.SearchNewModel_Factory;
import com.seven.movie.search.mvp.p101ui.fragment.SearchNewFragment;
import com.seven.movie.search.mvp.presenter.SearchNewPresenter;
import com.seven.movie.search.mvp.presenter.SearchNewPresenter_Factory;
import com.seven.movie.search.p100di.component.SearchNewComponent;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.search.di.component.DaggerSearchNewComponent */
/* loaded from: classes3.dex */
public final class DaggerSearchNewComponent implements SearchNewComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SearchNewModel> searchNewModelProvider;
    private Provider<SearchNewPresenter> searchNewPresenterProvider;
    private Provider<SearchNewContract.View> viewProvider;

    private DaggerSearchNewComponent(Builder builder) {
        initialize(builder);
    }

    public static SearchNewComponent.Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.searchNewModelProvider = DoubleCheck.provider(SearchNewModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.viewProvider = InstanceFactory.create(builder.view);
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.searchNewPresenterProvider = DoubleCheck.provider(SearchNewPresenter_Factory.create(this.searchNewModelProvider, this.viewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.search.p100di.component.SearchNewComponent
    public void inject(SearchNewFragment searchNewFragment) {
        injectSearchNewFragment(searchNewFragment);
    }

    private SearchNewFragment injectSearchNewFragment(SearchNewFragment searchNewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchNewFragment, this.searchNewPresenterProvider.get());
        return searchNewFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchNewComponent$Builder */
    /* loaded from: classes3.dex */
    public static final class Builder implements SearchNewComponent.Builder {
        private AppComponent appComponent;
        private SearchNewContract.View view;

        private Builder() {
        }

        @Override // com.seven.movie.search.p100di.component.SearchNewComponent.Builder
        public SearchNewComponent build() {
            if (this.appComponent == null) {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            } else if (this.view != null) {
                return new DaggerSearchNewComponent(this);
            } else {
                throw new IllegalStateException(SearchNewContract.View.class.getCanonicalName() + " must be set");
            }
        }

        @Override // com.seven.movie.search.p100di.component.SearchNewComponent.Builder
        public Builder view(SearchNewContract.View view) {
            this.view = (SearchNewContract.View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // com.seven.movie.search.p100di.component.SearchNewComponent.Builder
        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchNewComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchNewComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchNewComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchNewComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchNewComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerSearchNewComponent$com_jess_arms_di_component_AppComponent_appManager */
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
