package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory;
import com.seven.movie.community.di.module.CommunityTagDetailModule_ProvideCommunityTagDetailViewFactory;
import com.seven.movie.community.mvp.contract.CommunityTagDetailContract$Model;
import com.seven.movie.community.mvp.contract.CommunityTagDetailContract$View;
import com.seven.movie.community.mvp.model.CommunityTagDetailModel;
import com.seven.movie.community.mvp.model.CommunityTagDetailModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityTagDetailPresenter;
import com.seven.movie.community.mvp.presenter.CommunityTagDetailPresenter_Factory;
import com.seven.movie.community.mvp.ui.activity.CommunityTagDetailActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityTagDetailComponent implements CommunityTagDetailComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityTagDetailModel> communityTagDetailModelProvider;
    private Provider<CommunityTagDetailPresenter> communityTagDetailPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityTagDetailContract$Model> provideCommunityTagDetailModelProvider;
    private Provider<CommunityTagDetailContract$View> provideCommunityTagDetailViewProvider;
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

    private DaggerCommunityTagDetailComponent(DaggerCommunityTagDetailComponent$Builder daggerCommunityTagDetailComponent$Builder) {
        initialize(daggerCommunityTagDetailComponent$Builder);
    }

    public static DaggerCommunityTagDetailComponent$Builder builder() {
        return new DaggerCommunityTagDetailComponent$Builder(null);
    }

    private void initialize(DaggerCommunityTagDetailComponent$Builder daggerCommunityTagDetailComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityTagDetailComponent$Builder.access$100(daggerCommunityTagDetailComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityTagDetailComponent$Builder.access$100(daggerCommunityTagDetailComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityTagDetailComponent$Builder.access$100(daggerCommunityTagDetailComponent$Builder));
        this.communityTagDetailModelProvider = DoubleCheck.provider(CommunityTagDetailModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityTagDetailModelProvider = DoubleCheck.provider(CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory.create(DaggerCommunityTagDetailComponent$Builder.access$200(daggerCommunityTagDetailComponent$Builder), this.communityTagDetailModelProvider));
        this.provideCommunityTagDetailViewProvider = DoubleCheck.provider(CommunityTagDetailModule_ProvideCommunityTagDetailViewFactory.create(DaggerCommunityTagDetailComponent$Builder.access$200(daggerCommunityTagDetailComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityTagDetailComponent$Builder.access$100(daggerCommunityTagDetailComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityTagDetailComponent$Builder.access$100(daggerCommunityTagDetailComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityTagDetailComponent$Builder.access$100(daggerCommunityTagDetailComponent$Builder));
        this.communityTagDetailPresenterProvider = DoubleCheck.provider(CommunityTagDetailPresenter_Factory.create(this.provideCommunityTagDetailModelProvider, this.provideCommunityTagDetailViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityTagDetailActivity communityTagDetailActivity) {
        injectCommunityTagDetailActivity(communityTagDetailActivity);
    }

    private CommunityTagDetailActivity injectCommunityTagDetailActivity(CommunityTagDetailActivity communityTagDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityTagDetailActivity, (IPresenter) this.communityTagDetailPresenterProvider.get());
        return communityTagDetailActivity;
    }
}
