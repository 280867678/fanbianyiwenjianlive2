package com.seven.movie.lvideo.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.di.module.UploadExplanationModule_ProvideUploadExplanationModelFactory;
import com.seven.movie.lvideo.di.module.UploadExplanationModule_ProvideUploadExplanationViewFactory;
import com.seven.movie.lvideo.mvp.contract.UploadExplanationContract$Model;
import com.seven.movie.lvideo.mvp.contract.UploadExplanationContract$View;
import com.seven.movie.lvideo.mvp.model.UploadExplanationModel;
import com.seven.movie.lvideo.mvp.model.UploadExplanationModel_Factory;
import com.seven.movie.lvideo.mvp.presenter.UploadExplanationPresenter;
import com.seven.movie.lvideo.mvp.presenter.UploadExplanationPresenter_Factory;
import com.seven.movie.lvideo.mvp.ui.activity.UploadExplanationActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerUploadExplanationComponent implements UploadExplanationComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<UploadExplanationContract$Model> provideUploadExplanationModelProvider;
    private Provider<UploadExplanationContract$View> provideUploadExplanationViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<UploadExplanationModel> uploadExplanationModelProvider;
    private Provider<UploadExplanationPresenter> uploadExplanationPresenterProvider;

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

    private DaggerUploadExplanationComponent(DaggerUploadExplanationComponent$Builder daggerUploadExplanationComponent$Builder) {
        initialize(daggerUploadExplanationComponent$Builder);
    }

    public static DaggerUploadExplanationComponent$Builder builder() {
        return new DaggerUploadExplanationComponent$Builder(null);
    }

    private void initialize(DaggerUploadExplanationComponent$Builder daggerUploadExplanationComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerUploadExplanationComponent$Builder.access$100(daggerUploadExplanationComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerUploadExplanationComponent$Builder.access$100(daggerUploadExplanationComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerUploadExplanationComponent$Builder.access$100(daggerUploadExplanationComponent$Builder));
        this.uploadExplanationModelProvider = DoubleCheck.provider(UploadExplanationModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideUploadExplanationModelProvider = DoubleCheck.provider(UploadExplanationModule_ProvideUploadExplanationModelFactory.create(DaggerUploadExplanationComponent$Builder.access$200(daggerUploadExplanationComponent$Builder), this.uploadExplanationModelProvider));
        this.provideUploadExplanationViewProvider = DoubleCheck.provider(UploadExplanationModule_ProvideUploadExplanationViewFactory.create(DaggerUploadExplanationComponent$Builder.access$200(daggerUploadExplanationComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerUploadExplanationComponent$Builder.access$100(daggerUploadExplanationComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerUploadExplanationComponent$Builder.access$100(daggerUploadExplanationComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerUploadExplanationComponent$Builder.access$100(daggerUploadExplanationComponent$Builder));
        this.uploadExplanationPresenterProvider = DoubleCheck.provider(UploadExplanationPresenter_Factory.create(this.provideUploadExplanationModelProvider, this.provideUploadExplanationViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(UploadExplanationActivity uploadExplanationActivity) {
        injectUploadExplanationActivity(uploadExplanationActivity);
    }

    private UploadExplanationActivity injectUploadExplanationActivity(UploadExplanationActivity uploadExplanationActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadExplanationActivity, (IPresenter) this.uploadExplanationPresenterProvider.get());
        return uploadExplanationActivity;
    }
}
