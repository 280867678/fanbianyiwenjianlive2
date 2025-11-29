package com.seven.movie.actress.p058di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.actress.mvp.contract.ActressInfoContract;
import com.seven.movie.actress.mvp.model.ActressInfoModel;
import com.seven.movie.actress.mvp.model.ActressInfoModel_Factory;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressInfoFragment;
import com.seven.movie.actress.mvp.presenter.ActressInfoPresenter;
import com.seven.movie.actress.mvp.presenter.ActressInfoPresenter_Factory;
import com.seven.movie.actress.p058di.component.ActressInfoComponent;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.actress.di.component.DaggerActressInfoComponent */
/* loaded from: classes8.dex */
public final class DaggerActressInfoComponent implements ActressInfoComponent {
    private Provider<ActressInfoModel> actressInfoModelProvider;
    private Provider<ActressInfoPresenter> actressInfoPresenterProvider;
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<ActressInfoContract.View> viewProvider;

    private DaggerActressInfoComponent(Builder builder) {
        initialize(builder);
    }

    public static ActressInfoComponent.Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.actressInfoModelProvider = DoubleCheck.provider(ActressInfoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.viewProvider = InstanceFactory.create(builder.view);
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.actressInfoPresenterProvider = DoubleCheck.provider(ActressInfoPresenter_Factory.create(this.actressInfoModelProvider, this.viewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.actress.p058di.component.ActressInfoComponent
    public void inject(ActressInfoFragment actressInfoFragment) {
        injectActressInfoFragment(actressInfoFragment);
    }

    private ActressInfoFragment injectActressInfoFragment(ActressInfoFragment actressInfoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(actressInfoFragment, this.actressInfoPresenterProvider.get());
        return actressInfoFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressInfoComponent$Builder */
    /* loaded from: classes8.dex */
    public static final class Builder implements ActressInfoComponent.Builder {
        private AppComponent appComponent;
        private ActressInfoContract.View view;

        private Builder() {
        }

        @Override // com.seven.movie.actress.p058di.component.ActressInfoComponent.Builder
        public ActressInfoComponent build() {
            if (this.appComponent == null) {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            } else if (this.view != null) {
                return new DaggerActressInfoComponent(this);
            } else {
                throw new IllegalStateException(ActressInfoContract.View.class.getCanonicalName() + " must be set");
            }
        }

        @Override // com.seven.movie.actress.p058di.component.ActressInfoComponent.Builder
        public Builder view(ActressInfoContract.View view) {
            this.view = (ActressInfoContract.View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // com.seven.movie.actress.p058di.component.ActressInfoComponent.Builder
        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressInfoComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressInfoComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressInfoComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressInfoComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressInfoComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.actress.di.component.DaggerActressInfoComponent$com_jess_arms_di_component_AppComponent_appManager */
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
