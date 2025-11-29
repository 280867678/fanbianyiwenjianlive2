package com.seven.movie.svideo.p108di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.player.mvp.model.VideoModel;
import com.seven.movie.player.mvp.model.VideoModel_Factory;
import com.seven.movie.svideo.mvp.contract.SVideoCollectContract;
import com.seven.movie.svideo.mvp.p109ui.fragment.SVideoCollectFragment;
import com.seven.movie.svideo.mvp.presenter.SVideoCollectPresenter;
import com.seven.movie.svideo.mvp.presenter.SVideoCollectPresenter_Factory;
import com.seven.movie.svideo.p108di.module.SVideoCollectModule;
import com.seven.movie.svideo.p108di.module.SVideoCollectModule_ProvideSVideoCollectViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoCollectComponent */
/* loaded from: classes4.dex */
public final class DaggerSVideoCollectComponent implements SVideoCollectComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SVideoCollectContract.View> provideSVideoCollectViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SVideoCollectPresenter> sVideoCollectPresenterProvider;
    private Provider<VideoModel> videoModelProvider;

    private DaggerSVideoCollectComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.videoModelProvider = DoubleCheck.provider(VideoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSVideoCollectViewProvider = DoubleCheck.provider(SVideoCollectModule_ProvideSVideoCollectViewFactory.create(builder.sVideoCollectModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.sVideoCollectPresenterProvider = DoubleCheck.provider(SVideoCollectPresenter_Factory.create(this.videoModelProvider, this.provideSVideoCollectViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.svideo.p108di.component.SVideoCollectComponent
    public void inject(SVideoCollectFragment sVideoCollectFragment) {
        injectSVideoCollectFragment(sVideoCollectFragment);
    }

    private SVideoCollectFragment injectSVideoCollectFragment(SVideoCollectFragment sVideoCollectFragment) {
        BaseFragment_MembersInjector.injectMPresenter(sVideoCollectFragment, this.sVideoCollectPresenterProvider.get());
        return sVideoCollectFragment;
    }

    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoCollectComponent$Builder */
    /* loaded from: classes4.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private SVideoCollectModule sVideoCollectModule;

        private Builder() {
        }

        public SVideoCollectComponent build() {
            if (this.sVideoCollectModule == null) {
                throw new IllegalStateException(SVideoCollectModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerSVideoCollectComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder sVideoCollectModule(SVideoCollectModule sVideoCollectModule) {
            this.sVideoCollectModule = (SVideoCollectModule) Preconditions.checkNotNull(sVideoCollectModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoCollectComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes4.dex */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoCollectComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes4.dex */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoCollectComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes4.dex */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoCollectComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes4.dex */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoCollectComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes4.dex */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoCollectComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes4.dex */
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
