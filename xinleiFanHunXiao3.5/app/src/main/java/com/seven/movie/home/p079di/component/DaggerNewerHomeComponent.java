package com.seven.movie.home.p079di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.home.mvp.contract.NewerHomeContract;
import com.seven.movie.home.mvp.model.NewerHomeModel;
import com.seven.movie.home.mvp.model.NewerHomeModel_Factory;
import com.seven.movie.home.mvp.p080ui.fragment.NewerHomeFragment;
import com.seven.movie.home.mvp.presenter.NewerHomePresenter;
import com.seven.movie.home.mvp.presenter.NewerHomePresenter_Factory;
import com.seven.movie.home.p079di.module.NewerHomeModule;
import com.seven.movie.home.p079di.module.NewerHomeModule_ProvideNewerHomeModelFactory;
import com.seven.movie.home.p079di.module.NewerHomeModule_ProvideNewerHomeViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.home.di.component.DaggerNewerHomeComponent */
/* loaded from: classes12.dex */
public final class DaggerNewerHomeComponent implements NewerHomeComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<NewerHomeModel> newerHomeModelProvider;
    private Provider<NewerHomePresenter> newerHomePresenterProvider;
    private Provider<NewerHomeContract.Model> provideNewerHomeModelProvider;
    private Provider<NewerHomeContract.View> provideNewerHomeViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerNewerHomeComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.newerHomeModelProvider = DoubleCheck.provider(NewerHomeModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideNewerHomeModelProvider = DoubleCheck.provider(NewerHomeModule_ProvideNewerHomeModelFactory.create(builder.newerHomeModule, this.newerHomeModelProvider));
        this.provideNewerHomeViewProvider = DoubleCheck.provider(NewerHomeModule_ProvideNewerHomeViewFactory.create(builder.newerHomeModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.newerHomePresenterProvider = DoubleCheck.provider(NewerHomePresenter_Factory.create(this.provideNewerHomeModelProvider, this.provideNewerHomeViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.home.p079di.component.NewerHomeComponent
    public void inject(NewerHomeFragment newerHomeFragment) {
        injectNewerHomeFragment(newerHomeFragment);
    }

    private NewerHomeFragment injectNewerHomeFragment(NewerHomeFragment newerHomeFragment) {
        BaseFragment_MembersInjector.injectMPresenter(newerHomeFragment, this.newerHomePresenterProvider.get());
        return newerHomeFragment;
    }

    /* renamed from: com.seven.movie.home.di.component.DaggerNewerHomeComponent$Builder */
    /* loaded from: classes12.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private NewerHomeModule newerHomeModule;

        private Builder() {
        }

        public NewerHomeComponent build() {
            if (this.newerHomeModule == null) {
                throw new IllegalStateException(NewerHomeModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerNewerHomeComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder newerHomeModule(NewerHomeModule newerHomeModule) {
            this.newerHomeModule = (NewerHomeModule) Preconditions.checkNotNull(newerHomeModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.home.di.component.DaggerNewerHomeComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes12.dex */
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
    /* renamed from: com.seven.movie.home.di.component.DaggerNewerHomeComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes12.dex */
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
    /* renamed from: com.seven.movie.home.di.component.DaggerNewerHomeComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes12.dex */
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
    /* renamed from: com.seven.movie.home.di.component.DaggerNewerHomeComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes12.dex */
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
    /* renamed from: com.seven.movie.home.di.component.DaggerNewerHomeComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes12.dex */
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
    /* renamed from: com.seven.movie.home.di.component.DaggerNewerHomeComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes12.dex */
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
