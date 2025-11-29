package com.seven.movie.cachemovie.p064di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.cachemovie.mvp.contract.MyCacheContract;
import com.seven.movie.cachemovie.mvp.model.MyCacheModel;
import com.seven.movie.cachemovie.mvp.model.MyCacheModel_Factory;
import com.seven.movie.cachemovie.mvp.p065ui.activity.MyCacheActivity;
import com.seven.movie.cachemovie.mvp.presenter.MyCachePresenter;
import com.seven.movie.cachemovie.mvp.presenter.MyCachePresenter_Factory;
import com.seven.movie.cachemovie.p064di.module.MyCacheModule;
import com.seven.movie.cachemovie.p064di.module.MyCacheModule_ProvideMyCacheModelFactory;
import com.seven.movie.cachemovie.p064di.module.MyCacheModule_ProvideMyCacheViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.cachemovie.di.component.DaggerMyCacheComponent */
/* loaded from: classes9.dex */
public final class DaggerMyCacheComponent implements MyCacheComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<MyCacheModel> myCacheModelProvider;
    private Provider<MyCachePresenter> myCachePresenterProvider;
    private Provider<MyCacheContract.Model> provideMyCacheModelProvider;
    private Provider<MyCacheContract.View> provideMyCacheViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerMyCacheComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.myCacheModelProvider = DoubleCheck.provider(MyCacheModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideMyCacheModelProvider = DoubleCheck.provider(MyCacheModule_ProvideMyCacheModelFactory.create(builder.myCacheModule, this.myCacheModelProvider));
        this.provideMyCacheViewProvider = DoubleCheck.provider(MyCacheModule_ProvideMyCacheViewFactory.create(builder.myCacheModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.myCachePresenterProvider = DoubleCheck.provider(MyCachePresenter_Factory.create(this.provideMyCacheModelProvider, this.provideMyCacheViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.cachemovie.p064di.component.MyCacheComponent
    public void inject(MyCacheActivity myCacheActivity) {
        injectMyCacheActivity(myCacheActivity);
    }

    private MyCacheActivity injectMyCacheActivity(MyCacheActivity myCacheActivity) {
        BaseActivity_MembersInjector.injectMPresenter(myCacheActivity, this.myCachePresenterProvider.get());
        return myCacheActivity;
    }

    /* renamed from: com.seven.movie.cachemovie.di.component.DaggerMyCacheComponent$Builder */
    /* loaded from: classes9.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private MyCacheModule myCacheModule;

        private Builder() {
        }

        public MyCacheComponent build() {
            if (this.myCacheModule == null) {
                throw new IllegalStateException(MyCacheModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerMyCacheComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder myCacheModule(MyCacheModule myCacheModule) {
            this.myCacheModule = (MyCacheModule) Preconditions.checkNotNull(myCacheModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.cachemovie.di.component.DaggerMyCacheComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes9.dex */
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
    /* renamed from: com.seven.movie.cachemovie.di.component.DaggerMyCacheComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes9.dex */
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
    /* renamed from: com.seven.movie.cachemovie.di.component.DaggerMyCacheComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes9.dex */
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
    /* renamed from: com.seven.movie.cachemovie.di.component.DaggerMyCacheComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes9.dex */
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
    /* renamed from: com.seven.movie.cachemovie.di.component.DaggerMyCacheComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes9.dex */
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
    /* renamed from: com.seven.movie.cachemovie.di.component.DaggerMyCacheComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes9.dex */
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
