package com.seven.movie.lvideo.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.di.module.UploadLVideoModule_ProvideUploadLVideoModelFactory;
import com.seven.movie.lvideo.di.module.UploadLVideoModule_ProvideUploadLVideoViewFactory;
import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract$View;
import com.seven.movie.lvideo.mvp.model.UploadLVideoModel;
import com.seven.movie.lvideo.mvp.model.UploadLVideoModel_Factory;
import com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter;
import com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter_Factory;
import com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerUploadLVideoComponent implements UploadLVideoComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<UploadLVideoContract$Model> provideUploadLVideoModelProvider;
    private Provider<UploadLVideoContract$View> provideUploadLVideoViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<UploadLVideoModel> uploadLVideoModelProvider;
    private Provider<UploadLVideoPresenter> uploadLVideoPresenterProvider;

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

    private DaggerUploadLVideoComponent(DaggerUploadLVideoComponent$Builder daggerUploadLVideoComponent$Builder) {
        initialize(daggerUploadLVideoComponent$Builder);
    }

    public static DaggerUploadLVideoComponent$Builder builder() {
        return new DaggerUploadLVideoComponent$Builder(null);
    }

    private void initialize(DaggerUploadLVideoComponent$Builder daggerUploadLVideoComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerUploadLVideoComponent$Builder.access$100(daggerUploadLVideoComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerUploadLVideoComponent$Builder.access$100(daggerUploadLVideoComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerUploadLVideoComponent$Builder.access$100(daggerUploadLVideoComponent$Builder));
        this.uploadLVideoModelProvider = DoubleCheck.provider(UploadLVideoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideUploadLVideoModelProvider = DoubleCheck.provider(UploadLVideoModule_ProvideUploadLVideoModelFactory.create(DaggerUploadLVideoComponent$Builder.access$200(daggerUploadLVideoComponent$Builder), this.uploadLVideoModelProvider));
        this.provideUploadLVideoViewProvider = DoubleCheck.provider(UploadLVideoModule_ProvideUploadLVideoViewFactory.create(DaggerUploadLVideoComponent$Builder.access$200(daggerUploadLVideoComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerUploadLVideoComponent$Builder.access$100(daggerUploadLVideoComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerUploadLVideoComponent$Builder.access$100(daggerUploadLVideoComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerUploadLVideoComponent$Builder.access$100(daggerUploadLVideoComponent$Builder));
        this.uploadLVideoPresenterProvider = DoubleCheck.provider(UploadLVideoPresenter_Factory.create(this.provideUploadLVideoModelProvider, this.provideUploadLVideoViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(UploadLVideoActivity uploadLVideoActivity) {
        injectUploadLVideoActivity(uploadLVideoActivity);
    }

    private UploadLVideoActivity injectUploadLVideoActivity(UploadLVideoActivity uploadLVideoActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadLVideoActivity, (IPresenter) this.uploadLVideoPresenterProvider.get());
        return uploadLVideoActivity;
    }
}
