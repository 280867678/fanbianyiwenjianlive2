package com.seven.movie.p084im.p085di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.p084im.mvp.contract.WorkOrderChatContract;
import com.seven.movie.p084im.mvp.model.WorkOrderChatModel;
import com.seven.movie.p084im.mvp.model.WorkOrderChatModel_Factory;
import com.seven.movie.p084im.mvp.p087ui.activity.WorkOrderChatActivity;
import com.seven.movie.p084im.mvp.presenter.WorkOrderChatPresenter;
import com.seven.movie.p084im.mvp.presenter.WorkOrderChatPresenter_Factory;
import com.seven.movie.p084im.p085di.module.WorkOrderChatModule;
import com.seven.movie.p084im.p085di.module.WorkOrderChatModule_ProvideWorkOrderChatModelFactory;
import com.seven.movie.p084im.p085di.module.WorkOrderChatModule_ProvideWorkOrderChatViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.im.di.component.DaggerWorkOrderChatComponent */
/* loaded from: classes13.dex */
public final class DaggerWorkOrderChatComponent implements WorkOrderChatComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<WorkOrderChatContract.Model> provideWorkOrderChatModelProvider;
    private Provider<WorkOrderChatContract.View> provideWorkOrderChatViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<WorkOrderChatModel> workOrderChatModelProvider;
    private Provider<WorkOrderChatPresenter> workOrderChatPresenterProvider;

    private DaggerWorkOrderChatComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.workOrderChatModelProvider = DoubleCheck.provider(WorkOrderChatModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideWorkOrderChatModelProvider = DoubleCheck.provider(WorkOrderChatModule_ProvideWorkOrderChatModelFactory.create(builder.workOrderChatModule, this.workOrderChatModelProvider));
        this.provideWorkOrderChatViewProvider = DoubleCheck.provider(WorkOrderChatModule_ProvideWorkOrderChatViewFactory.create(builder.workOrderChatModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.workOrderChatPresenterProvider = DoubleCheck.provider(WorkOrderChatPresenter_Factory.create(this.provideWorkOrderChatModelProvider, this.provideWorkOrderChatViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.p084im.p085di.component.WorkOrderChatComponent
    public void inject(WorkOrderChatActivity workOrderChatActivity) {
        injectWorkOrderChatActivity(workOrderChatActivity);
    }

    private WorkOrderChatActivity injectWorkOrderChatActivity(WorkOrderChatActivity workOrderChatActivity) {
        BaseActivity_MembersInjector.injectMPresenter(workOrderChatActivity, this.workOrderChatPresenterProvider.get());
        return workOrderChatActivity;
    }

    /* renamed from: com.seven.movie.im.di.component.DaggerWorkOrderChatComponent$Builder */
    /* loaded from: classes13.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private WorkOrderChatModule workOrderChatModule;

        private Builder() {
        }

        public WorkOrderChatComponent build() {
            if (this.workOrderChatModule == null) {
                throw new IllegalStateException(WorkOrderChatModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerWorkOrderChatComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder workOrderChatModule(WorkOrderChatModule workOrderChatModule) {
            this.workOrderChatModule = (WorkOrderChatModule) Preconditions.checkNotNull(workOrderChatModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.im.di.component.DaggerWorkOrderChatComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.im.di.component.DaggerWorkOrderChatComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.im.di.component.DaggerWorkOrderChatComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.im.di.component.DaggerWorkOrderChatComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.im.di.component.DaggerWorkOrderChatComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.im.di.component.DaggerWorkOrderChatComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes13.dex */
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
