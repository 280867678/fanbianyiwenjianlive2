package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailModelFactory;
import com.seven.movie.community.di.module.CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailViewFactory;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract$Model;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract$View;
import com.seven.movie.community.mvp.model.CommunityApplyMovieDetailModel;
import com.seven.movie.community.mvp.model.CommunityApplyMovieDetailModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter_Factory;
import com.seven.movie.community.mvp.ui.activity.CommunityApplyMovieDetailActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityApplyMovieDetailComponent implements CommunityApplyMovieDetailComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityApplyMovieDetailModel> communityApplyMovieDetailModelProvider;
    private Provider<CommunityApplyMovieDetailPresenter> communityApplyMovieDetailPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityApplyMovieDetailContract$Model> provideCommunityApplyMovieDetailModelProvider;
    private Provider<CommunityApplyMovieDetailContract$View> provideCommunityApplyMovieDetailViewProvider;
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

    private DaggerCommunityApplyMovieDetailComponent(DaggerCommunityApplyMovieDetailComponent$Builder daggerCommunityApplyMovieDetailComponent$Builder) {
        initialize(daggerCommunityApplyMovieDetailComponent$Builder);
    }

    public static DaggerCommunityApplyMovieDetailComponent$Builder builder() {
        return new DaggerCommunityApplyMovieDetailComponent$Builder(null);
    }

    private void initialize(DaggerCommunityApplyMovieDetailComponent$Builder daggerCommunityApplyMovieDetailComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityApplyMovieDetailComponent$Builder.access$100(daggerCommunityApplyMovieDetailComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityApplyMovieDetailComponent$Builder.access$100(daggerCommunityApplyMovieDetailComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityApplyMovieDetailComponent$Builder.access$100(daggerCommunityApplyMovieDetailComponent$Builder));
        this.communityApplyMovieDetailModelProvider = DoubleCheck.provider(CommunityApplyMovieDetailModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityApplyMovieDetailModelProvider = DoubleCheck.provider(CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailModelFactory.create(DaggerCommunityApplyMovieDetailComponent$Builder.access$200(daggerCommunityApplyMovieDetailComponent$Builder), this.communityApplyMovieDetailModelProvider));
        this.provideCommunityApplyMovieDetailViewProvider = DoubleCheck.provider(CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailViewFactory.create(DaggerCommunityApplyMovieDetailComponent$Builder.access$200(daggerCommunityApplyMovieDetailComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityApplyMovieDetailComponent$Builder.access$100(daggerCommunityApplyMovieDetailComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityApplyMovieDetailComponent$Builder.access$100(daggerCommunityApplyMovieDetailComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityApplyMovieDetailComponent$Builder.access$100(daggerCommunityApplyMovieDetailComponent$Builder));
        this.communityApplyMovieDetailPresenterProvider = DoubleCheck.provider(CommunityApplyMovieDetailPresenter_Factory.create(this.provideCommunityApplyMovieDetailModelProvider, this.provideCommunityApplyMovieDetailViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity) {
        injectCommunityApplyMovieDetailActivity(communityApplyMovieDetailActivity);
    }

    private CommunityApplyMovieDetailActivity injectCommunityApplyMovieDetailActivity(CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityApplyMovieDetailActivity, (IPresenter) this.communityApplyMovieDetailPresenterProvider.get());
        return communityApplyMovieDetailActivity;
    }
}
