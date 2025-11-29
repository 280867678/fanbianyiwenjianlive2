package com.seven.movie.search.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.di.module.ApplyMovieSearchModule;
import com.seven.movie.search.di.module.ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory;
import com.seven.movie.search.di.module.ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory;
import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.Model;
import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View;
import com.seven.movie.search.mvp.model.ApplyMovieSearchModel;
import com.seven.movie.search.mvp.model.ApplyMovieSearchModel_Factory;
import com.seven.movie.search.mvp.presenter.ApplyMovieSearchPresenter;
import com.seven.movie.search.mvp.presenter.ApplyMovieSearchPresenter_Factory;
import com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerApplyMovieSearchComponent implements ApplyMovieSearchComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<ApplyMovieSearchModel> applyMovieSearchModelProvider;
    private Provider<ApplyMovieSearchPresenter> applyMovieSearchPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<Model> provideApplyMovieSearchModelProvider;
    private Provider<View> provideApplyMovieSearchViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    public static final class Builder {
        private AppComponent appComponent;
        private ApplyMovieSearchModule applyMovieSearchModule;

        private Builder() {
        }

        public ApplyMovieSearchComponent build() {
            String str = " must be set";
            StringBuilder stringBuilder;
            if (this.applyMovieSearchModule == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(ApplyMovieSearchModule.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            } else if (this.appComponent != null) {
                return new DaggerApplyMovieSearchComponent();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(AppComponent.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }

        public Builder applyMovieSearchModule(ApplyMovieSearchModule applyMovieSearchModule) {
            this.applyMovieSearchModule = (ApplyMovieSearchModule) Preconditions.checkNotNull(applyMovieSearchModule);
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

    private DaggerApplyMovieSearchComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.applyMovieSearchModelProvider = DoubleCheck.provider(ApplyMovieSearchModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideApplyMovieSearchModelProvider = DoubleCheck.provider(ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory.create(builder.applyMovieSearchModule, this.applyMovieSearchModelProvider));
        this.provideApplyMovieSearchViewProvider = DoubleCheck.provider(ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory.create(builder.applyMovieSearchModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.applyMovieSearchPresenterProvider = DoubleCheck.provider(ApplyMovieSearchPresenter_Factory.create(this.provideApplyMovieSearchModelProvider, this.provideApplyMovieSearchViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(ApplyMovieSearchActivity applyMovieSearchActivity) {
        injectApplyMovieSearchActivity(applyMovieSearchActivity);
    }

    private ApplyMovieSearchActivity injectApplyMovieSearchActivity(ApplyMovieSearchActivity applyMovieSearchActivity) {
        BaseActivity_MembersInjector.injectMPresenter(applyMovieSearchActivity, (IPresenter) this.applyMovieSearchPresenterProvider.get());
        return applyMovieSearchActivity;
    }
}
