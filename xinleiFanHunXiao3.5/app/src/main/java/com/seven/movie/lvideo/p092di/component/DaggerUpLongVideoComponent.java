package com.seven.movie.lvideo.p092di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract;
import com.seven.movie.lvideo.mvp.model.UpLongVideoModel;
import com.seven.movie.lvideo.mvp.model.UpLongVideoModel_Factory;
import com.seven.movie.lvideo.mvp.p093ui.fragment.UpLongVideoFragment;
import com.seven.movie.lvideo.mvp.presenter.UpLongVideoPresenter;
import com.seven.movie.lvideo.mvp.presenter.UpLongVideoPresenter_Factory;
import com.seven.movie.lvideo.p092di.module.UpLongVideoModule;
import com.seven.movie.lvideo.p092di.module.UpLongVideoModule_ProvideUpLongVideoModelFactory;
import com.seven.movie.lvideo.p092di.module.UpLongVideoModule_ProvideUpLongVideoViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.lvideo.di.component.DaggerUpLongVideoComponent */
/* loaded from: classes14.dex */
public final class DaggerUpLongVideoComponent implements UpLongVideoComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<UpLongVideoContract.Model> provideUpLongVideoModelProvider;
    private Provider<UpLongVideoContract.View> provideUpLongVideoViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<UpLongVideoModel> upLongVideoModelProvider;
    private Provider<UpLongVideoPresenter> upLongVideoPresenterProvider;

    private DaggerUpLongVideoComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.upLongVideoModelProvider = DoubleCheck.provider(UpLongVideoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideUpLongVideoModelProvider = DoubleCheck.provider(UpLongVideoModule_ProvideUpLongVideoModelFactory.create(builder.upLongVideoModule, this.upLongVideoModelProvider));
        this.provideUpLongVideoViewProvider = DoubleCheck.provider(UpLongVideoModule_ProvideUpLongVideoViewFactory.create(builder.upLongVideoModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.upLongVideoPresenterProvider = DoubleCheck.provider(UpLongVideoPresenter_Factory.create(this.provideUpLongVideoModelProvider, this.provideUpLongVideoViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.lvideo.p092di.component.UpLongVideoComponent
    public void inject(UpLongVideoFragment upLongVideoFragment) {
        injectUpLongVideoFragment(upLongVideoFragment);
    }

    private UpLongVideoFragment injectUpLongVideoFragment(UpLongVideoFragment upLongVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(upLongVideoFragment, this.upLongVideoPresenterProvider.get());
        return upLongVideoFragment;
    }

    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUpLongVideoComponent$Builder */
    /* loaded from: classes14.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private UpLongVideoModule upLongVideoModule;

        private Builder() {
        }

        public UpLongVideoComponent build() {
            if (this.upLongVideoModule == null) {
                throw new IllegalStateException(UpLongVideoModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerUpLongVideoComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder upLongVideoModule(UpLongVideoModule upLongVideoModule) {
            this.upLongVideoModule = (UpLongVideoModule) Preconditions.checkNotNull(upLongVideoModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUpLongVideoComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUpLongVideoComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUpLongVideoComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUpLongVideoComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUpLongVideoComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerUpLongVideoComponent$com_jess_arms_di_component_AppComponent_appManager */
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
