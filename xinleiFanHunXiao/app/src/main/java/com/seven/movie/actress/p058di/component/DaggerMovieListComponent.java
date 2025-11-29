package com.seven.movie.actress.p058di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.actress.mvp.contract.MovieListContract;
import com.seven.movie.actress.mvp.model.MovieListModel;
import com.seven.movie.actress.mvp.model.MovieListModel_Factory;
import com.seven.movie.actress.mvp.p059ui.fragment.MovieListFragment;
import com.seven.movie.actress.mvp.presenter.MovieListPresenter;
import com.seven.movie.actress.mvp.presenter.MovieListPresenter_Factory;
import com.seven.movie.actress.p058di.component.MovieListComponent;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.actress.di.component.DaggerMovieListComponent */
/* loaded from: classes8.dex */
public final class DaggerMovieListComponent implements MovieListComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<MovieListModel> movieListModelProvider;
    private Provider<MovieListPresenter> movieListPresenterProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<MovieListContract.View> viewProvider;

    private DaggerMovieListComponent(Builder builder) {
        initialize(builder);
    }

    public static MovieListComponent.Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.movieListModelProvider = DoubleCheck.provider(MovieListModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.viewProvider = InstanceFactory.create(builder.view);
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.movieListPresenterProvider = DoubleCheck.provider(MovieListPresenter_Factory.create(this.movieListModelProvider, this.viewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.actress.p058di.component.MovieListComponent
    public void inject(MovieListFragment movieListFragment) {
        injectMovieListFragment(movieListFragment);
    }

    private MovieListFragment injectMovieListFragment(MovieListFragment movieListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(movieListFragment, this.movieListPresenterProvider.get());
        return movieListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.actress.di.component.DaggerMovieListComponent$Builder */
    /* loaded from: classes8.dex */
    public static final class Builder implements MovieListComponent.Builder {
        private AppComponent appComponent;
        private MovieListContract.View view;

        private Builder() {
        }

        @Override // com.seven.movie.actress.p058di.component.MovieListComponent.Builder
        public MovieListComponent build() {
            if (this.appComponent == null) {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            } else if (this.view != null) {
                return new DaggerMovieListComponent(this);
            } else {
                throw new IllegalStateException(MovieListContract.View.class.getCanonicalName() + " must be set");
            }
        }

        @Override // com.seven.movie.actress.p058di.component.MovieListComponent.Builder
        public Builder view(MovieListContract.View view) {
            this.view = (MovieListContract.View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // com.seven.movie.actress.p058di.component.MovieListComponent.Builder
        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.actress.di.component.DaggerMovieListComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes8.dex */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerMovieListComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes8.dex */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerMovieListComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes8.dex */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerMovieListComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes8.dex */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerMovieListComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes8.dex */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerMovieListComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes8.dex */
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
