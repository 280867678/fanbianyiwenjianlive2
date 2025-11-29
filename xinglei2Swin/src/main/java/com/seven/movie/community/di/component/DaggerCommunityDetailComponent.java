package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityDetailModule_ProvideCommunityDetailModelFactory;
import com.seven.movie.community.di.module.CommunityDetailModule_ProvideCommunityDetailViewFactory;
import com.seven.movie.community.mvp.contract.CommunityDetailContract$Model;
import com.seven.movie.community.mvp.contract.CommunityDetailContract$View;
import com.seven.movie.community.mvp.model.CommunityDetailModel;
import com.seven.movie.community.mvp.model.CommunityDetailModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityDetailPresenter;
import com.seven.movie.community.mvp.presenter.CommunityDetailPresenter_Factory;
import com.seven.movie.community.mvp.ui.activity.CommunityDetailActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityDetailComponent implements CommunityDetailComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityDetailModel> communityDetailModelProvider;
    private Provider<CommunityDetailPresenter> communityDetailPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityDetailContract$Model> provideCommunityDetailModelProvider;
    private Provider<CommunityDetailContract$View> provideCommunityDetailViewProvider;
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

    private DaggerCommunityDetailComponent(DaggerCommunityDetailComponent$Builder daggerCommunityDetailComponent$Builder) {
        initialize(daggerCommunityDetailComponent$Builder);
    }

    public static DaggerCommunityDetailComponent$Builder builder() {
        return new DaggerCommunityDetailComponent$Builder(null);
    }

    private void initialize(DaggerCommunityDetailComponent$Builder daggerCommunityDetailComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityDetailComponent$Builder.access$100(daggerCommunityDetailComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityDetailComponent$Builder.access$100(daggerCommunityDetailComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityDetailComponent$Builder.access$100(daggerCommunityDetailComponent$Builder));
        this.communityDetailModelProvider = DoubleCheck.provider(CommunityDetailModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityDetailModelProvider = DoubleCheck.provider(CommunityDetailModule_ProvideCommunityDetailModelFactory.create(DaggerCommunityDetailComponent$Builder.access$200(daggerCommunityDetailComponent$Builder), this.communityDetailModelProvider));
        this.provideCommunityDetailViewProvider = DoubleCheck.provider(CommunityDetailModule_ProvideCommunityDetailViewFactory.create(DaggerCommunityDetailComponent$Builder.access$200(daggerCommunityDetailComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityDetailComponent$Builder.access$100(daggerCommunityDetailComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityDetailComponent$Builder.access$100(daggerCommunityDetailComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityDetailComponent$Builder.access$100(daggerCommunityDetailComponent$Builder));
        this.communityDetailPresenterProvider = DoubleCheck.provider(CommunityDetailPresenter_Factory.create(this.provideCommunityDetailModelProvider, this.provideCommunityDetailViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityDetailActivity communityDetailActivity) {
        injectCommunityDetailActivity(communityDetailActivity);
    }

    private CommunityDetailActivity injectCommunityDetailActivity(CommunityDetailActivity communityDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityDetailActivity, (IPresenter) this.communityDetailPresenterProvider.get());
        return communityDetailActivity;
    }
}
