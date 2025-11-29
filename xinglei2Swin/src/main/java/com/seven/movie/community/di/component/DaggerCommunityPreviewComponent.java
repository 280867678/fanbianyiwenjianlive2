package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityPreviewModule_ProvideCommunityPreviewModelFactory;
import com.seven.movie.community.di.module.CommunityPreviewModule_ProvideCommunityPreviewViewFactory;
import com.seven.movie.community.mvp.contract.CommunityPreviewContract$Model;
import com.seven.movie.community.mvp.contract.CommunityPreviewContract$View;
import com.seven.movie.community.mvp.model.CommunityPreviewModel;
import com.seven.movie.community.mvp.model.CommunityPreviewModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityPreviewPresenter;
import com.seven.movie.community.mvp.presenter.CommunityPreviewPresenter_Factory;
import com.seven.movie.community.mvp.ui.activity.CommunityPreviewActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityPreviewComponent implements CommunityPreviewComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityPreviewModel> communityPreviewModelProvider;
    private Provider<CommunityPreviewPresenter> communityPreviewPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityPreviewContract$Model> provideCommunityPreviewModelProvider;
    private Provider<CommunityPreviewContract$View> provideCommunityPreviewViewProvider;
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

    private DaggerCommunityPreviewComponent(DaggerCommunityPreviewComponent$Builder daggerCommunityPreviewComponent$Builder) {
        initialize(daggerCommunityPreviewComponent$Builder);
    }

    public static DaggerCommunityPreviewComponent$Builder builder() {
        return new DaggerCommunityPreviewComponent$Builder(null);
    }

    private void initialize(DaggerCommunityPreviewComponent$Builder daggerCommunityPreviewComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityPreviewComponent$Builder.access$100(daggerCommunityPreviewComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityPreviewComponent$Builder.access$100(daggerCommunityPreviewComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityPreviewComponent$Builder.access$100(daggerCommunityPreviewComponent$Builder));
        this.communityPreviewModelProvider = DoubleCheck.provider(CommunityPreviewModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityPreviewModelProvider = DoubleCheck.provider(CommunityPreviewModule_ProvideCommunityPreviewModelFactory.create(DaggerCommunityPreviewComponent$Builder.access$200(daggerCommunityPreviewComponent$Builder), this.communityPreviewModelProvider));
        this.provideCommunityPreviewViewProvider = DoubleCheck.provider(CommunityPreviewModule_ProvideCommunityPreviewViewFactory.create(DaggerCommunityPreviewComponent$Builder.access$200(daggerCommunityPreviewComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityPreviewComponent$Builder.access$100(daggerCommunityPreviewComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityPreviewComponent$Builder.access$100(daggerCommunityPreviewComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityPreviewComponent$Builder.access$100(daggerCommunityPreviewComponent$Builder));
        this.communityPreviewPresenterProvider = DoubleCheck.provider(CommunityPreviewPresenter_Factory.create(this.provideCommunityPreviewModelProvider, this.provideCommunityPreviewViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityPreviewActivity communityPreviewActivity) {
        injectCommunityPreviewActivity(communityPreviewActivity);
    }

    private CommunityPreviewActivity injectCommunityPreviewActivity(CommunityPreviewActivity communityPreviewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityPreviewActivity, (IPresenter) this.communityPreviewPresenterProvider.get());
        return communityPreviewActivity;
    }
}
