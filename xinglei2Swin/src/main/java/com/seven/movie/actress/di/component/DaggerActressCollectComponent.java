package com.seven.movie.actress.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.actress.di.module.ActressCollectModule_ProvideActressCollectViewFactory;
import com.seven.movie.actress.mvp.contract.ActressCollectContract$View;
import com.seven.movie.actress.mvp.presenter.ActressCollectPresenter;
import com.seven.movie.actress.mvp.presenter.ActressCollectPresenter_Factory;
import com.seven.movie.actress.mvp.ui.fragment.ActressCollectFragment;
import com.seven.movie.player.mvp.model.VideoModel;
import com.seven.movie.player.mvp.model.VideoModel_Factory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerActressCollectComponent implements ActressCollectComponent {
    private Provider<ActressCollectPresenter> actressCollectPresenterProvider;
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<ActressCollectContract$View> provideActressCollectViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<VideoModel> videoModelProvider;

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

    private DaggerActressCollectComponent(DaggerActressCollectComponent$Builder daggerActressCollectComponent$Builder) {
        initialize(daggerActressCollectComponent$Builder);
    }

    public static DaggerActressCollectComponent$Builder builder() {
        return new DaggerActressCollectComponent$Builder(null);
    }

    private void initialize(DaggerActressCollectComponent$Builder daggerActressCollectComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerActressCollectComponent$Builder.access$100(daggerActressCollectComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerActressCollectComponent$Builder.access$100(daggerActressCollectComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerActressCollectComponent$Builder.access$100(daggerActressCollectComponent$Builder));
        this.videoModelProvider = DoubleCheck.provider(VideoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideActressCollectViewProvider = DoubleCheck.provider(ActressCollectModule_ProvideActressCollectViewFactory.create(DaggerActressCollectComponent$Builder.access$200(daggerActressCollectComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerActressCollectComponent$Builder.access$100(daggerActressCollectComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerActressCollectComponent$Builder.access$100(daggerActressCollectComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerActressCollectComponent$Builder.access$100(daggerActressCollectComponent$Builder));
        this.actressCollectPresenterProvider = DoubleCheck.provider(ActressCollectPresenter_Factory.create(this.videoModelProvider, this.provideActressCollectViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(ActressCollectFragment actressCollectFragment) {
        injectActressCollectFragment(actressCollectFragment);
    }

    private ActressCollectFragment injectActressCollectFragment(ActressCollectFragment actressCollectFragment) {
        BaseFragment_MembersInjector.injectMPresenter(actressCollectFragment, (IPresenter) this.actressCollectPresenterProvider.get());
        return actressCollectFragment;
    }
}
