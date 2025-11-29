package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.community.di.module.OneDollarDatingModule;
import com.seven.movie.community.di.module.OneDollarDatingModule_ProvideOneDollarDatingModelFactory;
import com.seven.movie.community.di.module.OneDollarDatingModule_ProvideOneDollarDatingViewFactory;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract;
import com.seven.movie.community.mvp.model.OneDollarDatingModel;
import com.seven.movie.community.mvp.model.OneDollarDatingModel_Factory;
import com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter;
import com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter_Factory;
import com.seven.movie.community.mvp.ui.fragment.OneDollarDatingFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes11.dex */
public final class DaggerOneDollarDatingComponent implements OneDollarDatingComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<OneDollarDatingModel> oneDollarDatingModelProvider;
    private Provider<OneDollarDatingPresenter> oneDollarDatingPresenterProvider;
    private Provider<OneDollarDatingContract.Model> provideOneDollarDatingModelProvider;
    private Provider<OneDollarDatingContract.View> provideOneDollarDatingViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerOneDollarDatingComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.oneDollarDatingModelProvider = DoubleCheck.provider(OneDollarDatingModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideOneDollarDatingModelProvider = DoubleCheck.provider(OneDollarDatingModule_ProvideOneDollarDatingModelFactory.create(builder.oneDollarDatingModule, this.oneDollarDatingModelProvider));
        this.provideOneDollarDatingViewProvider = DoubleCheck.provider(OneDollarDatingModule_ProvideOneDollarDatingViewFactory.create(builder.oneDollarDatingModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.oneDollarDatingPresenterProvider = DoubleCheck.provider(OneDollarDatingPresenter_Factory.create(this.provideOneDollarDatingModelProvider, this.provideOneDollarDatingViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.community.di.component.OneDollarDatingComponent
    public void inject(OneDollarDatingFragment oneDollarDatingFragment) {
        injectOneDollarDatingFragment(oneDollarDatingFragment);
    }

    private OneDollarDatingFragment injectOneDollarDatingFragment(OneDollarDatingFragment oneDollarDatingFragment) {
        BaseFragment_MembersInjector.injectMPresenter(oneDollarDatingFragment, this.oneDollarDatingPresenterProvider.get());
        return oneDollarDatingFragment;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private OneDollarDatingModule oneDollarDatingModule;

        private Builder() {
        }

        public OneDollarDatingComponent build() {
            if (this.oneDollarDatingModule == null) {
                throw new IllegalStateException(OneDollarDatingModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerOneDollarDatingComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder oneDollarDatingModule(OneDollarDatingModule oneDollarDatingModule) {
            this.oneDollarDatingModule = (OneDollarDatingModule) Preconditions.checkNotNull(oneDollarDatingModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes11.dex */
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
    /* loaded from: classes11.dex */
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
    /* loaded from: classes11.dex */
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
    /* loaded from: classes11.dex */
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
    /* loaded from: classes11.dex */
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
    /* loaded from: classes11.dex */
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
