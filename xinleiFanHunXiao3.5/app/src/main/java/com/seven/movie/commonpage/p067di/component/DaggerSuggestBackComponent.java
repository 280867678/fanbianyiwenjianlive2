package com.seven.movie.commonpage.p067di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.commonpage.mvp.contract.SuggestBackContract;
import com.seven.movie.commonpage.mvp.model.SuggestBackModel;
import com.seven.movie.commonpage.mvp.model.SuggestBackModel_Factory;
import com.seven.movie.commonpage.mvp.p068ui.activity.SuggestBackActivity;
import com.seven.movie.commonpage.mvp.presenter.SuggestBackPresenter;
import com.seven.movie.commonpage.mvp.presenter.SuggestBackPresenter_Factory;
import com.seven.movie.commonpage.p067di.module.SuggestBackModule;
import com.seven.movie.commonpage.p067di.module.SuggestBackModule_ProvideSuggestBackModelFactory;
import com.seven.movie.commonpage.p067di.module.SuggestBackModule_ProvideSuggestBackViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.commonpage.di.component.DaggerSuggestBackComponent */
/* loaded from: classes10.dex */
public final class DaggerSuggestBackComponent implements SuggestBackComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SuggestBackContract.Model> provideSuggestBackModelProvider;
    private Provider<SuggestBackContract.View> provideSuggestBackViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SuggestBackModel> suggestBackModelProvider;
    private Provider<SuggestBackPresenter> suggestBackPresenterProvider;

    private DaggerSuggestBackComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.suggestBackModelProvider = DoubleCheck.provider(SuggestBackModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSuggestBackModelProvider = DoubleCheck.provider(SuggestBackModule_ProvideSuggestBackModelFactory.create(builder.suggestBackModule, this.suggestBackModelProvider));
        this.provideSuggestBackViewProvider = DoubleCheck.provider(SuggestBackModule_ProvideSuggestBackViewFactory.create(builder.suggestBackModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.suggestBackPresenterProvider = DoubleCheck.provider(SuggestBackPresenter_Factory.create(this.provideSuggestBackModelProvider, this.provideSuggestBackViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.commonpage.p067di.component.SuggestBackComponent
    public void inject(SuggestBackActivity suggestBackActivity) {
        injectSuggestBackActivity(suggestBackActivity);
    }

    private SuggestBackActivity injectSuggestBackActivity(SuggestBackActivity suggestBackActivity) {
        BaseActivity_MembersInjector.injectMPresenter(suggestBackActivity, this.suggestBackPresenterProvider.get());
        return suggestBackActivity;
    }

    /* renamed from: com.seven.movie.commonpage.di.component.DaggerSuggestBackComponent$Builder */
    /* loaded from: classes10.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private SuggestBackModule suggestBackModule;

        private Builder() {
        }

        public SuggestBackComponent build() {
            if (this.suggestBackModule == null) {
                throw new IllegalStateException(SuggestBackModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerSuggestBackComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder suggestBackModule(SuggestBackModule suggestBackModule) {
            this.suggestBackModule = (SuggestBackModule) Preconditions.checkNotNull(suggestBackModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.commonpage.di.component.DaggerSuggestBackComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes10.dex */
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
    /* renamed from: com.seven.movie.commonpage.di.component.DaggerSuggestBackComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes10.dex */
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
    /* renamed from: com.seven.movie.commonpage.di.component.DaggerSuggestBackComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes10.dex */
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
    /* renamed from: com.seven.movie.commonpage.di.component.DaggerSuggestBackComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes10.dex */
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
    /* renamed from: com.seven.movie.commonpage.di.component.DaggerSuggestBackComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes10.dex */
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
    /* renamed from: com.seven.movie.commonpage.di.component.DaggerSuggestBackComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes10.dex */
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
