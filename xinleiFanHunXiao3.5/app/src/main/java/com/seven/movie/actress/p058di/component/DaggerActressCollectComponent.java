package com.seven.movie.actress.p058di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.actress.mvp.contract.ActressCollectContract;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressCollectFragment;
import com.seven.movie.actress.mvp.presenter.ActressCollectPresenter;
import com.seven.movie.actress.mvp.presenter.ActressCollectPresenter_Factory;
import com.seven.movie.actress.p058di.module.ActressCollectModule;
import com.seven.movie.actress.p058di.module.ActressCollectModule_ProvideActressCollectViewFactory;
import com.seven.movie.player.mvp.model.VideoModel;
import com.seven.movie.player.mvp.model.VideoModel_Factory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.actress.di.component.DaggerActressCollectComponent */
/* loaded from: classes8.dex */
public final class DaggerActressCollectComponent implements ActressCollectComponent {
    private Provider<ActressCollectPresenter> actressCollectPresenterProvider;
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<ActressCollectContract.View> provideActressCollectViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<VideoModel> videoModelProvider;

    private DaggerActressCollectComponent(Builder builder) {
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
        this.provideActressCollectViewProvider = DoubleCheck.provider(ActressCollectModule_ProvideActressCollectViewFactory.create(builder.actressCollectModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.actressCollectPresenterProvider = DoubleCheck.provider(ActressCollectPresenter_Factory.create(this.videoModelProvider, this.provideActressCollectViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.actress.p058di.component.ActressCollectComponent
    public void inject(ActressCollectFragment actressCollectFragment) {
        injectActressCollectFragment(actressCollectFragment);
    }

    private ActressCollectFragment injectActressCollectFragment(ActressCollectFragment actressCollectFragment) {
        BaseFragment_MembersInjector.injectMPresenter(actressCollectFragment, this.actressCollectPresenterProvider.get());
        return actressCollectFragment;
    }

    /* renamed from: com.seven.movie.actress.di.component.DaggerActressCollectComponent$Builder */
    /* loaded from: classes8.dex */
    public static final class Builder {
        private ActressCollectModule actressCollectModule;
        private AppComponent appComponent;

        private Builder() {
        }

        public ActressCollectComponent build() {
            if (this.actressCollectModule == null) {
                throw new IllegalStateException(ActressCollectModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerActressCollectComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder actressCollectModule(ActressCollectModule actressCollectModule) {
            this.actressCollectModule = (ActressCollectModule) Preconditions.checkNotNull(actressCollectModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressCollectComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressCollectComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressCollectComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressCollectComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressCollectComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressCollectComponent$com_jess_arms_di_component_AppComponent_appManager */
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
