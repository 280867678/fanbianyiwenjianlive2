package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.PostCommunityModule_ProvidePostCommunityModelFactory;
import com.seven.movie.community.di.module.PostCommunityModule_ProvidePostCommunityViewFactory;
import com.seven.movie.community.mvp.contract.PostCommunityContract$Model;
import com.seven.movie.community.mvp.contract.PostCommunityContract$View;
import com.seven.movie.community.mvp.model.PostCommunityModel;
import com.seven.movie.community.mvp.model.PostCommunityModel_Factory;
import com.seven.movie.community.mvp.presenter.PostCommunityPresenter;
import com.seven.movie.community.mvp.presenter.PostCommunityPresenter_Factory;
import com.seven.movie.community.mvp.ui.activity.PostCommunityActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerPostCommunityComponent implements PostCommunityComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<PostCommunityModel> postCommunityModelProvider;
    private Provider<PostCommunityPresenter> postCommunityPresenterProvider;
    private Provider<PostCommunityContract$Model> providePostCommunityModelProvider;
    private Provider<PostCommunityContract$View> providePostCommunityViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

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

    private DaggerPostCommunityComponent(DaggerPostCommunityComponent$Builder daggerPostCommunityComponent$Builder) {
        initialize(daggerPostCommunityComponent$Builder);
    }

    public static DaggerPostCommunityComponent$Builder builder() {
        return new DaggerPostCommunityComponent$Builder(null);
    }

    private void initialize(DaggerPostCommunityComponent$Builder daggerPostCommunityComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerPostCommunityComponent$Builder.access$100(daggerPostCommunityComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerPostCommunityComponent$Builder.access$100(daggerPostCommunityComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerPostCommunityComponent$Builder.access$100(daggerPostCommunityComponent$Builder));
        this.postCommunityModelProvider = DoubleCheck.provider(PostCommunityModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.providePostCommunityModelProvider = DoubleCheck.provider(PostCommunityModule_ProvidePostCommunityModelFactory.create(DaggerPostCommunityComponent$Builder.access$200(daggerPostCommunityComponent$Builder), this.postCommunityModelProvider));
        this.providePostCommunityViewProvider = DoubleCheck.provider(PostCommunityModule_ProvidePostCommunityViewFactory.create(DaggerPostCommunityComponent$Builder.access$200(daggerPostCommunityComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerPostCommunityComponent$Builder.access$100(daggerPostCommunityComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerPostCommunityComponent$Builder.access$100(daggerPostCommunityComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerPostCommunityComponent$Builder.access$100(daggerPostCommunityComponent$Builder));
        this.postCommunityPresenterProvider = DoubleCheck.provider(PostCommunityPresenter_Factory.create(this.providePostCommunityModelProvider, this.providePostCommunityViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(PostCommunityActivity postCommunityActivity) {
        injectPostCommunityActivity(postCommunityActivity);
    }

    private PostCommunityActivity injectPostCommunityActivity(PostCommunityActivity postCommunityActivity) {
        BaseActivity_MembersInjector.injectMPresenter(postCommunityActivity, (IPresenter) this.postCommunityPresenterProvider.get());
        return postCommunityActivity;
    }
}
