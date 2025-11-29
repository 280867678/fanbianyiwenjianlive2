package com.seven.movie.lvideo.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.di.module.UploadVideoModule_ProvideUploadVideoModelFactory;
import com.seven.movie.lvideo.di.module.UploadVideoModule_ProvideUploadVideoViewFactory;
import com.seven.movie.lvideo.mvp.contract.UploadVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.UploadVideoContract$View;
import com.seven.movie.lvideo.mvp.model.UploadVideoModel;
import com.seven.movie.lvideo.mvp.model.UploadVideoModel_Factory;
import com.seven.movie.lvideo.mvp.presenter.UploadVideoPresenter;
import com.seven.movie.lvideo.mvp.presenter.UploadVideoPresenter_Factory;
import com.seven.movie.lvideo.mvp.ui.fragment.UploadVideoFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerUploadVideoComponent implements UploadVideoComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<UploadVideoContract$Model> provideUploadVideoModelProvider;
    private Provider<UploadVideoContract$View> provideUploadVideoViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<UploadVideoModel> uploadVideoModelProvider;
    private Provider<UploadVideoPresenter> uploadVideoPresenterProvider;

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

    private DaggerUploadVideoComponent(DaggerUploadVideoComponent$Builder daggerUploadVideoComponent$Builder) {
        initialize(daggerUploadVideoComponent$Builder);
    }

    public static DaggerUploadVideoComponent$Builder builder() {
        return new DaggerUploadVideoComponent$Builder(null);
    }

    private void initialize(DaggerUploadVideoComponent$Builder daggerUploadVideoComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerUploadVideoComponent$Builder.access$100(daggerUploadVideoComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerUploadVideoComponent$Builder.access$100(daggerUploadVideoComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerUploadVideoComponent$Builder.access$100(daggerUploadVideoComponent$Builder));
        this.uploadVideoModelProvider = DoubleCheck.provider(UploadVideoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideUploadVideoModelProvider = DoubleCheck.provider(UploadVideoModule_ProvideUploadVideoModelFactory.create(DaggerUploadVideoComponent$Builder.access$200(daggerUploadVideoComponent$Builder), this.uploadVideoModelProvider));
        this.provideUploadVideoViewProvider = DoubleCheck.provider(UploadVideoModule_ProvideUploadVideoViewFactory.create(DaggerUploadVideoComponent$Builder.access$200(daggerUploadVideoComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerUploadVideoComponent$Builder.access$100(daggerUploadVideoComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerUploadVideoComponent$Builder.access$100(daggerUploadVideoComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerUploadVideoComponent$Builder.access$100(daggerUploadVideoComponent$Builder));
        this.uploadVideoPresenterProvider = DoubleCheck.provider(UploadVideoPresenter_Factory.create(this.provideUploadVideoModelProvider, this.provideUploadVideoViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(UploadVideoFragment uploadVideoFragment) {
        injectUploadVideoFragment(uploadVideoFragment);
    }

    private UploadVideoFragment injectUploadVideoFragment(UploadVideoFragment uploadVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(uploadVideoFragment, (IPresenter) this.uploadVideoPresenterProvider.get());
        return uploadVideoFragment;
    }
}
