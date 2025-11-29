package com.seven.movie.im.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.im.di.module.WorkOrderChatModule_ProvideWorkOrderChatModelFactory;
import com.seven.movie.im.di.module.WorkOrderChatModule_ProvideWorkOrderChatViewFactory;
import com.seven.movie.im.mvp.contract.WorkOrderChatContract$Model;
import com.seven.movie.im.mvp.contract.WorkOrderChatContract$View;
import com.seven.movie.im.mvp.model.WorkOrderChatModel;
import com.seven.movie.im.mvp.model.WorkOrderChatModel_Factory;
import com.seven.movie.im.mvp.presenter.WorkOrderChatPresenter;
import com.seven.movie.im.mvp.presenter.WorkOrderChatPresenter_Factory;
import com.seven.movie.im.mvp.ui.activity.WorkOrderChatActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerWorkOrderChatComponent implements WorkOrderChatComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<WorkOrderChatContract$Model> provideWorkOrderChatModelProvider;
    private Provider<WorkOrderChatContract$View> provideWorkOrderChatViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<WorkOrderChatModel> workOrderChatModelProvider;
    private Provider<WorkOrderChatPresenter> workOrderChatPresenterProvider;

    private static class com_jess_arms_di_component_AppComponent_appManager implements Provider<AppManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_appManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public AppManager get() {
            return (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_application implements Provider<Application> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_application(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public Application get() {
            return (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_gson implements Provider<Gson> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_gson(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public Gson get() {
            return (Gson) Preconditions.checkNotNull(this.appComponent.gson(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_imageLoader implements Provider<ImageLoader> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_imageLoader(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public ImageLoader get() {
            return (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_repositoryManager implements Provider<IRepositoryManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_repositoryManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public IRepositoryManager get() {
            return (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_rxErrorHandler implements Provider<RxErrorHandler> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_rxErrorHandler(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public RxErrorHandler get() {
            return (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private DaggerWorkOrderChatComponent(DaggerWorkOrderChatComponent$Builder daggerWorkOrderChatComponent$Builder) {
        initialize(daggerWorkOrderChatComponent$Builder);
    }

    public static DaggerWorkOrderChatComponent$Builder builder() {
        return new DaggerWorkOrderChatComponent$Builder(null);
    }

    private void initialize(DaggerWorkOrderChatComponent$Builder daggerWorkOrderChatComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerWorkOrderChatComponent$Builder.access$100(daggerWorkOrderChatComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerWorkOrderChatComponent$Builder.access$100(daggerWorkOrderChatComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerWorkOrderChatComponent$Builder.access$100(daggerWorkOrderChatComponent$Builder));
        this.workOrderChatModelProvider = DoubleCheck.provider(WorkOrderChatModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideWorkOrderChatModelProvider = DoubleCheck.provider(WorkOrderChatModule_ProvideWorkOrderChatModelFactory.create(DaggerWorkOrderChatComponent$Builder.access$200(daggerWorkOrderChatComponent$Builder), this.workOrderChatModelProvider));
        this.provideWorkOrderChatViewProvider = DoubleCheck.provider(WorkOrderChatModule_ProvideWorkOrderChatViewFactory.create(DaggerWorkOrderChatComponent$Builder.access$200(daggerWorkOrderChatComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerWorkOrderChatComponent$Builder.access$100(daggerWorkOrderChatComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerWorkOrderChatComponent$Builder.access$100(daggerWorkOrderChatComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerWorkOrderChatComponent$Builder.access$100(daggerWorkOrderChatComponent$Builder));
        this.workOrderChatPresenterProvider = DoubleCheck.provider(WorkOrderChatPresenter_Factory.create(this.provideWorkOrderChatModelProvider, this.provideWorkOrderChatViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(WorkOrderChatActivity workOrderChatActivity) {
        injectWorkOrderChatActivity(workOrderChatActivity);
    }

    private WorkOrderChatActivity injectWorkOrderChatActivity(WorkOrderChatActivity workOrderChatActivity) {
        BaseActivity_MembersInjector.injectMPresenter(workOrderChatActivity, (IPresenter) this.workOrderChatPresenterProvider.get());
        return workOrderChatActivity;
    }
}
