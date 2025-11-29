package com.seven.movie.lvideo.p092di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.lvideo.mvp.contract.LVideoContract;
import com.seven.movie.lvideo.mvp.model.LVideoModel;
import com.seven.movie.lvideo.mvp.model.LVideoModel_Factory;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoFragment;
import com.seven.movie.lvideo.mvp.presenter.LVideoPresenter;
import com.seven.movie.lvideo.mvp.presenter.LVideoPresenter_Factory;
import com.seven.movie.lvideo.p092di.component.LVideoComponent;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.lvideo.di.component.DaggerLVideoComponent */
/* loaded from: classes14.dex */
public final class DaggerLVideoComponent implements LVideoComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<LVideoModel> lVideoModelProvider;
    private Provider<LVideoPresenter> lVideoPresenterProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<LVideoContract.View> viewProvider;

    private DaggerLVideoComponent(Builder builder) {
        initialize(builder);
    }

    public static LVideoComponent.Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.lVideoModelProvider = DoubleCheck.provider(LVideoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.viewProvider = InstanceFactory.create(builder.view);
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.lVideoPresenterProvider = DoubleCheck.provider(LVideoPresenter_Factory.create(this.lVideoModelProvider, this.viewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.lvideo.p092di.component.LVideoComponent
    public void inject(LVideoFragment lVideoFragment) {
        injectLVideoFragment(lVideoFragment);
    }

    private LVideoFragment injectLVideoFragment(LVideoFragment lVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVideoFragment, this.lVideoPresenterProvider.get());
        return lVideoFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLVideoComponent$Builder */
    /* loaded from: classes14.dex */
    public static final class Builder implements LVideoComponent.Builder {
        private AppComponent appComponent;
        private LVideoContract.View view;

        private Builder() {
        }

        @Override // com.seven.movie.lvideo.p092di.component.LVideoComponent.Builder
        public LVideoComponent build() {
            if (this.appComponent == null) {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            } else if (this.view != null) {
                return new DaggerLVideoComponent(this);
            } else {
                throw new IllegalStateException(LVideoContract.View.class.getCanonicalName() + " must be set");
            }
        }

        @Override // com.seven.movie.lvideo.p092di.component.LVideoComponent.Builder
        public Builder view(LVideoContract.View view) {
            this.view = (LVideoContract.View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // com.seven.movie.lvideo.p092di.component.LVideoComponent.Builder
        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLVideoComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLVideoComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLVideoComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLVideoComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLVideoComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.lvideo.di.component.DaggerLVideoComponent$com_jess_arms_di_component_AppComponent_appManager */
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
