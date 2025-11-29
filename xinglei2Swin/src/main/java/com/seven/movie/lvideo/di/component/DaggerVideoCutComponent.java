package com.seven.movie.lvideo.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.di.module.VideoCutModule_ProvideVideoCutModelFactory;
import com.seven.movie.lvideo.di.module.VideoCutModule_ProvideVideoCutViewFactory;
import com.seven.movie.lvideo.mvp.contract.VideoCutContract$Model;
import com.seven.movie.lvideo.mvp.contract.VideoCutContract$View;
import com.seven.movie.lvideo.mvp.model.VideoCutModel;
import com.seven.movie.lvideo.mvp.model.VideoCutModel_Factory;
import com.seven.movie.lvideo.mvp.presenter.VideoCutPresenter;
import com.seven.movie.lvideo.mvp.presenter.VideoCutPresenter_Factory;
import com.seven.movie.lvideo.mvp.ui.activity.VideoCutActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerVideoCutComponent implements VideoCutComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<VideoCutContract$Model> provideVideoCutModelProvider;
    private Provider<VideoCutContract$View> provideVideoCutViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<VideoCutModel> videoCutModelProvider;
    private Provider<VideoCutPresenter> videoCutPresenterProvider;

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

    private DaggerVideoCutComponent(DaggerVideoCutComponent$Builder daggerVideoCutComponent$Builder) {
        initialize(daggerVideoCutComponent$Builder);
    }

    public static DaggerVideoCutComponent$Builder builder() {
        return new DaggerVideoCutComponent$Builder(null);
    }

    private void initialize(DaggerVideoCutComponent$Builder daggerVideoCutComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerVideoCutComponent$Builder.access$100(daggerVideoCutComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerVideoCutComponent$Builder.access$100(daggerVideoCutComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerVideoCutComponent$Builder.access$100(daggerVideoCutComponent$Builder));
        this.videoCutModelProvider = DoubleCheck.provider(VideoCutModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideVideoCutModelProvider = DoubleCheck.provider(VideoCutModule_ProvideVideoCutModelFactory.create(DaggerVideoCutComponent$Builder.access$200(daggerVideoCutComponent$Builder), this.videoCutModelProvider));
        this.provideVideoCutViewProvider = DoubleCheck.provider(VideoCutModule_ProvideVideoCutViewFactory.create(DaggerVideoCutComponent$Builder.access$200(daggerVideoCutComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerVideoCutComponent$Builder.access$100(daggerVideoCutComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerVideoCutComponent$Builder.access$100(daggerVideoCutComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerVideoCutComponent$Builder.access$100(daggerVideoCutComponent$Builder));
        this.videoCutPresenterProvider = DoubleCheck.provider(VideoCutPresenter_Factory.create(this.provideVideoCutModelProvider, this.provideVideoCutViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(VideoCutActivity videoCutActivity) {
        injectVideoCutActivity(videoCutActivity);
    }

    private VideoCutActivity injectVideoCutActivity(VideoCutActivity videoCutActivity) {
        BaseActivity_MembersInjector.injectMPresenter(videoCutActivity, (IPresenter) this.videoCutPresenterProvider.get());
        return videoCutActivity;
    }
}
