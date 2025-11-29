package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditModelFactory;
import com.seven.movie.community.di.module.CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditViewFactory;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract$Model;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract$View;
import com.seven.movie.community.mvp.model.CommunityApplyMovieEditModel;
import com.seven.movie.community.mvp.model.CommunityApplyMovieEditModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditPresenter;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditPresenter_Factory;
import com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieEditFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityApplyMovieEditComponent implements CommunityApplyMovieEditComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityApplyMovieEditModel> communityApplyMovieEditModelProvider;
    private Provider<CommunityApplyMovieEditPresenter> communityApplyMovieEditPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityApplyMovieEditContract$Model> provideCommunityApplyMovieEditModelProvider;
    private Provider<CommunityApplyMovieEditContract$View> provideCommunityApplyMovieEditViewProvider;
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

    private DaggerCommunityApplyMovieEditComponent(DaggerCommunityApplyMovieEditComponent$Builder daggerCommunityApplyMovieEditComponent$Builder) {
        initialize(daggerCommunityApplyMovieEditComponent$Builder);
    }

    public static DaggerCommunityApplyMovieEditComponent$Builder builder() {
        return new DaggerCommunityApplyMovieEditComponent$Builder(null);
    }

    private void initialize(DaggerCommunityApplyMovieEditComponent$Builder daggerCommunityApplyMovieEditComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityApplyMovieEditComponent$Builder.access$100(daggerCommunityApplyMovieEditComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityApplyMovieEditComponent$Builder.access$100(daggerCommunityApplyMovieEditComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityApplyMovieEditComponent$Builder.access$100(daggerCommunityApplyMovieEditComponent$Builder));
        this.communityApplyMovieEditModelProvider = DoubleCheck.provider(CommunityApplyMovieEditModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityApplyMovieEditModelProvider = DoubleCheck.provider(CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditModelFactory.create(DaggerCommunityApplyMovieEditComponent$Builder.access$200(daggerCommunityApplyMovieEditComponent$Builder), this.communityApplyMovieEditModelProvider));
        this.provideCommunityApplyMovieEditViewProvider = DoubleCheck.provider(CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditViewFactory.create(DaggerCommunityApplyMovieEditComponent$Builder.access$200(daggerCommunityApplyMovieEditComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityApplyMovieEditComponent$Builder.access$100(daggerCommunityApplyMovieEditComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityApplyMovieEditComponent$Builder.access$100(daggerCommunityApplyMovieEditComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityApplyMovieEditComponent$Builder.access$100(daggerCommunityApplyMovieEditComponent$Builder));
        this.communityApplyMovieEditPresenterProvider = DoubleCheck.provider(CommunityApplyMovieEditPresenter_Factory.create(this.provideCommunityApplyMovieEditModelProvider, this.provideCommunityApplyMovieEditViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityApplyMovieEditFragment communityApplyMovieEditFragment) {
        injectCommunityApplyMovieEditFragment(communityApplyMovieEditFragment);
    }

    private CommunityApplyMovieEditFragment injectCommunityApplyMovieEditFragment(CommunityApplyMovieEditFragment communityApplyMovieEditFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityApplyMovieEditFragment, (IPresenter) this.communityApplyMovieEditPresenterProvider.get());
        return communityApplyMovieEditFragment;
    }
}
