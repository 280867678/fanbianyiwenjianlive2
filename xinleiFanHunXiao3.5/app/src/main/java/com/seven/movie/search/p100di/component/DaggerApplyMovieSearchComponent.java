package com.seven.movie.search.p100di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract;
import com.seven.movie.search.mvp.model.ApplyMovieSearchModel;
import com.seven.movie.search.mvp.model.ApplyMovieSearchModel_Factory;
import com.seven.movie.search.mvp.p101ui.activity.ApplyMovieSearchActivity;
import com.seven.movie.search.mvp.presenter.ApplyMovieSearchPresenter;
import com.seven.movie.search.mvp.presenter.ApplyMovieSearchPresenter_Factory;
import com.seven.movie.search.p100di.module.ApplyMovieSearchModule;
import com.seven.movie.search.p100di.module.ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory;
import com.seven.movie.search.p100di.module.ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.search.di.component.DaggerApplyMovieSearchComponent */
/* loaded from: classes3.dex */
public final class DaggerApplyMovieSearchComponent implements ApplyMovieSearchComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<ApplyMovieSearchModel> applyMovieSearchModelProvider;
    private Provider<ApplyMovieSearchPresenter> applyMovieSearchPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<ApplyMovieSearchContract.Model> provideApplyMovieSearchModelProvider;
    private Provider<ApplyMovieSearchContract.View> provideApplyMovieSearchViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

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

    @Override // com.seven.movie.search.p100di.component.ApplyMovieSearchComponent
    public void inject(ApplyMovieSearchActivity applyMovieSearchActivity) {
        injectApplyMovieSearchActivity(applyMovieSearchActivity);
    }

    private ApplyMovieSearchActivity injectApplyMovieSearchActivity(ApplyMovieSearchActivity applyMovieSearchActivity) {
        BaseActivity_MembersInjector.injectMPresenter(applyMovieSearchActivity, this.applyMovieSearchPresenterProvider.get());
        return applyMovieSearchActivity;
    }

    /* renamed from: com.seven.movie.search.di.component.DaggerApplyMovieSearchComponent$Builder */
    /* loaded from: classes3.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private ApplyMovieSearchModule applyMovieSearchModule;

        private Builder() {
        }

        public ApplyMovieSearchComponent build() {
            if (this.applyMovieSearchModule == null) {
                throw new IllegalStateException(ApplyMovieSearchModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerApplyMovieSearchComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.search.di.component.DaggerApplyMovieSearchComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerApplyMovieSearchComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerApplyMovieSearchComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerApplyMovieSearchComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerApplyMovieSearchComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.search.di.component.DaggerApplyMovieSearchComponent$com_jess_arms_di_component_AppComponent_appManager */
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
